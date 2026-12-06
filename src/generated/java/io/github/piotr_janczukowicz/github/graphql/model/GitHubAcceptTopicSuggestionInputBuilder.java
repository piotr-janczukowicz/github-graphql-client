package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAcceptTopicSuggestionInputBuilder {

    private String clientMutationId;
    private String name;
    private String repositoryId;

    private GitHubAcceptTopicSuggestionInputBuilder() {}

    public static GitHubAcceptTopicSuggestionInputBuilder builder() {
        return new GitHubAcceptTopicSuggestionInputBuilder();
    }

    public static GitHubAcceptTopicSuggestionInputBuilder builder(final GitHubAcceptTopicSuggestionInput from) {
        return new GitHubAcceptTopicSuggestionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .repositoryId(from.repositoryId());
    }

    public GitHubAcceptTopicSuggestionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAcceptTopicSuggestionInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubAcceptTopicSuggestionInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubAcceptTopicSuggestionInput build() {
        return new GitHubAcceptTopicSuggestionInput(clientMutationId, name, repositoryId);
    }
}
