package com.example.feebot.service;

import com.example.feebot.model.Fee;
import com.example.feebot.model.Payment;
import com.example.feebot.model.Student;
import com.example.feebot.repo.FeeRepository;
import com.example.feebot.repo.PaymentRepository;
import com.example.feebot.repo.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class AnalyticsService {

    private final FeeRepository feeRepository;
    private final StudentRepository studentRepository;
    private final PaymentRepository paymentRepository;

    public AnalyticsService(FeeRepository feeRepository, StudentRepository studentRepository, PaymentRepository paymentRepository) {
        this.feeRepository = feeRepository;
        this.studentRepository = studentRepository;
        this.paymentRepository = paymentRepository;
    }

    public Map<String, Object> getStats() {
        List<Fee> fees = feeRepository.findAll();
        List<Student> students = studentRepository.findAll();
        List<Payment> payments = paymentRepository.findAll();

        Map<String, Object> stats = new LinkedHashMap<>();

        double totalFeeAmount = fees.stream().mapToDouble(Fee::getAmount).sum();
        double avgFee = fees.isEmpty() ? 0 : totalFeeAmount / fees.size();

        stats.put("feeCount", fees.size());
        stats.put("feeTotal", Math.round(totalFeeAmount * 100.0) / 100.0);
        stats.put("feeAverage", Math.round(avgFee * 100.0) / 100.0);

        Map<String, Double> byCategory = fees.stream()
            .collect(Collectors.groupingBy(Fee::getCategory, Collectors.summingDouble(Fee::getAmount)));
        Map<String, Object> catMap = new LinkedHashMap<>();
        byCategory.forEach((cat, amt) -> catMap.put(cat, Map.of("total", Math.round(amt * 100.0) / 100.0, "count", fees.stream().filter(f -> f.getCategory().equals(cat)).count())));
        stats.put("feeByCategory", catMap);
        stats.put("fees", fees);

        // Student stats
        long activeStudents = students.stream().filter(s -> "Active".equals(s.getStatus())).count();
        long suspendedStudents = students.stream().filter(s -> "Suspended".equals(s.getStatus())).count();
        Map<String, Long> byGrade = students.stream().collect(Collectors.groupingBy(Student::getGrade, Collectors.counting()));

        stats.put("studentCount", students.size());
        stats.put("activeStudents", activeStudents);
        stats.put("suspendedStudents", suspendedStudents);
        stats.put("studentsByGrade", byGrade);
        stats.put("students", students);

        // Payment stats
        double totalCollected = payments.stream().filter(p -> "Completed".equals(p.getStatus())).mapToDouble(Payment::getAmount).sum();
        double totalPending = payments.stream().filter(p -> "Pending".equals(p.getStatus())).mapToDouble(Payment::getAmount).sum();
        long completedCount = payments.stream().filter(p -> "Completed".equals(p.getStatus())).count();
        long pendingCount = payments.stream().filter(p -> "Pending".equals(p.getStatus())).count();

        Map<String, Double> byFeeName = payments.stream()
            .collect(Collectors.groupingBy(Payment::getFeeName, Collectors.summingDouble(Payment::getAmount)));
        Map<String, Object> feeNameMap = new LinkedHashMap<>();
        byFeeName.forEach((fn, amt) -> feeNameMap.put(fn, Math.round(amt * 100.0) / 100.0));
        stats.put("paymentByFeeName", feeNameMap);

        Map<String, Double> byMonth = payments.stream()
            .collect(Collectors.groupingBy(p -> p.getPaymentDate().getMonth().toString(), Collectors.summingDouble(Payment::getAmount)));
        Map<String, Object> monthMap = new LinkedHashMap<>();
        byMonth.forEach((m, amt) -> monthMap.put(m, Math.round(amt * 100.0) / 100.0));
        stats.put("paymentByMonth", monthMap);

        stats.put("totalCollected", Math.round(totalCollected * 100.0) / 100.0);
        stats.put("totalPending", Math.round(totalPending * 100.0) / 100.0);
        stats.put("completedPayments", completedCount);
        stats.put("pendingPayments", pendingCount);
        stats.put("payments", payments);

        return stats;
    }

    public List<Fee> getAllFees() { return feeRepository.findAll(); }
    public List<Student> getAllStudents() { return studentRepository.findAll(); }
    public List<Payment> getAllPayments() { return paymentRepository.findAll(); }
}
