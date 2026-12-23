
package com.ezynotes.ezynotes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.actuate.autoconfigure.metrics.SystemMetricsAutoConfiguration;

@SpringBootApplication(exclude = {
    SystemMetricsAutoConfiguration.class
})
public class EzynotesApplication {

    public static void main(String[] args) {
        SpringApplication.run(EzynotesApplication.class, args);
    }
}
