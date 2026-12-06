package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubUpdateProjectV2ItemPositionInputBuilder {

    private OptionalNull<String> afterId;
    private String clientMutationId;
    private String itemId;
    private String projectId;

    private GitHubUpdateProjectV2ItemPositionInputBuilder() {}

    public static GitHubUpdateProjectV2ItemPositionInputBuilder builder() {
        return new GitHubUpdateProjectV2ItemPositionInputBuilder();
    }

    public static GitHubUpdateProjectV2ItemPositionInputBuilder builder(final GitHubUpdateProjectV2ItemPositionInput from) {
        return new GitHubUpdateProjectV2ItemPositionInputBuilder()
                .afterId(from.afterId())
                .clientMutationId(from.clientMutationId())
                .itemId(from.itemId())
                .projectId(from.projectId());
    }

    public GitHubUpdateProjectV2ItemPositionInputBuilder afterId(final OptionalNull<String> afterId) {
        this.afterId = afterId;
        return this;
    }

    public GitHubUpdateProjectV2ItemPositionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateProjectV2ItemPositionInputBuilder itemId(final String itemId) {
        this.itemId = itemId;
        return this;
    }

    public GitHubUpdateProjectV2ItemPositionInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubUpdateProjectV2ItemPositionInput build() {
        return new GitHubUpdateProjectV2ItemPositionInput(afterId, clientMutationId, itemId, projectId);
    }
}
