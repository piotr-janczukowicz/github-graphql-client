package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCancelEnterpriseMemberInvitationPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMemberInvitationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCancelEnterpriseMemberInvitationPayloadSelectorImpl
        implements GitHubCancelEnterpriseMemberInvitationPayloadSelector {

    private final Cursor cursor;

    GitHubCancelEnterpriseMemberInvitationPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R invitation(
            final Function<GitHubEnterpriseMemberInvitationSelector, R> selection) {
        return cursor.object(
                "invitation", child -> selection.apply(new GitHubEnterpriseMemberInvitationSelectorImpl(child)));
    }

    @Override
    public @Nullable String message() {
        return cursor.scalar("message", LeafType.STRING);
    }
}
