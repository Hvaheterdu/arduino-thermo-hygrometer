package api.arduinothermohygrometer.base;

import api.arduinothermohygrometer.properties.CorsProperties;
import api.arduinothermohygrometer.properties.SecurityProperties;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

public abstract class WebMvcTestBase {
  @MockitoBean protected CorsProperties corsProperties;

  @MockitoBean protected SecurityProperties securityProperties;
}
