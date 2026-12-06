package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseMemberInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubInviteEnterpriseMemberPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubInviteEnterpriseMemberPayloadSelectorImpl implements GitHubInviteEnterpriseMemberPayloadSelector {

    private final Cursor cursor;

    GitHubInviteEnterpriseMemberPayloadSelectorImpl(final Cursor cursor) {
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
}
