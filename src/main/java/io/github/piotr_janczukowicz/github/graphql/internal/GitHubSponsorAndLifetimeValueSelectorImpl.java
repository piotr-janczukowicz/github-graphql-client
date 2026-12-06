package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorAndLifetimeValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubSponsorAndLifetimeValueSelectorImpl implements GitHubSponsorAndLifetimeValueSelector {

    private final Cursor cursor;

    GitHubSponsorAndLifetimeValueSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int amountInCents() {
        return cursor.requiredScalar("amountInCents", LeafType.INT);
    }

    @Override
    public String formattedAmount() {
        return cursor.requiredScalar("formattedAmount", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R sponsor(final Function<GitHubSponsorableSelector, R> selection) {
        return cursor.requiredObject("sponsor", child -> selection.apply(new GitHubSponsorableSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R sponsorable(final Function<GitHubSponsorableSelector, R> selection) {
        return cursor.requiredObject("sponsorable", child -> selection.apply(new GitHubSponsorableSelectorImpl(child)));
    }
}
