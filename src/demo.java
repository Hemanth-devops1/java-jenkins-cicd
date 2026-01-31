@RestController
@SpringBootApplication
public class DemoApplication {

    @GetMapping("/health")
    public String health() {
        return "Application is running";
    }

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
