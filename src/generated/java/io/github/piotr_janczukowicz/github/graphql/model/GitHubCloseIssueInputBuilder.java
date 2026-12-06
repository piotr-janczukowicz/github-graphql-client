package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCloseIssueInputBuilder {

    private String clientMutationId;
    private GitHubIssueEventConfidenceLevel confidence;
    private String duplicateIssueId;
    private Boolean isSuggestion;
    private String issueId;
    private String rationale;
    private GitHubIssueClosedStateReason stateReason;

    private GitHubCloseIssueInputBuilder() {}

    public static GitHubCloseIssueInputBuilder builder() {
        return new GitHubCloseIssueInputBuilder();
    }

    public static GitHubCloseIssueInputBuilder builder(final GitHubCloseIssueInput from) {
        return new GitHubCloseIssueInputBuilder()
                .clientMutationId(from.clientMutationId())
                .confidence(from.confidence())
                .duplicateIssueId(from.duplicateIssueId())
                .isSuggestion(from.isSuggestion())
                .issueId(from.issueId())
                .rationale(from.rationale())
                .stateReason(from.stateReason());
    }

    public GitHubCloseIssueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCloseIssueInputBuilder confidence(final GitHubIssueEventConfidenceLevel confidence) {
        this.confidence = confidence;
        return this;
    }

    public GitHubCloseIssueInputBuilder duplicateIssueId(final String duplicateIssueId) {
        this.duplicateIssueId = duplicateIssueId;
        return this;
    }

    public GitHubCloseIssueInputBuilder isSuggestion(final Boolean isSuggestion) {
        this.isSuggestion = isSuggestion;
        return this;
    }

    public GitHubCloseIssueInputBuilder issueId(final String issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubCloseIssueInputBuilder rationale(final String rationale) {
        this.rationale = rationale;
        return this;
    }

    public GitHubCloseIssueInputBuilder stateReason(final GitHubIssueClosedStateReason stateReason) {
        this.stateReason = stateReason;
        return this;
    }

    public GitHubCloseIssueInput build() {
        return new GitHubCloseIssueInput(clientMutationId, confidence, duplicateIssueId, isSuggestion, issueId, rationale, stateReason);
    }
}
