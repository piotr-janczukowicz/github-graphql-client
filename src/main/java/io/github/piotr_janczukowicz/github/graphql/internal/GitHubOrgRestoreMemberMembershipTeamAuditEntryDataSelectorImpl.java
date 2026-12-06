package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgRestoreMemberMembershipTeamAuditEntryDataSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubOrgRestoreMemberMembershipTeamAuditEntryDataSelectorImpl
        implements GitHubOrgRestoreMemberMembershipTeamAuditEntryDataSelector {

    private final Cursor cursor;

    GitHubOrgRestoreMemberMembershipTeamAuditEntryDataSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R team(final Function<GitHubTeamSelector, R> selection) {
        return cursor.object("team", child -> selection.apply(new GitHubTeamSelectorImpl(child)));
    }

    @Override
    public @Nullable String teamName() {
        return cursor.scalar("teamName", LeafType.STRING);
    }

    @Override
    public @Nullable String teamResourcePath() {
        return cursor.scalar("teamResourcePath", LeafType.STRING);
    }

    @Override
    public @Nullable String teamUrl() {
        return cursor.scalar("teamUrl", LeafType.STRING);
    }
}
