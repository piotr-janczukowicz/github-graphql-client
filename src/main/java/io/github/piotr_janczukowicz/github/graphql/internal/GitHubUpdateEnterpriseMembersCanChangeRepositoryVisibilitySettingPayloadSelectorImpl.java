package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingPayloadSelectorImpl
        implements GitHubUpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingPayloadSelector {

    private final Cursor cursor;

    GitHubUpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingPayloadSelectorImpl(final Cursor cursor) {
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
    public @Nullable String message() {
        return cursor.scalar("message", LeafType.STRING);
    }
}
