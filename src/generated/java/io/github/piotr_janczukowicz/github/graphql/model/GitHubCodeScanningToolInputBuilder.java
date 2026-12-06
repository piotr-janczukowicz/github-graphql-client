package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeScanningToolInputBuilder {

    private String alertsThreshold;
    private String securityAlertsThreshold;
    private String tool;

    private GitHubCodeScanningToolInputBuilder() {}

    public static GitHubCodeScanningToolInputBuilder builder() {
        return new GitHubCodeScanningToolInputBuilder();
    }

    public static GitHubCodeScanningToolInputBuilder builder(final GitHubCodeScanningToolInput from) {
        return new GitHubCodeScanningToolInputBuilder()
                .alertsThreshold(from.alertsThreshold())
                .securityAlertsThreshold(from.securityAlertsThreshold())
                .tool(from.tool());
    }

    public GitHubCodeScanningToolInputBuilder alertsThreshold(final String alertsThreshold) {
        this.alertsThreshold = alertsThreshold;
        return this;
    }

    public GitHubCodeScanningToolInputBuilder securityAlertsThreshold(final String securityAlertsThreshold) {
        this.securityAlertsThreshold = securityAlertsThreshold;
        return this;
    }

    public GitHubCodeScanningToolInputBuilder tool(final String tool) {
        this.tool = tool;
        return this;
    }

    public GitHubCodeScanningToolInput build() {
        return new GitHubCodeScanningToolInput(alertsThreshold, securityAlertsThreshold, tool);
    }
}
