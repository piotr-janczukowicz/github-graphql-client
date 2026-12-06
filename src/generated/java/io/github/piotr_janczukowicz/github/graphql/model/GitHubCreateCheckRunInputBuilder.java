package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubCreateCheckRunInputBuilder {

    private List<GitHubCheckRunAction> actions;
    private String clientMutationId;
    private Instant completedAt;
    private GitHubCheckConclusionState conclusion;
    private String detailsUrl;
    private String externalId;
    private String headSha;
    private String name;
    private GitHubCheckRunOutput output;
    private String repositoryId;
    private Instant startedAt;
    private GitHubRequestableCheckStatusState status;

    private GitHubCreateCheckRunInputBuilder() {}

    public static GitHubCreateCheckRunInputBuilder builder() {
        return new GitHubCreateCheckRunInputBuilder();
    }

    public static GitHubCreateCheckRunInputBuilder builder(final GitHubCreateCheckRunInput from) {
        return new GitHubCreateCheckRunInputBuilder()
                .actions(from.actions())
                .clientMutationId(from.clientMutationId())
                .completedAt(from.completedAt())
                .conclusion(from.conclusion())
                .detailsUrl(from.detailsUrl())
                .externalId(from.externalId())
                .headSha(from.headSha())
                .name(from.name())
                .output(from.output())
                .repositoryId(from.repositoryId())
                .startedAt(from.startedAt())
                .status(from.status());
    }

    public GitHubCreateCheckRunInputBuilder actions(final List<GitHubCheckRunAction> actions) {
        this.actions = actions;
        return this;
    }

    public GitHubCreateCheckRunInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateCheckRunInputBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubCreateCheckRunInputBuilder conclusion(final GitHubCheckConclusionState conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubCreateCheckRunInputBuilder detailsUrl(final String detailsUrl) {
        this.detailsUrl = detailsUrl;
        return this;
    }

    public GitHubCreateCheckRunInputBuilder externalId(final String externalId) {
        this.externalId = externalId;
        return this;
    }

    public GitHubCreateCheckRunInputBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubCreateCheckRunInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateCheckRunInputBuilder output(final GitHubCheckRunOutput output) {
        this.output = output;
        return this;
    }

    public GitHubCreateCheckRunInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubCreateCheckRunInputBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubCreateCheckRunInputBuilder status(final GitHubRequestableCheckStatusState status) {
        this.status = status;
        return this;
    }

    public GitHubCreateCheckRunInput build() {
        return new GitHubCreateCheckRunInput(actions, clientMutationId, completedAt, conclusion, detailsUrl, externalId, headSha, name, output, repositoryId, startedAt, status);
    }
}
