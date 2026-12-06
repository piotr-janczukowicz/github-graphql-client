package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateProjectV2DraftIssueInputBuilder {

    private List<String> assigneeIds;
    private String body;
    private String clientMutationId;
    private String draftIssueId;
    private String title;

    private GitHubUpdateProjectV2DraftIssueInputBuilder() {}

    public static GitHubUpdateProjectV2DraftIssueInputBuilder builder() {
        return new GitHubUpdateProjectV2DraftIssueInputBuilder();
    }

    public static GitHubUpdateProjectV2DraftIssueInputBuilder builder(final GitHubUpdateProjectV2DraftIssueInput from) {
        return new GitHubUpdateProjectV2DraftIssueInputBuilder()
                .assigneeIds(from.assigneeIds())
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .draftIssueId(from.draftIssueId())
                .title(from.title());
    }

    public GitHubUpdateProjectV2DraftIssueInputBuilder assigneeIds(final List<String> assigneeIds) {
        this.assigneeIds = assigneeIds;
        return this;
    }

    public GitHubUpdateProjectV2DraftIssueInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubUpdateProjectV2DraftIssueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateProjectV2DraftIssueInputBuilder draftIssueId(final String draftIssueId) {
        this.draftIssueId = draftIssueId;
        return this;
    }

    public GitHubUpdateProjectV2DraftIssueInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubUpdateProjectV2DraftIssueInput build() {
        return new GitHubUpdateProjectV2DraftIssueInput(assigneeIds, body, clientMutationId, draftIssueId, title);
    }
}
