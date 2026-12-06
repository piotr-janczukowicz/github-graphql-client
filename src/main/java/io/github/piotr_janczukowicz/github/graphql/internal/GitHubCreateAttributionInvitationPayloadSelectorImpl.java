package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubClaimableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreateAttributionInvitationPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCreateAttributionInvitationPayloadSelectorImpl
        implements GitHubCreateAttributionInvitationPayloadSelector {

    private final Cursor cursor;

    GitHubCreateAttributionInvitationPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R owner(final Function<GitHubOrganizationSelector, R> selection) {
        return cursor.object("owner", child -> selection.apply(new GitHubOrganizationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R source(final Function<GitHubClaimableSelector, R> selection) {
        return cursor.object("source", child -> selection.apply(new GitHubClaimableSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R target(final Function<GitHubClaimableSelector, R> selection) {
        return cursor.object("target", child -> selection.apply(new GitHubClaimableSelectorImpl(child)));
    }
}
