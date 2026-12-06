package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRequestReviewsByLoginInputBuilder {

    private List<String> botLogins;
    private String clientMutationId;
    private String pullRequestId;
    private List<String> teamSlugs;
    private Boolean union;
    private List<String> userLogins;

    private GitHubRequestReviewsByLoginInputBuilder() {}

    public static GitHubRequestReviewsByLoginInputBuilder builder() {
        return new GitHubRequestReviewsByLoginInputBuilder();
    }

    public static GitHubRequestReviewsByLoginInputBuilder builder(final GitHubRequestReviewsByLoginInput from) {
        return new GitHubRequestReviewsByLoginInputBuilder()
                .botLogins(from.botLogins())
                .clientMutationId(from.clientMutationId())
                .pullRequestId(from.pullRequestId())
                .teamSlugs(from.teamSlugs())
                .union(from.union())
                .userLogins(from.userLogins());
    }

    public GitHubRequestReviewsByLoginInputBuilder botLogins(final List<String> botLogins) {
        this.botLogins = botLogins;
        return this;
    }

    public GitHubRequestReviewsByLoginInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRequestReviewsByLoginInputBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubRequestReviewsByLoginInputBuilder teamSlugs(final List<String> teamSlugs) {
        this.teamSlugs = teamSlugs;
        return this;
    }

    public GitHubRequestReviewsByLoginInputBuilder union(final Boolean union) {
        this.union = union;
        return this;
    }

    public GitHubRequestReviewsByLoginInputBuilder userLogins(final List<String> userLogins) {
        this.userLogins = userLogins;
        return this;
    }

    public GitHubRequestReviewsByLoginInput build() {
        return new GitHubRequestReviewsByLoginInput(botLogins, clientMutationId, pullRequestId, teamSlugs, union, userLogins);
    }
}
