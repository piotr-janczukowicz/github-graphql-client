package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateIssueTypeInputBuilder {

    private String clientMutationId;
    private GitHubIssueTypeColor color;
    private String description;
    private Boolean isEnabled;
    private String name;
    private String ownerId;

    private GitHubCreateIssueTypeInputBuilder() {}

    public static GitHubCreateIssueTypeInputBuilder builder() {
        return new GitHubCreateIssueTypeInputBuilder();
    }

    public static GitHubCreateIssueTypeInputBuilder builder(final GitHubCreateIssueTypeInput from) {
        return new GitHubCreateIssueTypeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .color(from.color())
                .description(from.description())
                .isEnabled(from.isEnabled())
                .name(from.name())
                .ownerId(from.ownerId());
    }

    public GitHubCreateIssueTypeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateIssueTypeInputBuilder color(final GitHubIssueTypeColor color) {
        this.color = color;
        return this;
    }

    public GitHubCreateIssueTypeInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateIssueTypeInputBuilder isEnabled(final Boolean isEnabled) {
        this.isEnabled = isEnabled;
        return this;
    }

    public GitHubCreateIssueTypeInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateIssueTypeInputBuilder ownerId(final String ownerId) {
        this.ownerId = ownerId;
        return this;
    }

    public GitHubCreateIssueTypeInput build() {
        return new GitHubCreateIssueTypeInput(clientMutationId, color, description, isEnabled, name, ownerId);
    }
}
