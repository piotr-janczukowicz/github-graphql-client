package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateIssueTypeInputBuilder {

    private String clientMutationId;
    private GitHubIssueTypeColor color;
    private String description;
    private Boolean isEnabled;
    private String issueTypeId;
    private String name;

    private GitHubUpdateIssueTypeInputBuilder() {}

    public static GitHubUpdateIssueTypeInputBuilder builder() {
        return new GitHubUpdateIssueTypeInputBuilder();
    }

    public static GitHubUpdateIssueTypeInputBuilder builder(final GitHubUpdateIssueTypeInput from) {
        return new GitHubUpdateIssueTypeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .color(from.color())
                .description(from.description())
                .isEnabled(from.isEnabled())
                .issueTypeId(from.issueTypeId())
                .name(from.name());
    }

    public GitHubUpdateIssueTypeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateIssueTypeInputBuilder color(final GitHubIssueTypeColor color) {
        this.color = color;
        return this;
    }

    public GitHubUpdateIssueTypeInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateIssueTypeInputBuilder isEnabled(final Boolean isEnabled) {
        this.isEnabled = isEnabled;
        return this;
    }

    public GitHubUpdateIssueTypeInputBuilder issueTypeId(final String issueTypeId) {
        this.issueTypeId = issueTypeId;
        return this;
    }

    public GitHubUpdateIssueTypeInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateIssueTypeInput build() {
        return new GitHubUpdateIssueTypeInput(clientMutationId, color, description, isEnabled, issueTypeId, name);
    }
}
