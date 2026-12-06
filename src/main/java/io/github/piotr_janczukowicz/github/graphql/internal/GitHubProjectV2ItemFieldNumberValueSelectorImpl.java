package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldConfigurationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldNumberValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubProjectV2ItemFieldNumberValueSelectorImpl implements GitHubProjectV2ItemFieldNumberValueSelector {

    private final Cursor cursor;

    GitHubProjectV2ItemFieldNumberValueSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R creator(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("creator", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> R field(
            final Function<GitHubProjectV2FieldConfigurationSelector, R> selection) {
        return cursor.requiredObject(
                "field", child -> selection.apply(new GitHubProjectV2FieldConfigurationSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R item(final Function<GitHubProjectV2ItemSelector, R> selection) {
        return cursor.requiredObject("item", child -> selection.apply(new GitHubProjectV2ItemSelectorImpl(child)));
    }

    @Override
    public @Nullable Double number() {
        return cursor.scalar("number", LeafType.FLOAT);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
