package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubLinkProjectV2ToTeamPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubLinkProjectV2ToTeamPayloadSelectorImpl implements GitHubLinkProjectV2ToTeamPayloadSelector {

    private final Cursor cursor;

    GitHubLinkProjectV2ToTeamPayloadSelectorImpl(final Cursor cursor) {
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
