package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateIpAllowListEntryPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUpdateIpAllowListEntryPayloadSelectorImpl implements GitHubUpdateIpAllowListEntryPayloadSelector {

    private final Cursor cursor;

    GitHubUpdateIpAllowListEntryPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ipAllowListEntry(
            final Function<GitHubIpAllowListEntrySelector, R> selection) {
        return cursor.object(
                "ipAllowListEntry", child -> selection.apply(new GitHubIpAllowListEntrySelectorImpl(child)));
    }
}
