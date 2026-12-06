package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubUpdateCheckRunInputBuilder {

    private List<GitHubCheckRunAction> actions;
    private String checkRunId;
    private String clientMutationId;
    private Instant completedAt;
    private GitHubCheckConclusionState conclusion;
    private String detailsUrl;
    private String externalId;
    private String name;
    private GitHubCheckRunOutput output;
    private String repositoryId;
    private Instant startedAt;
    private GitHubRequestableCheckStatusState status;

    private GitHubUpdateCheckRunInputBuilder() {}

    public static GitHubUpdateCheckRunInputBuilder builder() {
        return new GitHubUpdateCheckRunInputBuilder();
    }

    public static GitHubUpdateCheckRunInputBuilder builder(final GitHubUpdateCheckRunInput from) {
        return new GitHubUpdateCheckRunInputBuilder()
                .actions(from.actions())
                .checkRunId(from.checkRunId())
                .clientMutationId(from.clientMutationId())
                .completedAt(from.completedAt())
                .conclusion(from.conclusion())
                .detailsUrl(from.detailsUrl())
                .externalId(from.externalId())
                .name(from.name())
                .output(from.output())
                .repositoryId(from.repositoryId())
                .startedAt(from.startedAt())
                .status(from.status());
    }

    public GitHubUpdateCheckRunInputBuilder actions(final List<GitHubCheckRunAction> actions) {
        this.actions = actions;
        return this;
    }

    public GitHubUpdateCheckRunInputBuilder checkRunId(final String checkRunId) {
        this.checkRunId = checkRunId;
        return this;
    }

    public GitHubUpdateCheckRunInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateCheckRunInputBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubUpdateCheckRunInputBuilder conclusion(final GitHubCheckConclusionState conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubUpdateCheckRunInputBuilder detailsUrl(final String detailsUrl) {
        this.detailsUrl = detailsUrl;
        return this;
    }

    public GitHubUpdateCheckRunInputBuilder externalId(final String externalId) {
        this.externalId = externalId;
        return this;
    }

    public GitHubUpdateCheckRunInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateCheckRunInputBuilder output(final GitHubCheckRunOutput output) {
        this.output = output;
        return this;
    }

    public GitHubUpdateCheckRunInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubUpdateCheckRunInputBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubUpdateCheckRunInputBuilder status(final GitHubRequestableCheckStatusState status) {
        this.status = status;
        return this;
    }

    public GitHubUpdateCheckRunInput build() {
        return new GitHubUpdateCheckRunInput(actions, checkRunId, clientMutationId, completedAt, conclusion, detailsUrl, externalId, name, output, repositoryId, startedAt, status);
    }
}
