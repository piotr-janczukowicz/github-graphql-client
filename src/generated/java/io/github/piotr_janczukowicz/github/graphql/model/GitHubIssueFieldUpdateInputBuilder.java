package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueFieldUpdateInputBuilder {

    private String fieldName;
    private GitHubIssueFieldUpdateOperation operation;
    private String value;

    private GitHubIssueFieldUpdateInputBuilder() {}

    public static GitHubIssueFieldUpdateInputBuilder builder() {
        return new GitHubIssueFieldUpdateInputBuilder();
    }

    public static GitHubIssueFieldUpdateInputBuilder builder(final GitHubIssueFieldUpdateInput from) {
        return new GitHubIssueFieldUpdateInputBuilder()
                .fieldName(from.fieldName())
                .operation(from.operation())
                .value(from.value());
    }

    public GitHubIssueFieldUpdateInputBuilder fieldName(final String fieldName) {
        this.fieldName = fieldName;
        return this;
    }

    public GitHubIssueFieldUpdateInputBuilder operation(final GitHubIssueFieldUpdateOperation operation) {
        this.operation = operation;
        return this;
    }

    public GitHubIssueFieldUpdateInputBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubIssueFieldUpdateInput build() {
        return new GitHubIssueFieldUpdateInput(fieldName, operation, value);
    }
}
