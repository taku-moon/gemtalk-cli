package service;

import com.google.gson.Gson;
import model.RequestPayload;
import model.ResponseData;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class GeminiService {

    private static final String API_URL = System.getenv("GEMINI_API_URL");
    private static final String API_KEY = System.getenv("GEMINI_API_KEY");

    private final HttpClient client = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    private final List<RequestPayload.Content> chatHistory = new ArrayList<>();

    public String chatWithMemory(String input) {
        if (!isEnvironmentReady()) {
            return "환경 변수가 설정되어 있지 않습니다.";
        }
        if (input == null || input.isBlank()) {
            return "입력이 비어 있습니다.";
        }

        try {
            RequestPayload payload = buildPayload(input);
            String requestBody = gson.toJson(payload);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(API_URL))
                    .header("x-goog-api-key", API_KEY)
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            String answer = parseResponse(response.body());

            saveChatHistory(input, answer);
            return answer;

        } catch (Exception e) {
            return "오류 발생: " + e.getMessage();
        }
    }

    private boolean isEnvironmentReady() {
        return API_KEY != null && !API_KEY.isBlank() && API_URL != null && !API_URL.isBlank();
    }

    private RequestPayload buildPayload(String userInput) {
        RequestPayload payload = new RequestPayload();
        payload.getContents().addAll(chatHistory);
        payload.addMessage("user", userInput);
        return payload;
    }

    private String parseResponse(String responseBody) {
        ResponseData data = gson.fromJson(responseBody, ResponseData.class);

        if (data == null || data.getCandidates() == null || data.getCandidates().isEmpty()) {
            return "응답이 없습니다.";
        }

        return data.getFirstText();
    }

    private void saveChatHistory(String userInput, String answer) {
        chatHistory.add(new RequestPayload.Content("user", userInput));
        chatHistory.add(new RequestPayload.Content("model", answer));
    }
}
