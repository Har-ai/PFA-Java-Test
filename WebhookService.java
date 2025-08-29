# PFA-Java-Test

    @Service
public class WebhookService {

    private final RestTemplate restTemplate;

    public WebhookService() {
        this.restTemplate = new RestTemplate();
    }

    public void execute() {
        String registrationNumber = "REG12347";
        String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("name", "John Doe");
        requestBody.put("regNo", registrationNumber);
        requestBody.put("email", "john@example.com");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, String>> entity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<GenerateWebhookResponse> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                entity,
                GenerateWebhookResponse.class
        );

        String webhook = response.getBody().getWebhook();
        String accessToken = response.getBody().getAccessToken();

        String finalQuery = "YOUR_FINAL_SQL_QUERY_HERE"; // Replace this with your SQL answer

        HttpHeaders postHeaders = new HttpHeaders();
        postHeaders.setContentType(MediaType.APPLICATION_JSON);
        postHeaders.setBearerAuth(accessToken);

        Map<String, String> queryMap = new HashMap<>();
        queryMap.put("finalQuery", finalQuery);

        HttpEntity<Map<String, String>> postEntity = new HttpEntity<>(queryMap, postHeaders);

        restTemplate.postForEntity(webhook, postEntity, String.class);
    }
}

