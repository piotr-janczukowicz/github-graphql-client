package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUnlinkProjectV2FromTeamPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUnlinkProjectV2FromTeamPayloadSelectorImpl implements GitHubUnlinkProjectV2FromTeamPayloadSelector {

    private final Cursor cursor;

    GitHubUnlinkProjectV2FromTeamPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R team(final Function<GitHubTeamSelector, R> selection) {
        return cursor.object("team", child -> selection.apply(new GitHubTeamSelectorImpl(child)));
    }
}
