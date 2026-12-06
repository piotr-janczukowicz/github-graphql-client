package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRemoveEnterpriseMemberInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private String userId;

    private GitHubRemoveEnterpriseMemberInputBuilder() {}

    public static GitHubRemoveEnterpriseMemberInputBuilder builder() {
        return new GitHubRemoveEnterpriseMemberInputBuilder();
    }

    public static GitHubRemoveEnterpriseMemberInputBuilder builder(final GitHubRemoveEnterpriseMemberInput from) {
        return new GitHubRemoveEnterpriseMemberInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .userId(from.userId());
    }

    public GitHubRemoveEnterpriseMemberInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRemoveEnterpriseMemberInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubRemoveEnterpriseMemberInputBuilder userId(final String userId) {
        this.userId = userId;
        return this;
    }

    public GitHubRemoveEnterpriseMemberInput build() {
        return new GitHubRemoveEnterpriseMemberInput(clientMutationId, enterpriseId, userId);
    }
}
