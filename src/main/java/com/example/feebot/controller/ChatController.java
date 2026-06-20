package com.example.feebot.controller;

import com.example.feebot.model.Fee;
import com.example.feebot.model.Payment;
import com.example.feebot.model.Student;
import com.example.feebot.repo.FeeRepository;
import com.example.feebot.repo.PaymentRepository;
import com.example.feebot.repo.StudentRepository;
import com.example.feebot.service.AnalyticsService;
import com.example.feebot.service.LmStudioService;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ChatController {

    private final FeeRepository feeRepository;
    private final StudentRepository studentRepository;
    private final PaymentRepository paymentRepository;
    private final LmStudioService lmStudioService;
    private final AnalyticsService analyticsService;

    public ChatController(FeeRepository feeRepository, StudentRepository studentRepository, PaymentRepository paymentRepository, LmStudioService lmStudioService, AnalyticsService analyticsService) {
        this.feeRepository = feeRepository;
        this.studentRepository = studentRepository;
        this.paymentRepository = paymentRepository;
        this.lmStudioService = lmStudioService;
        this.analyticsService = analyticsService;
    }

    @GetMapping("/fees")
    public List<Fee> getAllFees() { return feeRepository.findAll(); }

    @PostMapping("/fees")
    public Fee addFee(@RequestBody Fee fee) { return feeRepository.save(fee); }

    @GetMapping("/students")
    public List<Student> getAllStudents() { return studentRepository.findAll(); }

    @GetMapping("/payments")
    public List<Payment> getAllPayments() { return paymentRepository.findAll(); }

    @GetMapping("/stats")
    public Map<String, Object> getStats() { return analyticsService.getStats(); }

    @GetMapping("/chat")
    public String health() {
        return "Use POST /api/chat with {\"message\": \"your question\"} to chat.";
    }

    @PostMapping("/chat")
    public Map<String, Object> chat(@RequestBody Map<String, String> body) {
        String message = body.getOrDefault("message", "");
        Map<String, Object> lmResult = lmStudioService.chat(message);
        Map<String, Object> stats = analyticsService.getStats();
        Map<String, Object> res = new LinkedHashMap<>();
        res.put("reply", lmResult.get("reply"));
        res.put("chart", lmResult.get("chart"));
        res.put("stats", stats);
        return res;
    }
}
