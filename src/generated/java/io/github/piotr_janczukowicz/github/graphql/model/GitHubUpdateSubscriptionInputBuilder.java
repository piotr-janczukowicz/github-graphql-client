package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateSubscriptionInputBuilder {

    private String clientMutationId;
    private GitHubSubscriptionState state;
    private String subscribableId;

    private GitHubUpdateSubscriptionInputBuilder() {}

    public static GitHubUpdateSubscriptionInputBuilder builder() {
        return new GitHubUpdateSubscriptionInputBuilder();
    }

    public static GitHubUpdateSubscriptionInputBuilder builder(final GitHubUpdateSubscriptionInput from) {
        return new GitHubUpdateSubscriptionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .state(from.state())
                .subscribableId(from.subscribableId());
    }

    public GitHubUpdateSubscriptionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateSubscriptionInputBuilder state(final GitHubSubscriptionState state) {
        this.state = state;
        return this;
    }

    public GitHubUpdateSubscriptionInputBuilder subscribableId(final String subscribableId) {
        this.subscribableId = subscribableId;
        return this;
    }

    public GitHubUpdateSubscriptionInput build() {
        return new GitHubUpdateSubscriptionInput(clientMutationId, state, subscribableId);
    }
}
