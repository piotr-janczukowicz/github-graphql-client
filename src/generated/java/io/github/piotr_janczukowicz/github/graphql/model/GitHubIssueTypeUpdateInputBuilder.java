package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubIssueTypeUpdateInputBuilder {

    private GitHubIssueEventConfidenceLevel confidence;
    private OptionalNull<String> issueTypeId;
    private String rationale;
    private Boolean suggest;

    private GitHubIssueTypeUpdateInputBuilder() {}

    public static GitHubIssueTypeUpdateInputBuilder builder() {
        return new GitHubIssueTypeUpdateInputBuilder();
    }

    public static GitHubIssueTypeUpdateInputBuilder builder(final GitHubIssueTypeUpdateInput from) {
        return new GitHubIssueTypeUpdateInputBuilder()
                .confidence(from.confidence())
                .issueTypeId(from.issueTypeId())
                .rationale(from.rationale())
                .suggest(from.suggest());
    }

    public GitHubIssueTypeUpdateInputBuilder confidence(final GitHubIssueEventConfidenceLevel confidence) {
        this.confidence = confidence;
        return this;
    }

    public GitHubIssueTypeUpdateInputBuilder issueTypeId(final OptionalNull<String> issueTypeId) {
        this.issueTypeId = issueTypeId;
        return this;
    }

    public GitHubIssueTypeUpdateInputBuilder rationale(final String rationale) {
        this.rationale = rationale;
        return this;
    }

    public GitHubIssueTypeUpdateInputBuilder suggest(final Boolean suggest) {
        this.suggest = suggest;
        return this;
    }

    public GitHubIssueTypeUpdateInput build() {
        return new GitHubIssueTypeUpdateInput(confidence, issueTypeId, rationale, suggest);
    }
}
