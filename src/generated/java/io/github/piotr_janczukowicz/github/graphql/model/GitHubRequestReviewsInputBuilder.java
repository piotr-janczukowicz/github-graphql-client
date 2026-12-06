package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRequestReviewsInputBuilder {

    private List<String> botIds;
    private String clientMutationId;
    private String pullRequestId;
    private List<String> teamIds;
    private Boolean union;
    private List<String> userIds;

    private GitHubRequestReviewsInputBuilder() {}

    public static GitHubRequestReviewsInputBuilder builder() {
        return new GitHubRequestReviewsInputBuilder();
    }

    public static GitHubRequestReviewsInputBuilder builder(final GitHubRequestReviewsInput from) {
        return new GitHubRequestReviewsInputBuilder()
                .botIds(from.botIds())
                .clientMutationId(from.clientMutationId())
                .pullRequestId(from.pullRequestId())
                .teamIds(from.teamIds())
                .union(from.union())
                .userIds(from.userIds());
    }

    public GitHubRequestReviewsInputBuilder botIds(final List<String> botIds) {
        this.botIds = botIds;
        return this;
    }

    public GitHubRequestReviewsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRequestReviewsInputBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubRequestReviewsInputBuilder teamIds(final List<String> teamIds) {
        this.teamIds = teamIds;
        return this;
    }

    public GitHubRequestReviewsInputBuilder union(final Boolean union) {
        this.union = union;
        return this;
    }

    public GitHubRequestReviewsInputBuilder userIds(final List<String> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitHubRequestReviewsInput build() {
        return new GitHubRequestReviewsInput(botIds, clientMutationId, pullRequestId, teamIds, union, userIds);
    }
}
