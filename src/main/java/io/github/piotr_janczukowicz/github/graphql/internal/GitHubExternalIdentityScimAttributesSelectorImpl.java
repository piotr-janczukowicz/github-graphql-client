package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubExternalIdentityScimAttributesSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserEmailMetadataSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubExternalIdentityScimAttributesSelectorImpl implements GitHubExternalIdentityScimAttributesSelector {

    private final Cursor cursor;

    GitHubExternalIdentityScimAttributesSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> emails(final Function<GitHubUserEmailMetadataSelector, R> selection) {
        return cursor.list("emails", child -> selection.apply(new GitHubUserEmailMetadataSelectorImpl(child)));
    }

    @Override
    public @Nullable String familyName() {
        return cursor.scalar("familyName", LeafType.STRING);
    }

    @Override
    public @Nullable String givenName() {
        return cursor.scalar("givenName", LeafType.STRING);
    }

    @Override
    public List<String> groups() {
        return cursor.scalarList("groups", LeafType.STRING);
    }

    @Override
    public @Nullable String username() {
        return cursor.scalar("username", LeafType.STRING);
    }
}
