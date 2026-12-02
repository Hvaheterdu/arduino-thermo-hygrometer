package api.arduinothermohygrometer.properties;

import jakarta.validation.constraints.NotEmpty;
import java.util.List;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@ConfigurationProperties(prefix = "springdoc")
@Validated
public record OpenApiServerProperties(@NotEmpty List<OpenApiSingleServerProperties> servers) {}
