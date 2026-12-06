package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubCreateProjectV2StatusUpdateInputBuilder {

    private String body;
    private String clientMutationId;
    private String projectId;
    private LocalDate startDate;
    private GitHubProjectV2StatusUpdateStatus status;
    private LocalDate targetDate;

    private GitHubCreateProjectV2StatusUpdateInputBuilder() {}

    public static GitHubCreateProjectV2StatusUpdateInputBuilder builder() {
        return new GitHubCreateProjectV2StatusUpdateInputBuilder();
    }

    public static GitHubCreateProjectV2StatusUpdateInputBuilder builder(final GitHubCreateProjectV2StatusUpdateInput from) {
        return new GitHubCreateProjectV2StatusUpdateInputBuilder()
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .projectId(from.projectId())
                .startDate(from.startDate())
                .status(from.status())
                .targetDate(from.targetDate());
    }

    public GitHubCreateProjectV2StatusUpdateInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubCreateProjectV2StatusUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateProjectV2StatusUpdateInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubCreateProjectV2StatusUpdateInputBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitHubCreateProjectV2StatusUpdateInputBuilder status(final GitHubProjectV2StatusUpdateStatus status) {
        this.status = status;
        return this;
    }

    public GitHubCreateProjectV2StatusUpdateInputBuilder targetDate(final LocalDate targetDate) {
        this.targetDate = targetDate;
        return this;
    }

    public GitHubCreateProjectV2StatusUpdateInput build() {
        return new GitHubCreateProjectV2StatusUpdateInput(body, clientMutationId, projectId, startDate, status, targetDate);
    }
}
