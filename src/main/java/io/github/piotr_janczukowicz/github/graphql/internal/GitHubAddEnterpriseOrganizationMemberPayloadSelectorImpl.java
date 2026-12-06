package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAddEnterpriseOrganizationMemberPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubAddEnterpriseOrganizationMemberPayloadSelectorImpl
        implements GitHubAddEnterpriseOrganizationMemberPayloadSelector {

    private final Cursor cursor;

    GitHubAddEnterpriseOrganizationMemberPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> users(final Function<GitHubUserSelector, R> selection) {
        return cursor.list("users", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }
}
