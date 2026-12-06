package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCodeScanningToolInput(String alertsThreshold, String securityAlertsThreshold, String tool) {
    public GitHubCodeScanningToolInput {
        requireNonNull(alertsThreshold, "alertsThreshold");
        requireNonNull(securityAlertsThreshold, "securityAlertsThreshold");
        requireNonNull(tool, "tool");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("alertsThreshold", alertsThreshold)
                .value("securityAlertsThreshold", securityAlertsThreshold)
                .value("tool", tool)
                .build();
    }
}
