package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddDiscussionPollVoteInputBuilder {

    private String clientMutationId;
    private String pollOptionId;

    private GitHubAddDiscussionPollVoteInputBuilder() {}

    public static GitHubAddDiscussionPollVoteInputBuilder builder() {
        return new GitHubAddDiscussionPollVoteInputBuilder();
    }

    public static GitHubAddDiscussionPollVoteInputBuilder builder(final GitHubAddDiscussionPollVoteInput from) {
        return new GitHubAddDiscussionPollVoteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .pollOptionId(from.pollOptionId());
    }

    public GitHubAddDiscussionPollVoteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAddDiscussionPollVoteInputBuilder pollOptionId(final String pollOptionId) {
        this.pollOptionId = pollOptionId;
        return this;
    }

    public GitHubAddDiscussionPollVoteInput build() {
        return new GitHubAddDiscussionPollVoteInput(clientMutationId, pollOptionId);
    }
}
