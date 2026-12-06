package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRegenerateVerifiableDomainTokenPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubRegenerateVerifiableDomainTokenPayloadSelectorImpl
        implements GitHubRegenerateVerifiableDomainTokenPayloadSelector {

    private final Cursor cursor;

    GitHubRegenerateVerifiableDomainTokenPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public @Nullable String verificationToken() {
        return cursor.scalar("verificationToken", LeafType.STRING);
    }
}
