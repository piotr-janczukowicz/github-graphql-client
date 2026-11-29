package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.TeamSelector;
import io.github.piotr_janczukowicz.github.graphql.model.UnlinkProjectV2FromTeamPayloadSelector;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class UnlinkProjectV2FromTeamPayloadSelectorImpl implements UnlinkProjectV2FromTeamPayloadSelector {

    private final Cursor cursor;

    UnlinkProjectV2FromTeamPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.get("clientMutationId", ScalarType.STRING);
    }

    @Override
    public <R> @Nullable R team(final Function<TeamSelector, R> selection) {
        return cursor.object("team", child -> selection.apply(new TeamSelectorImpl(child)));
    }
}
