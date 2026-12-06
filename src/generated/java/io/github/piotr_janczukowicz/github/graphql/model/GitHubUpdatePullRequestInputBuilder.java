package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdatePullRequestInputBuilder {

    private List<String> assigneeIds;
    private String baseRefName;
    private String body;
    private String clientMutationId;
    private List<String> labelIds;
    private Boolean maintainerCanModify;
    private String milestoneId;
    private List<String> projectIds;
    private String pullRequestId;
    private GitHubPullRequestUpdateState state;
    private String title;

    private GitHubUpdatePullRequestInputBuilder() {}

    public static GitHubUpdatePullRequestInputBuilder builder() {
        return new GitHubUpdatePullRequestInputBuilder();
    }

    public static GitHubUpdatePullRequestInputBuilder builder(final GitHubUpdatePullRequestInput from) {
        return new GitHubUpdatePullRequestInputBuilder()
                .assigneeIds(from.assigneeIds())
                .baseRefName(from.baseRefName())
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .labelIds(from.labelIds())
                .maintainerCanModify(from.maintainerCanModify())
                .milestoneId(from.milestoneId())
                .projectIds(from.projectIds())
                .pullRequestId(from.pullRequestId())
                .state(from.state())
                .title(from.title());
    }

    public GitHubUpdatePullRequestInputBuilder assigneeIds(final List<String> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitHubUpdatePullRequestInputBuilder baseRefName(final String baseRefName) {
        this.baseRefName = baseRefName;
        return this;
    }

    public GitHubUpdatePullRequestInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubUpdatePullRequestInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdatePullRequestInputBuilder labelIds(final List<String> labelIds) {
        this.labelIds = labelIds;
        return this;
    }

    public GitHubUpdatePullRequestInputBuilder maintainerCanModify(final Boolean maintainerCanModify) {
        this.maintainerCanModify = maintainerCanModify;
        return this;
    }

    public GitHubUpdatePullRequestInputBuilder milestoneId(final String milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitHubUpdatePullRequestInputBuilder projectIds(final List<String> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitHubUpdatePullRequestInputBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubUpdatePullRequestInputBuilder state(final GitHubPullRequestUpdateState state) {
        this.state = state;
        return this;
    }

    public GitHubUpdatePullRequestInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubUpdatePullRequestInput build() {
        return new GitHubUpdatePullRequestInput(assigneeIds, baseRefName, body, clientMutationId, labelIds, maintainerCanModify, milestoneId, projectIds, pullRequestId, state, title);
    }
}
