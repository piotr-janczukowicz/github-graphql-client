package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseAdministratorInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseAdministratorRole;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubEnterpriseAdministratorInvitationSelectorImpl
        implements GitHubEnterpriseAdministratorInvitationSelector {

    private final Cursor cursor;

    GitHubEnterpriseAdministratorInvitationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String email() {
        return cursor.scalar("email", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R enterprise(final Function<GitHubEnterpriseSelector, R> selection) {
        return cursor.requiredObject("enterprise", child -> selection.apply(new GitHubEnterpriseSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R invitee(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("invitee", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R inviter(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("inviter", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }

    @Override
    public GitHubEnterpriseAdministratorRole role() {
        return cursor.requiredScalar(
                "role",
                LeafType.ofEnum(
                        GitHubEnterpriseAdministratorRole::of, GitHubEnterpriseAdministratorRole.BILLING_MANAGER));
    }
}
