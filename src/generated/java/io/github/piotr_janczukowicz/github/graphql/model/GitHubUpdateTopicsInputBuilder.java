package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateTopicsInputBuilder {

    private String clientMutationId;
    private String repositoryId;
    private List<String> topicNames;

    private GitHubUpdateTopicsInputBuilder() {}

    public static GitHubUpdateTopicsInputBuilder builder() {
        return new GitHubUpdateTopicsInputBuilder();
    }

    public static GitHubUpdateTopicsInputBuilder builder(final GitHubUpdateTopicsInput from) {
        return new GitHubUpdateTopicsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .repositoryId(from.repositoryId())
                .topicNames(from.topicNames());
    }

    public GitHubUpdateTopicsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateTopicsInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubUpdateTopicsInputBuilder topicNames(final List<String> topicNames) {
        this.topicNames = topicNames;
        return this;
    }

    public GitHubUpdateTopicsInput build() {
        return new GitHubUpdateTopicsInput(clientMutationId, repositoryId, topicNames);
    }
}
