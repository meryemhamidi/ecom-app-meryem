package ma.hamidi.analyticsservice.repositories;

import ma.hamidi.analyticsservice.entities.AnalyticsEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnalyticsEventRepository extends JpaRepository<AnalyticsEvent, Long> {
}
