package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubMoveProjectColumnInputBuilder {

    private OptionalNull<String> afterColumnId;
    private String clientMutationId;
    private String columnId;

    private GitHubMoveProjectColumnInputBuilder() {}

    public static GitHubMoveProjectColumnInputBuilder builder() {
        return new GitHubMoveProjectColumnInputBuilder();
    }

    public static GitHubMoveProjectColumnInputBuilder builder(final GitHubMoveProjectColumnInput from) {
        return new GitHubMoveProjectColumnInputBuilder()
                .afterColumnId(from.afterColumnId())
                .clientMutationId(from.clientMutationId())
                .columnId(from.columnId());
    }

    public GitHubMoveProjectColumnInputBuilder afterColumnId(final OptionalNull<String> afterColumnId) {
        this.afterColumnId = afterColumnId;
        return this;
    }

    public GitHubMoveProjectColumnInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubMoveProjectColumnInputBuilder columnId(final String columnId) {
        this.columnId = columnId;
        return this;
    }

    public GitHubMoveProjectColumnInput build() {
        return new GitHubMoveProjectColumnInput(afterColumnId, clientMutationId, columnId);
    }
}
