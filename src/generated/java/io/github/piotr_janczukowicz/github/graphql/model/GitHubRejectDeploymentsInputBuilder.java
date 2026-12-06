package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRejectDeploymentsInputBuilder {

    private String clientMutationId;
    private String comment;
    private List<String> environmentIds;
    private String workflowRunId;

    private GitHubRejectDeploymentsInputBuilder() {}

    public static GitHubRejectDeploymentsInputBuilder builder() {
        return new GitHubRejectDeploymentsInputBuilder();
    }

    public static GitHubRejectDeploymentsInputBuilder builder(final GitHubRejectDeploymentsInput from) {
        return new GitHubRejectDeploymentsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .comment(from.comment())
                .environmentIds(from.environmentIds())
                .workflowRunId(from.workflowRunId());
    }

    public GitHubRejectDeploymentsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRejectDeploymentsInputBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public GitHubRejectDeploymentsInputBuilder environmentIds(final List<String> environmentIds) {
        this.environmentIds = environmentIds;
        return this;
    }

    public GitHubRejectDeploymentsInputBuilder workflowRunId(final String workflowRunId) {
        this.workflowRunId = workflowRunId;
        return this;
    }

    public GitHubRejectDeploymentsInput build() {
        return new GitHubRejectDeploymentsInput(clientMutationId, comment, environmentIds, workflowRunId);
    }
}
