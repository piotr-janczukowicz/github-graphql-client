package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAssigneeUpdateInputBuilder {

    private String actorId;
    private GitHubIssueEventConfidenceLevel confidence;
    private String rationale;
    private Boolean suggest;

    private GitHubAssigneeUpdateInputBuilder() {}

    public static GitHubAssigneeUpdateInputBuilder builder() {
        return new GitHubAssigneeUpdateInputBuilder();
    }

    public static GitHubAssigneeUpdateInputBuilder builder(final GitHubAssigneeUpdateInput from) {
        return new GitHubAssigneeUpdateInputBuilder()
                .actorId(from.actorId())
                .confidence(from.confidence())
                .rationale(from.rationale())
                .suggest(from.suggest());
    }

    public GitHubAssigneeUpdateInputBuilder actorId(final String actorId) {
        this.actorId = actorId;
        return this;
    }

    public GitHubAssigneeUpdateInputBuilder confidence(final GitHubIssueEventConfidenceLevel confidence) {
        this.confidence = confidence;
        return this;
    }

    public GitHubAssigneeUpdateInputBuilder rationale(final String rationale) {
        this.rationale = rationale;
        return this;
    }

    public GitHubAssigneeUpdateInputBuilder suggest(final Boolean suggest) {
        this.suggest = suggest;
        return this;
    }

    public GitHubAssigneeUpdateInput build() {
        return new GitHubAssigneeUpdateInput(actorId, confidence, rationale, suggest);
    }
}
