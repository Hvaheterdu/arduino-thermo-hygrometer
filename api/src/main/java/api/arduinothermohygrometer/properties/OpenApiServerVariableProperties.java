package api.arduinothermohygrometer.properties;

import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.bind.Name;
import org.springframework.validation.annotation.Validated;

@Validated
public record OpenApiServerVariableProperties(@Name("default") @NotNull String defaultValue) {}
