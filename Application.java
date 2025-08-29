@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    CommandLineRunner run(WebhookService webhookService) {
        return args -> webhookService.execute();
    }
}
