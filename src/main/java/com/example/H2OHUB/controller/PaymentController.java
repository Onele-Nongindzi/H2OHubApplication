package com.example.H2OHUB.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin(origins = "*")
public class PaymentController {

    // REPLACE WITH YOUR REAL PAYSTACK TEST SECRET KEY
    private static final String PAYSTACK_SECRET_KEY = "sk_test_0061115846f51942ecf0b68d07f199d48ffbf099";

    private final ObjectMapper mapper = new ObjectMapper();

    @PostMapping("/initialize")
    public ResponseEntity<Map<String, Object>> initializePayment(@RequestBody PaymentRequest request) throws Exception {
        URL url = new URL("https://api.paystack.co/transaction/initialize");
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("POST");
        con.setRequestProperty("Authorization", "Bearer " + PAYSTACK_SECRET_KEY);
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);

        Map<String, Object> payload = new HashMap<>();
        payload.put("email", request.getEmail());
        payload.put("amount", request.getAmountInKobo());
        payload.put("callback_url", "http://localhost:3000/success");
        payload.put("metadata", Map.of("order_id", request.getOrderId()));

        String jsonInputString = mapper.writeValueAsString(payload);

        try (OutputStream os = con.getOutputStream()) {
            byte[] input = jsonInputString.getBytes("utf-8");
            os.write(input, 0, input.length);
        }

        int code = con.getResponseCode();
        BufferedReader br = new BufferedReader(new InputStreamReader(
                code >= 200 && code < 300 ? con.getInputStream() : con.getErrorStream()
        ));

        StringBuilder response = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            response.append(line);
        }
        br.close();

        @SuppressWarnings("unchecked")
        Map<String, Object> result = mapper.readValue(response.toString(), Map.class);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/verify/{reference}")
    public ResponseEntity<Map<String, Object>> verifyPayment(@PathVariable String reference) throws Exception {
        URL url = new URL("https://api.paystack.co/transaction/verify/" + reference);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        con.setRequestProperty("Authorization", "Bearer " + PAYSTACK_SECRET_KEY);

        BufferedReader br = new BufferedReader(new InputStreamReader(con.getInputStream()));
        StringBuilder response = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            response.append(line);
        }
        br.close();

        @SuppressWarnings("unchecked")
        Map<String, Object> result = mapper.readValue(response.toString(), Map.class);
        return ResponseEntity.ok(result);
    }
}

class PaymentRequest {
    private String email;
    private int amountInKobo;
    private String orderId;

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getAmountInKobo() { return amountInKobo; }
    public void setAmountInKobo(int amountInKobo) { this.amountInKobo = amountInKobo; }
    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
}
