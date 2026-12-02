package api.arduinothermohygrometer.repository;

import api.arduinothermohygrometer.model.Battery;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BatteryRepository {
  Optional<Battery> getBatteryById(UUID id);

  List<Battery> getBatteryByTimestamp(LocalDateTime timestamp);

  List<Battery> getBatteriesByDate(LocalDate date);

  Optional<Battery> createBattery(Battery battery);

  void deleteBatteryByTimestamp(LocalDateTime timestamp);

  void deleteBatteriesByDate(LocalDate date);
}
