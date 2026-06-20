package com.example.feebot.config;

import com.example.feebot.model.Fee;
import com.example.feebot.model.Payment;
import com.example.feebot.model.Student;
import com.example.feebot.repo.FeeRepository;
import com.example.feebot.repo.PaymentRepository;
import com.example.feebot.repo.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataSeeder implements CommandLineRunner {

    private final FeeRepository feeRepository;
    private final StudentRepository studentRepository;
    private final PaymentRepository paymentRepository;

    public DataSeeder(FeeRepository feeRepository, StudentRepository studentRepository, PaymentRepository paymentRepository) {
        this.feeRepository = feeRepository;
        this.studentRepository = studentRepository;
        this.paymentRepository = paymentRepository;
    }

    @Override
    public void run(String... args) {
        if (feeRepository.count() > 0) return;

        // --- Fees ---
        Fee tuition = feeRepository.save(new Fee("Tuition Fee", 5000.00, "Academic", "Semester tuition fee for full-time students"));
        Fee library = feeRepository.save(new Fee("Library Fee", 200.00, "Academic", "Annual library access and resource fee"));
        Fee lab = feeRepository.save(new Fee("Laboratory Fee", 350.00, "Academic", "Science lab equipment and material fee"));
        Fee sports = feeRepository.save(new Fee("Sports Fee", 150.00, "Extracurricular", "Sports facilities and equipment fee"));
        Fee hostel = feeRepository.save(new Fee("Hostel Fee", 2400.00, "Accommodation", "Annual hostel accommodation fee"));
        Fee transport = feeRepository.save(new Fee("Transport Fee", 600.00, "Transport", "Bus transport service for the academic year"));
        Fee health = feeRepository.save(new Fee("Health Insurance", 300.00, "Health", "Student health insurance coverage"));
        Fee activity = feeRepository.save(new Fee("Activity Fee", 80.00, "Extracurricular", "Student clubs and activities fee"));
        Fee exam = feeRepository.save(new Fee("Exam Fee", 100.00, "Academic", "Semester examination fee"));
        Fee internet = feeRepository.save(new Fee("Internet Fee", 180.00, "Technology", "Campus internet and Wi-Fi access fee"));
        Fee development = feeRepository.save(new Fee("Development Fee", 1500.00, "Infrastructure", "Campus infrastructure development"));
        Fee idCard = feeRepository.save(new Fee("Id Card Fee", 50.00, "Administrative", "Student ID card issuance fee"));
        feeRepository.save(new Fee("Mess Fee", 1200.00, "Accommodation", "Semester mess and dining fee"));
        feeRepository.save(new Fee("Smart Class Fee", 400.00, "Technology", "Digital classroom technology fee"));
        feeRepository.save(new Fee("Career Counseling", 250.00, "Administrative", "Career guidance and counseling fee"));
        feeRepository.save(new Fee("Swimming Pool Fee", 200.00, "Extracurricular", "Swimming pool access and maintenance"));
        feeRepository.save(new Fee("Bus Parking Fee", 100.00, "Transport", "Vehicle parking fee on campus"));

        // --- Students ---
        Student s1 = studentRepository.save(new Student("Alice Johnson", "alice@school.com", "555-0101", "10", "A", LocalDate.of(2024, 6, 1), "Active"));
        Student s2 = studentRepository.save(new Student("Bob Smith", "bob@school.com", "555-0102", "10", "A", LocalDate.of(2024, 6, 1), "Active"));
        Student s3 = studentRepository.save(new Student("Charlie Brown", "charlie@school.com", "555-0103", "10", "B", LocalDate.of(2024, 6, 1), "Active"));
        Student s4 = studentRepository.save(new Student("Diana Prince", "diana@school.com", "555-0104", "9", "A", LocalDate.of(2024, 6, 1), "Active"));
        Student s5 = studentRepository.save(new Student("Eve Adams", "eve@school.com", "555-0105", "9", "B", LocalDate.of(2024, 6, 1), "Active"));
        Student s6 = studentRepository.save(new Student("Frank Castle", "frank@school.com", "555-0106", "11", "A", LocalDate.of(2023, 6, 1), "Active"));
        Student s7 = studentRepository.save(new Student("Grace Hopper", "grace@school.com", "555-0107", "11", "B", LocalDate.of(2023, 6, 1), "Active"));
        Student s8 = studentRepository.save(new Student("Henry Lee", "henry@school.com", "555-0108", "12", "A", LocalDate.of(2022, 6, 1), "Active"));
        Student s9 = studentRepository.save(new Student("Ivy Chen", "ivy@school.com", "555-0109", "12", "B", LocalDate.of(2022, 6, 1), "Active"));
        Student s10 = studentRepository.save(new Student("Jack Wilson", "jack@school.com", "555-0110", "8", "A", LocalDate.of(2024, 6, 1), "Active"));
        Student s11 = studentRepository.save(new Student("Karen White", "karen@school.com", "555-0111", "10", "A", LocalDate.of(2024, 6, 1), "Active"));
        Student s12 = studentRepository.save(new Student("Leo Martinez", "leo@school.com", "555-0112", "9", "B", LocalDate.of(2024, 6, 1), "Suspended"));
        Student s13 = studentRepository.save(new Student("Mia Wong", "mia@school.com", "555-0113", "7", "A", LocalDate.of(2025, 1, 15), "Active"));
        Student s14 = studentRepository.save(new Student("Noah Patel", "noah@school.com", "555-0114", "7", "B", LocalDate.of(2025, 1, 15), "Active"));
        Student s15 = studentRepository.save(new Student("Olivia Kim", "olivia@school.com", "555-0115", "8", "B", LocalDate.of(2024, 6, 1), "Active"));
        Student s16 = studentRepository.save(new Student("Peter Jones", "peter@school.com", "555-0116", "11", "A", LocalDate.of(2023, 6, 1), "Suspended"));
        Student s17 = studentRepository.save(new Student("Quinn Davis", "quinn@school.com", "555-0117", "12", "A", LocalDate.of(2022, 6, 1), "Active"));
        Student s18 = studentRepository.save(new Student("Rachel Green", "rachel@school.com", "555-0118", "10", "B", LocalDate.of(2024, 6, 1), "Active"));
        Student s19 = studentRepository.save(new Student("Sam Taylor", "sam@school.com", "555-0119", "9", "A", LocalDate.of(2024, 6, 1), "Active"));
        Student s20 = studentRepository.save(new Student("Tina Brown", "tina@school.com", "555-0120", "8", "A", LocalDate.of(2024, 6, 1), "Active"));

        // --- Payments ---
        LocalDate jan = LocalDate.of(2025, 1, 15);
        LocalDate feb = LocalDate.of(2025, 2, 10);
        LocalDate mar = LocalDate.of(2025, 3, 12);
        LocalDate apr = LocalDate.of(2025, 4, 8);
        LocalDate may = LocalDate.of(2025, 5, 5);

        // Alice - paid most fees
        paymentRepository.save(new Payment(s1.getId(), s1.getName(), tuition.getId(), tuition.getName(), 5000, jan, "Completed", "Card"));
        paymentRepository.save(new Payment(s1.getId(), s1.getName(), library.getId(), library.getName(), 200, jan, "Completed", "Card"));
        paymentRepository.save(new Payment(s1.getId(), s1.getName(), lab.getId(), lab.getName(), 350, feb, "Completed", "Cash"));
        paymentRepository.save(new Payment(s1.getId(), s1.getName(), sports.getId(), sports.getName(), 150, feb, "Completed", "Card"));
        paymentRepository.save(new Payment(s1.getId(), s1.getName(), hostel.getId(), hostel.getName(), 2400, mar, "Completed", "Bank Transfer"));
        paymentRepository.save(new Payment(s1.getId(), s1.getName(), health.getId(), health.getName(), 300, mar, "Completed", "Card"));

        // Bob - some paid, some pending
        paymentRepository.save(new Payment(s2.getId(), s2.getName(), tuition.getId(), tuition.getName(), 5000, jan, "Completed", "Bank Transfer"));
        paymentRepository.save(new Payment(s2.getId(), s2.getName(), library.getId(), library.getName(), 200, jan, "Completed", "Card"));
        paymentRepository.save(new Payment(s2.getId(), s2.getName(), transport.getId(), transport.getName(), 600, feb, "Pending", ""));
        paymentRepository.save(new Payment(s2.getId(), s2.getName(), exam.getId(), exam.getName(), 100, apr, "Pending", ""));

        // Charlie
        paymentRepository.save(new Payment(s3.getId(), s3.getName(), tuition.getId(), tuition.getName(), 5000, jan, "Completed", "Cash"));
        paymentRepository.save(new Payment(s3.getId(), s3.getName(), sports.getId(), sports.getName(), 150, feb, "Completed", "Card"));
        paymentRepository.save(new Payment(s3.getId(), s3.getName(), internet.getId(), internet.getName(), 180, feb, "Completed", "Card"));

        // Diana
        paymentRepository.save(new Payment(s4.getId(), s4.getName(), tuition.getId(), tuition.getName(), 5000, jan, "Completed", "Card"));
        paymentRepository.save(new Payment(s4.getId(), s4.getName(), library.getId(), library.getName(), 200, feb, "Completed", "Card"));
        paymentRepository.save(new Payment(s4.getId(), s4.getName(), activity.getId(), activity.getName(), 80, mar, "Completed", "Cash"));

        // Eve
        paymentRepository.save(new Payment(s5.getId(), s5.getName(), tuition.getId(), tuition.getName(), 5000, jan, "Pending", ""));
        paymentRepository.save(new Payment(s5.getId(), s5.getName(), health.getId(), health.getName(), 300, feb, "Completed", "Card"));

        // Frank
        paymentRepository.save(new Payment(s6.getId(), s6.getName(), tuition.getId(), tuition.getName(), 5000, jan, "Completed", "Bank Transfer"));
        paymentRepository.save(new Payment(s6.getId(), s6.getName(), lab.getId(), lab.getName(), 350, feb, "Completed", "Bank Transfer"));
        paymentRepository.save(new Payment(s6.getId(), s6.getName(), development.getId(), development.getName(), 1500, mar, "Completed", "Bank Transfer"));

        // Grace
        paymentRepository.save(new Payment(s7.getId(), s7.getName(), tuition.getId(), tuition.getName(), 5000, jan, "Completed", "Card"));

        // Henry
        paymentRepository.save(new Payment(s8.getId(), s8.getName(), tuition.getId(), tuition.getName(), 5000, jan, "Completed", "Cash"));
        paymentRepository.save(new Payment(s8.getId(), s8.getName(), exam.getId(), exam.getName(), 100, mar, "Completed", "Cash"));
        paymentRepository.save(new Payment(s8.getId(), s8.getName(), idCard.getId(), idCard.getName(), 50, mar, "Completed", "Cash"));

        // Ivy
        paymentRepository.save(new Payment(s9.getId(), s9.getName(), tuition.getId(), tuition.getName(), 5000, jan, "Completed", "Card"));
        paymentRepository.save(new Payment(s9.getId(), s9.getName(), internet.getId(), internet.getName(), 180, feb, "Completed", "Card"));
        paymentRepository.save(new Payment(s9.getId(), s9.getName(), transport.getId(), transport.getName(), 600, mar, "Completed", "Card"));

        // Jack
        paymentRepository.save(new Payment(s10.getId(), s10.getName(), tuition.getId(), tuition.getName(), 5000, jan, "Completed", "Bank Transfer"));

        // Karen
        paymentRepository.save(new Payment(s11.getId(), s11.getName(), tuition.getId(), tuition.getName(), 5000, jan, "Pending", ""));

        // Leo - suspended
        paymentRepository.save(new Payment(s12.getId(), s12.getName(), tuition.getId(), tuition.getName(), 5000, jan, "Completed", "Card"));

        // New students
        paymentRepository.save(new Payment(s13.getId(), s13.getName(), tuition.getId(), tuition.getName(), 5000, jan, "Completed", "Card"));
        paymentRepository.save(new Payment(s13.getId(), s13.getName(), library.getId(), library.getName(), 200, feb, "Completed", "Card"));
        paymentRepository.save(new Payment(s14.getId(), s14.getName(), tuition.getId(), tuition.getName(), 5000, jan, "Pending", ""));
        paymentRepository.save(new Payment(s15.getId(), s15.getName(), tuition.getId(), tuition.getName(), 5000, jan, "Completed", "Bank Transfer"));
        paymentRepository.save(new Payment(s15.getId(), s15.getName(), sports.getId(), sports.getName(), 150, feb, "Completed", "Card"));
        paymentRepository.save(new Payment(s16.getId(), s16.getName(), tuition.getId(), tuition.getName(), 5000, jan, "Completed", "Cash"));
        paymentRepository.save(new Payment(s17.getId(), s17.getName(), tuition.getId(), tuition.getName(), 5000, jan, "Completed", "Card"));
        paymentRepository.save(new Payment(s17.getId(), s17.getName(), lab.getId(), lab.getName(), 350, mar, "Completed", "Card"));
        paymentRepository.save(new Payment(s17.getId(), s17.getName(), development.getId(), development.getName(), 1500, apr, "Completed", "Bank Transfer"));
        paymentRepository.save(new Payment(s18.getId(), s18.getName(), tuition.getId(), tuition.getName(), 5000, jan, "Pending", ""));
        paymentRepository.save(new Payment(s18.getId(), s18.getName(), activity.getId(), activity.getName(), 80, feb, "Completed", "Cash"));
        paymentRepository.save(new Payment(s19.getId(), s19.getName(), tuition.getId(), tuition.getName(), 5000, jan, "Completed", "Card"));
        paymentRepository.save(new Payment(s20.getId(), s20.getName(), tuition.getId(), tuition.getName(), 5000, jan, "Completed", "Bank Transfer"));
        paymentRepository.save(new Payment(s20.getId(), s20.getName(), transport.getId(), transport.getName(), 600, feb, "Pending", ""));

        System.out.println("Seeded " + feeRepository.count() + " fees, " + studentRepository.count() + " students, " + paymentRepository.count() + " payments.");
    }
}
