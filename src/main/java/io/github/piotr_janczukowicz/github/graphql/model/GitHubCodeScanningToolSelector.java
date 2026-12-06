package io.github.piotr_janczukowicz.github.graphql.model;

public interface GitHubCodeScanningToolSelector {

    String alertsThreshold();

    String securityAlertsThreshold();

    String tool();
}
