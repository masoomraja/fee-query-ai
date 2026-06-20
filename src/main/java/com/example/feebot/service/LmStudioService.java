package com.example.feebot.service;

import com.example.feebot.model.Fee;
import com.example.feebot.model.Payment;
import com.example.feebot.model.Student;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;
import java.util.*;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class LmStudioService {

    private static final Logger log = LoggerFactory.getLogger(LmStudioService.class);
    private final RestTemplate restTemplate;

    @Value("${lmstudio.api.url}")
    private String apiUrl;

    @Value("${lmstudio.model}")
    private String model;

    private final AnalyticsService analyticsService;

    public LmStudioService(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
        var factory = new org.springframework.boot.web.client.RestTemplateBuilder()
            .setConnectTimeout(Duration.ofSeconds(10))
            .setReadTimeout(Duration.ofSeconds(30));
        this.restTemplate = factory.build();
    }

    @SuppressWarnings("unchecked")
    public Map<String, Object> chat(String userMessage) {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("reply", "");
        result.put("chart", null);

        try {
            Map<String, Object> stats = analyticsService.getStats();
            String context = buildContext(userMessage, stats);

            Map<String, Object> requestBody = Map.of(
                "model", model,
                "messages", List.of(
                    Map.of("role", "system", "content",
                        "You are a helpful school management assistant with access to a database of fees, students, and payments. " +
                        "Answer questions about fees, students, payments, billing, and analytics. " +
                        "Use the provided database context to give accurate answers. " +
                        "If the user asks about data that doesn't exist or has no records, clearly say 'No data available' or similar. " +
                        "Present data in clear markdown tables and bullet points. Be concise and friendly." + context),
                    Map.of("role", "user", "content", userMessage)
                ),
                "temperature", 0.7,
                "max_tokens", -1,
                "stream", false
            );

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);

            Map<String, Object> response = restTemplate.postForObject(apiUrl, request, Map.class);
            List<Map<String, Object>> choices = (List<Map<String, Object>>) response.get("choices");
            if (choices != null && !choices.isEmpty()) {
                Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
                result.put("reply", (String) message.get("content"));
            } else {
                result.put("reply", "No response from model.");
            }

            result.put("chart", buildChartConfig(userMessage, stats));

        } catch (Exception e) {
            log.warn("LM Studio call failed: {} - {}", e.getClass().getSimpleName(), e.getMessage());
            result.put("reply", fallbackReply(userMessage, analyticsService.getStats()));
        }

        return result;
    }

    private String buildContext(String userMessage, Map<String, Object> stats) {
        String lower = userMessage.toLowerCase();
        boolean needsContext = lower.contains("fee") || lower.contains("fees") || lower.contains("cost") ||
            lower.contains("total") || lower.contains("analytics") || lower.contains("stat") ||
            lower.contains("summary") || lower.contains("dashboard") || lower.contains("breakdown") ||
            lower.contains("chart") || lower.contains("report") || lower.contains("category") ||
            lower.contains("expensive") || lower.contains("cheap") || lower.contains("average") ||
            lower.contains("show") || lower.contains("list") || lower.contains("all") ||
            lower.contains("student") || lower.contains("students") || lower.contains("payment") ||
            lower.contains("payments") || lower.contains("paid") || lower.contains("pending") ||
            lower.contains("collected") || lower.contains("grade") || lower.contains("class") ||
            lower.contains("enrolled") || lower.contains("active") || lower.contains("suspended");

        if (!needsContext) return "";

        StringBuilder sb = new StringBuilder("\n\nHere is the complete database context:\n\n");

        sb.append("=== FEES (").append(stats.get("feeCount")).append(" types, $").append(stats.get("feeTotal")).append(" total) ===\n");
        List<Fee> fees = analyticsService.getAllFees();
        for (Fee f : fees) {
            sb.append(String.format("- %s: $%.2f [%s]\n", f.getName(), f.getAmount(), f.getCategory()));
        }

        sb.append("\n=== STUDENTS (").append(stats.get("studentCount")).append(" total, ").append(stats.get("activeStudents")).append(" active) ===\n");
        List<Student> students = analyticsService.getAllStudents();
        for (Student s : students) {
            sb.append(String.format("- %s (Grade %s-%s, %s)\n", s.getName(), s.getGrade(), s.getSection(), s.getStatus()));
        }

        sb.append("\n=== PAYMENTS ($").append(stats.get("totalCollected")).append(" collected, $").append(stats.get("totalPending")).append(" pending) ===\n");
        List<Payment> payments = analyticsService.getAllPayments();
        if (payments.isEmpty()) {
            sb.append("No payment records found.\n");
        } else {
            for (Payment p : payments) {
                sb.append(String.format("- %s paid $%.2f for %s on %s [%s]\n",
                    p.getStudentName(), p.getAmount(), p.getFeeName(), p.getPaymentDate(), p.getStatus()));
            }
        }

        return sb.toString();
    }

    @SuppressWarnings("unchecked")
    private Map<String, Object> buildChartConfig(String userMessage, Map<String, Object> stats) {
        String lower = userMessage.toLowerCase();
        boolean wantsChart = lower.contains("chart") || lower.contains("graph") || lower.contains("pie") ||
            lower.contains("bar") || lower.contains("visual") || lower.contains("plot") ||
            lower.contains("show me") || lower.contains("display") || lower.contains("dashboard");

        if (!wantsChart) return null;

        // Determine chart type based on keywords
        if (lower.contains("category") || lower.contains("breakdown") || lower.contains("pie") || lower.contains("distribution")) {
            Map<String, Object> catData = (Map<String, Object>) stats.get("feeByCategory");
            if (catData == null || catData.isEmpty()) return null;
            List<String> labels = new ArrayList<>();
            List<Double> values = new ArrayList<>();
            catData.forEach((cat, obj) -> {
                labels.add(cat);
                values.add(((Map<String, Object>) obj).get("total") instanceof Number ? ((Number) ((Map<String, Object>) obj).get("total")).doubleValue() : 0);
            });
            return Map.of("type", "pie", "title", "Fee Distribution by Category", "labels", labels, "values", values);
        }

        if (lower.contains("month") || lower.contains("trend") || lower.contains("time") || lower.contains("bar")) {
            Map<String, Object> monthData = (Map<String, Object>) stats.get("paymentByMonth");
            if (monthData == null || monthData.isEmpty()) return null;
            List<String> labels = new ArrayList<>();
            List<Double> values = new ArrayList<>();
            monthData.forEach((m, v) -> {
                labels.add(m);
                values.add(v instanceof Number ? ((Number) v).doubleValue() : 0);
            });
            return Map.of("type", "bar", "title", "Payments by Month", "labels", labels, "values", values);
        }

        if (lower.contains("fee") && (lower.contains("type") || lower.contains("name") || lower.contains("all"))) {
            List<Fee> fees = analyticsService.getAllFees();
            if (fees.isEmpty()) return null;
            List<String> labels = fees.stream().map(Fee::getName).collect(Collectors.toList());
            List<Double> values = fees.stream().map(Fee::getAmount).collect(Collectors.toList());
            return Map.of("type", "bar", "title", "All Fees by Type", "labels", labels, "values", values);
        }

        if (lower.contains("student") || lower.contains("grade")) {
            Map<String, Object> gradeData = (Map<String, Object>) stats.get("studentsByGrade");
            if (gradeData == null || gradeData.isEmpty()) return null;
            List<String> labels = new ArrayList<>();
            List<Long> values = new ArrayList<>();
            gradeData.forEach((g, c) -> {
                labels.add("Grade " + g);
                values.add(c instanceof Number ? ((Number) c).longValue() : 0);
            });
            return Map.of("type", "bar", "title", "Students by Grade", "labels", labels, "values", values);
        }

        if (lower.contains("payment") || lower.contains("collected") || lower.contains("pending") || lower.contains("status")) {
            Map<String, Object> feePayData = (Map<String, Object>) stats.get("paymentByFeeName");
            if (feePayData == null || feePayData.isEmpty()) return null;
            List<String> labels = new ArrayList<>();
            List<Double> values = new ArrayList<>();
            feePayData.forEach((fn, v) -> {
                labels.add(fn);
                values.add(v instanceof Number ? ((Number) v).doubleValue() : 0);
            });
            return Map.of("type", "bar", "title", "Payments Collected by Fee Type", "labels", labels, "values", values);
        }

        return null;
    }

    @SuppressWarnings("unchecked")
    private String fallbackReply(String userMessage, Map<String, Object> stats) {
        String lower = userMessage.toLowerCase();

        if (lower.contains("pending")) {
            List<Payment> pending = analyticsService.getAllPayments().stream()
                .filter(p -> "Pending".equals(p.getStatus())).collect(Collectors.toList());
            if (pending.isEmpty()) return "No pending fees found. All payments are completed!";
            StringBuilder sb = new StringBuilder("**Pending Fees (" + pending.size() + "):**\n\n");
            sb.append("| Student | Fee | Amount | Due Date |\n|---|---|---|---|\n");
            for (Payment p : pending) {
                sb.append(String.format("| %s | %s | $%.2f | %s |\n", p.getStudentName(), p.getFeeName(), p.getAmount(), p.getPaymentDate()));
            }
            double totalPending = pending.stream().mapToDouble(Payment::getAmount).sum();
            sb.append(String.format("\n**Total Pending: $%.2f**", totalPending));
            return sb.toString();
        }

        if (lower.contains("collected") || lower.contains("received") || lower.contains("total paid") || (lower.contains("total") && lower.contains("payment"))) {
            Object tc = stats.get("totalCollected");
            return String.format("**Total Collected: $%.2f**\nCompleted payments: %s\nPending payments: %s",
                tc instanceof Number ? ((Number) tc).doubleValue() : 0,
                stats.get("completedPayments"), stats.get("pendingPayments"));
        }

        if (lower.contains("student") && (lower.contains("all") || lower.contains("list") || lower.contains("show"))) {
            List<Student> students = analyticsService.getAllStudents();
            StringBuilder sb = new StringBuilder("**All Students (" + students.size() + "):**\n\n| Name | Grade | Section | Status |\n|---|---|---|---|\n");
            for (Student s : students) {
                sb.append(String.format("| %s | %s | %s | %s |\n", s.getName(), s.getGrade(), s.getSection(), s.getStatus()));
            }
            return sb.toString();
        }

        if (lower.contains("fee") && (lower.contains("all") || lower.contains("list") || lower.contains("show") || lower.contains("type"))) {
            List<Fee> fees = analyticsService.getAllFees();
            StringBuilder sb = new StringBuilder("**All Fee Types (" + fees.size() + "):**\n\n| Name | Amount | Category |\n|---|---|---|\n");
            for (Fee f : fees) {
                sb.append(String.format("| %s | $%.2f | %s |\n", f.getName(), f.getAmount(), f.getCategory()));
            }
            sb.append(String.format("\n**Total: $%.2f**", stats.get("feeTotal")));
            return sb.toString();
        }

        if (lower.contains("summary") || lower.contains("overview") || lower.contains("dashboard")) {
            Object tc = stats.get("totalCollected");
            return String.format(
                "**School Fee Dashboard Summary**\n\n" +
                "- **Fee Types:** %s (Total: $%.2f)\n" +
                "- **Students:** %s (Active: %s)\n" +
                "- **Payments:** $%.2f collected, $%.2f pending\n" +
                "- **Completed:** %s | **Pending:** %s",
                stats.get("feeCount"), stats.get("feeTotal"),
                stats.get("studentCount"), stats.get("activeStudents"),
                tc instanceof Number ? ((Number) tc).doubleValue() : 0,
                stats.get("totalPending"), stats.get("completedPayments"), stats.get("pendingPayments"));
        }

        return "I can answer questions about fees, students, payments, and analytics. Try asking: \"show pending fees\", \"list all students\", \"total collected\", or \"fee summary\".";
    }
}
