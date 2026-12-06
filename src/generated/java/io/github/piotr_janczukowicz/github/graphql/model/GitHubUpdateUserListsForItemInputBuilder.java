package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateUserListsForItemInputBuilder {

    private String clientMutationId;
    private String itemId;
    private List<String> listIds;
    private List<String> suggestedListIds;

    private GitHubUpdateUserListsForItemInputBuilder() {}

    public static GitHubUpdateUserListsForItemInputBuilder builder() {
        return new GitHubUpdateUserListsForItemInputBuilder();
    }

    public static GitHubUpdateUserListsForItemInputBuilder builder(final GitHubUpdateUserListsForItemInput from) {
        return new GitHubUpdateUserListsForItemInputBuilder()
                .clientMutationId(from.clientMutationId())
                .itemId(from.itemId())
                .listIds(from.listIds())
                .suggestedListIds(from.suggestedListIds());
    }

    public GitHubUpdateUserListsForItemInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateUserListsForItemInputBuilder itemId(final String itemId) {
        this.itemId = itemId;
        return this;
    }

    public GitHubUpdateUserListsForItemInputBuilder listIds(final List<String> listIds) {
        this.listIds = listIds;
        return this;
    }

    public GitHubUpdateUserListsForItemInputBuilder suggestedListIds(final List<String> suggestedListIds) {
        this.suggestedListIds = suggestedListIds;
        return this;
    }

    public GitHubUpdateUserListsForItemInput build() {
        return new GitHubUpdateUserListsForItemInput(clientMutationId, itemId, listIds, suggestedListIds);
    }
}
