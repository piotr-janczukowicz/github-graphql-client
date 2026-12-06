package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateProjectInputBuilder {

    private String body;
    private String clientMutationId;
    private String name;
    private String ownerId;
    private List<String> repositoryIds;
    private GitHubProjectTemplate template;

    private GitHubCreateProjectInputBuilder() {}

    public static GitHubCreateProjectInputBuilder builder() {
        return new GitHubCreateProjectInputBuilder();
    }

    public static GitHubCreateProjectInputBuilder builder(final GitHubCreateProjectInput from) {
        return new GitHubCreateProjectInputBuilder()
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .ownerId(from.ownerId())
                .repositoryIds(from.repositoryIds())
                .template(from.template());
    }

    public GitHubCreateProjectInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubCreateProjectInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateProjectInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateProjectInputBuilder ownerId(final String ownerId) {
        this.ownerId = ownerId;
        return this;
    }

    public GitHubCreateProjectInputBuilder repositoryIds(final List<String> repositoryIds) {
        this.repositoryIds = repositoryIds;
        return this;
    }

    public GitHubCreateProjectInputBuilder template(final GitHubProjectTemplate template) {
        this.template = template;
        return this;
    }

    public GitHubCreateProjectInput build() {
        return new GitHubCreateProjectInput(body, clientMutationId, name, ownerId, repositoryIds, template);
    }
}
