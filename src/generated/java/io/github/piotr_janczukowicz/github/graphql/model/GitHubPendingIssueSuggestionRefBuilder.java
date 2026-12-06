package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPendingIssueSuggestionRefBuilder {

    private String assigneeId;
    private String issueFieldId;
    private String issueTypeId;
    private GitHubPendingIssueSuggestionKind kind;
    private String labelId;

    private GitHubPendingIssueSuggestionRefBuilder() {}

    public static GitHubPendingIssueSuggestionRefBuilder builder() {
        return new GitHubPendingIssueSuggestionRefBuilder();
    }

    public static GitHubPendingIssueSuggestionRefBuilder builder(final GitHubPendingIssueSuggestionRef from) {
        return new GitHubPendingIssueSuggestionRefBuilder()
                .assigneeId(from.assigneeId())
                .issueFieldId(from.issueFieldId())
                .issueTypeId(from.issueTypeId())
                .kind(from.kind())
                .labelId(from.labelId());
    }

    public GitHubPendingIssueSuggestionRefBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitHubPendingIssueSuggestionRefBuilder issueFieldId(final String issueFieldId) {
        this.issueFieldId = issueFieldId;
        return this;
    }

    public GitHubPendingIssueSuggestionRefBuilder issueTypeId(final String issueTypeId) {
        this.issueTypeId = issueTypeId;
        return this;
    }

    public GitHubPendingIssueSuggestionRefBuilder kind(final GitHubPendingIssueSuggestionKind kind) {
        this.kind = kind;
        return this;
    }

    public GitHubPendingIssueSuggestionRefBuilder labelId(final String labelId) {
        this.labelId = labelId;
        return this;
    }

    public GitHubPendingIssueSuggestionRef build() {
        return new GitHubPendingIssueSuggestionRef(assigneeId, issueFieldId, issueTypeId, kind, labelId);
    }
}
