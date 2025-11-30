package com.cdac.sap.service;

import com.amazonaws.services.lambda.AWSLambda;
import com.amazonaws.services.lambda.AWSLambdaClientBuilder;
import com.amazonaws.services.lambda.model.InvocationType;
import com.amazonaws.services.lambda.model.InvokeRequest;
import com.amazonaws.services.lambda.model.InvokeResult;
import com.cdac.sap.dto.PerformanceDTO;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Service
public class AwsService {

    @Value("${aws.region}")
    private String region;

    @Value("${aws.lambda.function-name}")
    private String lambdaFunctionName;

    @Value("${aws.s3.bucket}")
    private String s3Bucket;

    private final ObjectMapper objectMapper = new ObjectMapper();

    public String generateAndSendReport(Long studentId, PerformanceDTO performance, String studentEmail) {
        try {
            // Prepare payload for Lambda
            Map<String, Object> payload = new HashMap<>();
            payload.put("studentId", studentId);
            payload.put("studentEmail", studentEmail);
            payload.put("performance", performance);
            payload.put("s3Bucket", s3Bucket);

            String payloadJson = objectMapper.writeValueAsString(payload);

            AWSLambda lambda = AWSLambdaClientBuilder.standard()
                    .withRegion(region)
                    .build();

            InvokeRequest invokeRequest = new InvokeRequest()
                    .withFunctionName(lambdaFunctionName)
                    .withInvocationType(InvocationType.RequestResponse)
                    .withPayload(payloadJson);

            // Invoke Lambda
            InvokeResult invokeResult = lambda.invoke(invokeRequest);

            // Convert payload bytes to String
            String response = new String(invokeResult.getPayload().array(), StandardCharsets.UTF_8);

            // Log response for debugging
            System.out.println("Lambda Response: " + response);

            // Parse JSON response
            Map<String, Object> responseMap = objectMapper.readValue(response, Map.class);

            // Lambda returns "pdfUrl"
            String pdfUrl = (String) responseMap.get("pdfUrl");

            if (pdfUrl == null || pdfUrl.isEmpty()) {
                throw new RuntimeException("Lambda did not return pdfUrl. Response: " + response);
            }

            return pdfUrl;

        } catch (Exception e) {
            throw new RuntimeException("Failed to generate report using Lambda", e);
        }
    }
}

