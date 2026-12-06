package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInvitationRole;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInvitationSource;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationInvitationType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubOrganizationInvitationSelectorImpl implements GitHubOrganizationInvitationSelector {

    private final Cursor cursor;

    GitHubOrganizationInvitationSelectorImpl(final Cursor cursor) {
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
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public GitHubOrganizationInvitationSource invitationSource() {
        return cursor.requiredScalar(
                "invitationSource",
                LeafType.ofEnum(
                        GitHubOrganizationInvitationSource::of,
                        GitHubOrganizationInvitationSource.ENTERPRISE_ORGANIZATION_CREATION));
    }

    @Override
    public GitHubOrganizationInvitationType invitationType() {
        return cursor.requiredScalar(
                "invitationType",
                LeafType.ofEnum(GitHubOrganizationInvitationType::of, GitHubOrganizationInvitationType.EMAIL));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R invitee(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("invitee", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> R inviter(final Function<GitHubUserSelector, R> selection) {
        return cursor.requiredObject("inviter", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R inviterActor(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("inviterActor", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R organization(final Function<GitHubOrganizationSelector, R> selection) {
        return cursor.requiredObject(
                "organization", child -> selection.apply(new GitHubOrganizationSelectorImpl(child)));
    }

    @Override
    public GitHubOrganizationInvitationRole role() {
        return cursor.requiredScalar(
                "role", LeafType.ofEnum(GitHubOrganizationInvitationRole::of, GitHubOrganizationInvitationRole.ADMIN));
    }
}
