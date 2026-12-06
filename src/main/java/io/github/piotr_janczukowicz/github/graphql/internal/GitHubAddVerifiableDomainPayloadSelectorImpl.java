package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAddVerifiableDomainPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubVerifiableDomainSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubAddVerifiableDomainPayloadSelectorImpl implements GitHubAddVerifiableDomainPayloadSelector {

    private final Cursor cursor;

    GitHubAddVerifiableDomainPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R domain(
            final Function<GitHubVerifiableDomainSelector, R> selection) {
        return cursor.object("domain", child -> selection.apply(new GitHubVerifiableDomainSelectorImpl(child)));
    }
}
