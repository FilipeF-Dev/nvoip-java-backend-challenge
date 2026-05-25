package RestAPI.com.br.TestNvoipJava.demo.config;

import feign.RequestInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NvoipFeignConfig {

    @Value("${nvoip.api.key}")
    private String token;

    @Bean
    public RequestInterceptor requestInterceptor() {
        return template -> {
            template.query("napikey", token);
        };
    }
}
