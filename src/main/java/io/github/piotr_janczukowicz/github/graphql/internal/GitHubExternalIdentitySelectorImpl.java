package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubExternalIdentitySamlAttributesSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubExternalIdentityScimAttributesSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubExternalIdentitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubExternalIdentitySelectorImpl implements GitHubExternalIdentitySelector {

    private final Cursor cursor;

    GitHubExternalIdentitySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String guid() {
        return cursor.requiredScalar("guid", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R organizationInvitation(
            final Function<GitHubOrganizationInvitationSelector, R> selection) {
        return cursor.object(
                "organizationInvitation",
                child -> selection.apply(new GitHubOrganizationInvitationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R samlIdentity(
            final Function<GitHubExternalIdentitySamlAttributesSelector, R> selection) {
        return cursor.object(
                "samlIdentity", child -> selection.apply(new GitHubExternalIdentitySamlAttributesSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R scimIdentity(
            final Function<GitHubExternalIdentityScimAttributesSelector, R> selection) {
        return cursor.object(
                "scimIdentity", child -> selection.apply(new GitHubExternalIdentityScimAttributesSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }
}
