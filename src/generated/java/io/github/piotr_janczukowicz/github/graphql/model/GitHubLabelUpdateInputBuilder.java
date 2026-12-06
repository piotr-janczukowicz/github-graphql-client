package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLabelUpdateInputBuilder {

    private GitHubIssueEventConfidenceLevel confidence;
    private String labelId;
    private String rationale;
    private Boolean suggest;

    private GitHubLabelUpdateInputBuilder() {}

    public static GitHubLabelUpdateInputBuilder builder() {
        return new GitHubLabelUpdateInputBuilder();
    }

    public static GitHubLabelUpdateInputBuilder builder(final GitHubLabelUpdateInput from) {
        return new GitHubLabelUpdateInputBuilder()
                .confidence(from.confidence())
                .labelId(from.labelId())
                .rationale(from.rationale())
                .suggest(from.suggest());
    }

    public GitHubLabelUpdateInputBuilder confidence(final GitHubIssueEventConfidenceLevel confidence) {
        this.confidence = confidence;
        return this;
    }

    public GitHubLabelUpdateInputBuilder labelId(final String labelId) {
        this.labelId = labelId;
        return this;
    }

    public GitHubLabelUpdateInputBuilder rationale(final String rationale) {
        this.rationale = rationale;
        return this;
    }

    public GitHubLabelUpdateInputBuilder suggest(final Boolean suggest) {
        this.suggest = suggest;
        return this;
    }

    public GitHubLabelUpdateInput build() {
        return new GitHubLabelUpdateInput(confidence, labelId, rationale, suggest);
    }
}
