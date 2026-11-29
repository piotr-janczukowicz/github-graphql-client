package io.github.piotr_janczukowicz.github.graphql.model;

public interface CodeScanningToolSelector {

    String alertsThreshold();

    String securityAlertsThreshold();

    String tool();
}
