package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListOwnerSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubIpAllowListEntrySelectorImpl implements GitHubIpAllowListEntrySelector {

    private final Cursor cursor;

    GitHubIpAllowListEntrySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String allowListValue() {
        return cursor.requiredScalar("allowListValue", LeafType.STRING);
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
    public boolean isActive() {
        return cursor.requiredScalar("isActive", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R owner(final Function<GitHubIpAllowListOwnerSelector, R> selection) {
        return cursor.requiredObject("owner", child -> selection.apply(new GitHubIpAllowListOwnerSelectorImpl(child)));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
