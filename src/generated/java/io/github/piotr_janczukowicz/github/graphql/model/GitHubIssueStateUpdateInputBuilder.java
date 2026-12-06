package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueStateUpdateInputBuilder {

    private GitHubIssueEventConfidenceLevel confidence;
    private String duplicateIssueId;
    private String rationale;
    private GitHubIssueClosedStateReason stateReason;
    private Boolean suggest;
    private GitHubIssueState value;

    private GitHubIssueStateUpdateInputBuilder() {}

    public static GitHubIssueStateUpdateInputBuilder builder() {
        return new GitHubIssueStateUpdateInputBuilder();
    }

    public static GitHubIssueStateUpdateInputBuilder builder(final GitHubIssueStateUpdateInput from) {
        return new GitHubIssueStateUpdateInputBuilder()
                .confidence(from.confidence())
                .duplicateIssueId(from.duplicateIssueId())
                .rationale(from.rationale())
                .stateReason(from.stateReason())
                .suggest(from.suggest())
                .value(from.value());
    }

    public GitHubIssueStateUpdateInputBuilder confidence(final GitHubIssueEventConfidenceLevel confidence) {
        this.confidence = confidence;
        return this;
    }

    public GitHubIssueStateUpdateInputBuilder duplicateIssueId(final String duplicateIssueId) {
        this.duplicateIssueId = duplicateIssueId;
        return this;
    }

    public GitHubIssueStateUpdateInputBuilder rationale(final String rationale) {
        this.rationale = rationale;
        return this;
    }

    public GitHubIssueStateUpdateInputBuilder stateReason(final GitHubIssueClosedStateReason stateReason) {
        this.stateReason = stateReason;
        return this;
    }

    public GitHubIssueStateUpdateInputBuilder suggest(final Boolean suggest) {
        this.suggest = suggest;
        return this;
    }

    public GitHubIssueStateUpdateInputBuilder value(final GitHubIssueState value) {
        this.value = value;
        return this;
    }

    public GitHubIssueStateUpdateInput build() {
        return new GitHubIssueStateUpdateInput(confidence, duplicateIssueId, rationale, stateReason, suggest, value);
    }
}
