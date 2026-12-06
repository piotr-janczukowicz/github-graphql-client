package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRemoveEnterpriseMemberPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRemoveEnterpriseMemberPayloadSelectorImpl implements GitHubRemoveEnterpriseMemberPayloadSelector {

    private final Cursor cursor;

    GitHubRemoveEnterpriseMemberPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R enterprise(final Function<GitHubEnterpriseSelector, R> selection) {
        return cursor.object("enterprise", child -> selection.apply(new GitHubEnterpriseSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R viewer(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("viewer", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }
}
