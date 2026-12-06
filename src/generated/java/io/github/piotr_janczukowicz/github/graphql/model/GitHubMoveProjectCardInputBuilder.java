package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubMoveProjectCardInputBuilder {

    private OptionalNull<String> afterCardId;
    private String cardId;
    private String clientMutationId;
    private String columnId;

    private GitHubMoveProjectCardInputBuilder() {}

    public static GitHubMoveProjectCardInputBuilder builder() {
        return new GitHubMoveProjectCardInputBuilder();
    }

    public static GitHubMoveProjectCardInputBuilder builder(final GitHubMoveProjectCardInput from) {
        return new GitHubMoveProjectCardInputBuilder()
                .afterCardId(from.afterCardId())
                .cardId(from.cardId())
                .clientMutationId(from.clientMutationId())
                .columnId(from.columnId());
    }

    public GitHubMoveProjectCardInputBuilder afterCardId(final OptionalNull<String> afterCardId) {
        this.afterCardId = afterCardId;
        return this;
    }

    public GitHubMoveProjectCardInputBuilder cardId(final String cardId) {
        this.cardId = cardId;
        return this;
    }

    public GitHubMoveProjectCardInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubMoveProjectCardInputBuilder columnId(final String columnId) {
        this.columnId = columnId;
        return this;
    }

    public GitHubMoveProjectCardInput build() {
        return new GitHubMoveProjectCardInput(afterCardId, cardId, clientMutationId, columnId);
    }
}
