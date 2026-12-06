package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseAdministratorInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubInviteEnterpriseAdminPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubInviteEnterpriseAdminPayloadSelectorImpl implements GitHubInviteEnterpriseAdminPayloadSelector {

    private final Cursor cursor;

    GitHubInviteEnterpriseAdminPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R invitation(
            final Function<GitHubEnterpriseAdministratorInvitationSelector, R> selection) {
        return cursor.object(
                "invitation", child -> selection.apply(new GitHubEnterpriseAdministratorInvitationSelectorImpl(child)));
    }
}
