package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRejectPendingIssueSuggestionsInputBuilder {

    private String actorId;
    private String clientMutationId;
    private String issueId;
    private List<GitHubPendingIssueSuggestionRef> suggestions;

    private GitHubRejectPendingIssueSuggestionsInputBuilder() {}

    public static GitHubRejectPendingIssueSuggestionsInputBuilder builder() {
        return new GitHubRejectPendingIssueSuggestionsInputBuilder();
    }

    public static GitHubRejectPendingIssueSuggestionsInputBuilder builder(final GitHubRejectPendingIssueSuggestionsInput from) {
        return new GitHubRejectPendingIssueSuggestionsInputBuilder()
                .actorId(from.actorId())
                .clientMutationId(from.clientMutationId())
                .issueId(from.issueId())
                .suggestions(from.suggestions());
    }

    public GitHubRejectPendingIssueSuggestionsInputBuilder actorId(final String actorId) {
        this.actorId = actorId;
        return this;
    }

    public GitHubRejectPendingIssueSuggestionsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRejectPendingIssueSuggestionsInputBuilder issueId(final String issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubRejectPendingIssueSuggestionsInputBuilder suggestions(final List<GitHubPendingIssueSuggestionRef> suggestions) {
        this.suggestions = suggestions;
        return this;
    }

    public GitHubRejectPendingIssueSuggestionsInput build() {
        return new GitHubRejectPendingIssueSuggestionsInput(actorId, clientMutationId, issueId, suggestions);
    }
}
