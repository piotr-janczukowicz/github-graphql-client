package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipNewsletterSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubSponsorshipNewsletterSelectorImpl implements GitHubSponsorshipNewsletterSelector {

    private final Cursor cursor;

    GitHubSponsorshipNewsletterSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R author(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("author", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }

    @Override
    public String body() {
        return cursor.requiredScalar("body", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isPublished() {
        return cursor.requiredScalar("isPublished", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R sponsorable(final Function<GitHubSponsorableSelector, R> selection) {
        return cursor.requiredObject("sponsorable", child -> selection.apply(new GitHubSponsorableSelectorImpl(child)));
    }

    @Override
    public String subject() {
        return cursor.requiredScalar("subject", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
