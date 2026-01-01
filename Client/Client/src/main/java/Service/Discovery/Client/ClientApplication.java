package Service.Discovery.Client;

import org.springframework.boot.SpringApplication;

// Wrapper main class to support run configurations expecting
// 'Service.Discovery.Client.ClientApplication' as the entry point.
// It delegates to the actual Spring Boot application class located at
// 'Service.Discovery.ClientApplication'.
public class ClientApplication {
    public static void main(String[] args) {
        SpringApplication.run(Service.Discovery.ClientApplication.class, args);
    }
}
