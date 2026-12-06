package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseIdentityProviderSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSetEnterpriseIdentityProviderPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubSetEnterpriseIdentityProviderPayloadSelectorImpl
        implements GitHubSetEnterpriseIdentityProviderPayloadSelector {

    private final Cursor cursor;

    GitHubSetEnterpriseIdentityProviderPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R identityProvider(
            final Function<GitHubEnterpriseIdentityProviderSelector, R> selection) {
        return cursor.object(
                "identityProvider", child -> selection.apply(new GitHubEnterpriseIdentityProviderSelectorImpl(child)));
    }
}
