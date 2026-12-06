package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubApproveDeploymentsInputBuilder {

    private String clientMutationId;
    private String comment;
    private List<String> environmentIds;
    private String workflowRunId;

    private GitHubApproveDeploymentsInputBuilder() {}

    public static GitHubApproveDeploymentsInputBuilder builder() {
        return new GitHubApproveDeploymentsInputBuilder();
    }

    public static GitHubApproveDeploymentsInputBuilder builder(final GitHubApproveDeploymentsInput from) {
        return new GitHubApproveDeploymentsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .comment(from.comment())
                .environmentIds(from.environmentIds())
                .workflowRunId(from.workflowRunId());
    }

    public GitHubApproveDeploymentsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubApproveDeploymentsInputBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public GitHubApproveDeploymentsInputBuilder environmentIds(final List<String> environmentIds) {
        this.environmentIds = environmentIds;
        return this;
    }

    public GitHubApproveDeploymentsInputBuilder workflowRunId(final String workflowRunId) {
        this.workflowRunId = workflowRunId;
        return this;
    }

    public GitHubApproveDeploymentsInput build() {
        return new GitHubApproveDeploymentsInput(clientMutationId, comment, environmentIds, workflowRunId);
    }
}
