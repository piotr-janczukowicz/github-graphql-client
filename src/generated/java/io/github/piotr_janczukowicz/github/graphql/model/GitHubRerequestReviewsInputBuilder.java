package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRerequestReviewsInputBuilder {

    private List<String> botIds;
    private String clientMutationId;
    private String pullRequestId;
    private List<String> teamIds;
    private List<String> userIds;

    private GitHubRerequestReviewsInputBuilder() {}

    public static GitHubRerequestReviewsInputBuilder builder() {
        return new GitHubRerequestReviewsInputBuilder();
    }

    public static GitHubRerequestReviewsInputBuilder builder(final GitHubRerequestReviewsInput from) {
        return new GitHubRerequestReviewsInputBuilder()
                .botIds(from.botIds())
                .clientMutationId(from.clientMutationId())
                .pullRequestId(from.pullRequestId())
                .teamIds(from.teamIds())
                .userIds(from.userIds());
    }

    public GitHubRerequestReviewsInputBuilder botIds(final List<String> botIds) {
        this.botIds = botIds;
        return this;
    }

    public GitHubRerequestReviewsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRerequestReviewsInputBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubRerequestReviewsInputBuilder teamIds(final List<String> teamIds) {
        this.teamIds = teamIds;
        return this;
    }

    public GitHubRerequestReviewsInputBuilder userIds(final List<String> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitHubRerequestReviewsInput build() {
        return new GitHubRerequestReviewsInput(botIds, clientMutationId, pullRequestId, teamIds, userIds);
    }
}
