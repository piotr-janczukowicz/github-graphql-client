package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeclineTopicSuggestionInputBuilder {

    private String clientMutationId;
    private String name;
    private GitHubTopicSuggestionDeclineReason reason;
    private String repositoryId;

    private GitHubDeclineTopicSuggestionInputBuilder() {}

    public static GitHubDeclineTopicSuggestionInputBuilder builder() {
        return new GitHubDeclineTopicSuggestionInputBuilder();
    }

    public static GitHubDeclineTopicSuggestionInputBuilder builder(final GitHubDeclineTopicSuggestionInput from) {
        return new GitHubDeclineTopicSuggestionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .reason(from.reason())
                .repositoryId(from.repositoryId());
    }

    public GitHubDeclineTopicSuggestionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeclineTopicSuggestionInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubDeclineTopicSuggestionInputBuilder reason(final GitHubTopicSuggestionDeclineReason reason) {
        this.reason = reason;
        return this;
    }

    public GitHubDeclineTopicSuggestionInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubDeclineTopicSuggestionInput build() {
        return new GitHubDeclineTopicSuggestionInput(clientMutationId, name, reason, repositoryId);
    }
}
