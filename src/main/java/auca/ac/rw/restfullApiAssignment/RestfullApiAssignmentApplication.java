package auca.ac.rw.restfullApiAssignment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "ac.rw.restfullApiAssignment")
public class RestfullApiAssignmentApplication {
    public static void main(String[] args) {
        SpringApplication.run(RestfullApiAssignmentApplication.class, args);
    }
}
