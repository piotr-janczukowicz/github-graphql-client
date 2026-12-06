package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateEnvironmentInputBuilder {

    private String clientMutationId;
    private String environmentId;
    private Boolean preventSelfReview;
    private List<String> reviewers;
    private Integer waitTimer;

    private GitHubUpdateEnvironmentInputBuilder() {}

    public static GitHubUpdateEnvironmentInputBuilder builder() {
        return new GitHubUpdateEnvironmentInputBuilder();
    }

    public static GitHubUpdateEnvironmentInputBuilder builder(final GitHubUpdateEnvironmentInput from) {
        return new GitHubUpdateEnvironmentInputBuilder()
                .clientMutationId(from.clientMutationId())
                .environmentId(from.environmentId())
                .preventSelfReview(from.preventSelfReview())
                .reviewers(from.reviewers())
                .waitTimer(from.waitTimer());
    }

    public GitHubUpdateEnvironmentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateEnvironmentInputBuilder environmentId(final String environmentId) {
        this.environmentId = environmentId;
        return this;
    }

    public GitHubUpdateEnvironmentInputBuilder preventSelfReview(final Boolean preventSelfReview) {
        this.preventSelfReview = preventSelfReview;
        return this;
    }

    public GitHubUpdateEnvironmentInputBuilder reviewers(final List<String> reviewers) {
        this.reviewers = reviewers;
        return this;
    }

    public GitHubUpdateEnvironmentInputBuilder waitTimer(final Integer waitTimer) {
        this.waitTimer = waitTimer;
        return this;
    }

    public GitHubUpdateEnvironmentInput build() {
        return new GitHubUpdateEnvironmentInput(clientMutationId, environmentId, preventSelfReview, reviewers, waitTimer);
    }
}
