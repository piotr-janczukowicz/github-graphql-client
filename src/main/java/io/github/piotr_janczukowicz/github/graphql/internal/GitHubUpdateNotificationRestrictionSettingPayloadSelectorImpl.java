package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateNotificationRestrictionSettingPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubVerifiableDomainOwnerSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUpdateNotificationRestrictionSettingPayloadSelectorImpl
        implements GitHubUpdateNotificationRestrictionSettingPayloadSelector {

    private final Cursor cursor;

    GitHubUpdateNotificationRestrictionSettingPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R owner(
            final Function<GitHubVerifiableDomainOwnerSelector, R> selection) {
        return cursor.object("owner", child -> selection.apply(new GitHubVerifiableDomainOwnerSelectorImpl(child)));
    }
}
