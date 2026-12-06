package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubExternalIdentityAttributeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubExternalIdentitySamlAttributesSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserEmailMetadataSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubExternalIdentitySamlAttributesSelectorImpl implements GitHubExternalIdentitySamlAttributesSelector {

    private final Cursor cursor;

    GitHubExternalIdentitySamlAttributesSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> attributes(
            final Function<GitHubExternalIdentityAttributeSelector, R> selection) {
        return cursor.requiredList(
                "attributes", child -> selection.apply(new GitHubExternalIdentityAttributeSelectorImpl(child)));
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
    public @Nullable String nameId() {
        return cursor.scalar("nameId", LeafType.STRING);
    }

    @Override
    public @Nullable String username() {
        return cursor.scalar("username", LeafType.STRING);
    }
}
