package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAddProjectV2DraftIssueInputBuilder {

    private List<String> assigneeIds;
    private String body;
    private String clientMutationId;
    private String projectId;
    private String title;

    private GitHubAddProjectV2DraftIssueInputBuilder() {}

    public static GitHubAddProjectV2DraftIssueInputBuilder builder() {
        return new GitHubAddProjectV2DraftIssueInputBuilder();
    }

    public static GitHubAddProjectV2DraftIssueInputBuilder builder(final GitHubAddProjectV2DraftIssueInput from) {
        return new GitHubAddProjectV2DraftIssueInputBuilder()
                .assigneeIds(from.assigneeIds())
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .projectId(from.projectId())
                .title(from.title());
    }

    public GitHubAddProjectV2DraftIssueInputBuilder assigneeIds(final List<String> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitHubAddProjectV2DraftIssueInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubAddProjectV2DraftIssueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAddProjectV2DraftIssueInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubAddProjectV2DraftIssueInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubAddProjectV2DraftIssueInput build() {
        return new GitHubAddProjectV2DraftIssueInput(assigneeIds, body, clientMutationId, projectId, title);
    }
}
