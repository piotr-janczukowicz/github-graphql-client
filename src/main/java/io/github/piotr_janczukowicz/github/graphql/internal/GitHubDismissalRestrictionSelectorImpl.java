package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDismissalRestrictionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitHubDismissalRestrictionSelectorImpl implements GitHubDismissalRestrictionSelector {

    private final Cursor cursor;

    GitHubDismissalRestrictionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> allowedActors() {
        return cursor.scalarList("allowedActors", LeafType.STRING);
    }

    @Override
    public boolean enabled() {
        return cursor.requiredScalar("enabled", LeafType.BOOLEAN);
    }
}
