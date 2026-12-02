package api.arduinothermohygrometer.repository;

import api.arduinothermohygrometer.model.Temperature;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface TemperatureRepository {
  Optional<Temperature> getTemperatureById(UUID id);

  List<Temperature> getTemperatureByTimestamp(LocalDateTime timestamp);

  List<Temperature> getTemperaturesByDate(LocalDate date);

  Optional<Temperature> createTemperature(Temperature temperature);

  void deleteTemperatureByTimestamp(LocalDateTime timestamp);

  void deleteTemperaturesByDate(LocalDate date);
}
