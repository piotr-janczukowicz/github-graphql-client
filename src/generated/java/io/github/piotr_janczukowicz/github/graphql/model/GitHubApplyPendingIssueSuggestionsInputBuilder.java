package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubApplyPendingIssueSuggestionsInputBuilder {

    private String actorId;
    private String clientMutationId;
    private String issueId;
    private List<GitHubPendingIssueSuggestionRef> suggestions;

    private GitHubApplyPendingIssueSuggestionsInputBuilder() {}

    public static GitHubApplyPendingIssueSuggestionsInputBuilder builder() {
        return new GitHubApplyPendingIssueSuggestionsInputBuilder();
    }

    public static GitHubApplyPendingIssueSuggestionsInputBuilder builder(final GitHubApplyPendingIssueSuggestionsInput from) {
        return new GitHubApplyPendingIssueSuggestionsInputBuilder()
                .actorId(from.actorId())
                .clientMutationId(from.clientMutationId())
                .issueId(from.issueId())
                .suggestions(from.suggestions());
    }

    public GitHubApplyPendingIssueSuggestionsInputBuilder actorId(final String actorId) {
        this.actorId = actorId;
        return this;
    }

    public GitHubApplyPendingIssueSuggestionsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubApplyPendingIssueSuggestionsInputBuilder issueId(final String issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubApplyPendingIssueSuggestionsInputBuilder suggestions(final List<GitHubPendingIssueSuggestionRef> suggestions) {
        this.suggestions = suggestions;
        return this;
    }

    public GitHubApplyPendingIssueSuggestionsInput build() {
        return new GitHubApplyPendingIssueSuggestionsInput(actorId, clientMutationId, issueId, suggestions);
    }
}
