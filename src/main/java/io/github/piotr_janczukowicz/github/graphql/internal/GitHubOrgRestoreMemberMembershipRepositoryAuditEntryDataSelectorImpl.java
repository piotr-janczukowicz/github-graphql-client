package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgRestoreMemberMembershipRepositoryAuditEntryDataSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubOrgRestoreMemberMembershipRepositoryAuditEntryDataSelectorImpl
        implements GitHubOrgRestoreMemberMembershipRepositoryAuditEntryDataSelector {

    private final Cursor cursor;

    GitHubOrgRestoreMemberMembershipRepositoryAuditEntryDataSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.object("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }

    @Override
    public @Nullable String repositoryName() {
        return cursor.scalar("repositoryName", LeafType.STRING);
    }

    @Override
    public @Nullable String repositoryResourcePath() {
        return cursor.scalar("repositoryResourcePath", LeafType.STRING);
    }

    @Override
    public @Nullable String repositoryUrl() {
        return cursor.scalar("repositoryUrl", LeafType.STRING);
    }
}
