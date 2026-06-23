package s21.di;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@ConfigurationProperties("scheduler")
public record SchedulingConfiguration(
        boolean enabled,
        int initialDelayService,
        int fixedDelayService
) {
}
