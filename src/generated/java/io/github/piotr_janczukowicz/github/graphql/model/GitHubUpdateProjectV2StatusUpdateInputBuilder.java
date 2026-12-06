package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitHubUpdateProjectV2StatusUpdateInputBuilder {

    private String body;
    private String clientMutationId;
    private LocalDate startDate;
    private GitHubProjectV2StatusUpdateStatus status;
    private String statusUpdateId;
    private LocalDate targetDate;

    private GitHubUpdateProjectV2StatusUpdateInputBuilder() {}

    public static GitHubUpdateProjectV2StatusUpdateInputBuilder builder() {
        return new GitHubUpdateProjectV2StatusUpdateInputBuilder();
    }

    public static GitHubUpdateProjectV2StatusUpdateInputBuilder builder(final GitHubUpdateProjectV2StatusUpdateInput from) {
        return new GitHubUpdateProjectV2StatusUpdateInputBuilder()
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .startDate(from.startDate())
                .status(from.status())
                .statusUpdateId(from.statusUpdateId())
                .targetDate(from.targetDate());
    }

    public GitHubUpdateProjectV2StatusUpdateInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubUpdateProjectV2StatusUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateProjectV2StatusUpdateInputBuilder startDate(final LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitHubUpdateProjectV2StatusUpdateInputBuilder status(final GitHubProjectV2StatusUpdateStatus status) {
        this.status = status;
        return this;
    }

    public GitHubUpdateProjectV2StatusUpdateInputBuilder statusUpdateId(final String statusUpdateId) {
        this.statusUpdateId = statusUpdateId;
        return this;
    }

    public GitHubUpdateProjectV2StatusUpdateInputBuilder targetDate(final LocalDate targetDate) {
        this.targetDate = targetDate;
        return this;
    }

    public GitHubUpdateProjectV2StatusUpdateInput build() {
        return new GitHubUpdateProjectV2StatusUpdateInput(body, clientMutationId, startDate, status, statusUpdateId, targetDate);
    }
}
