package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInfoSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryInvitationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPermission;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRepositoryInvitationSelectorImpl implements GitHubRepositoryInvitationSelector {

    private final Cursor cursor;

    GitHubRepositoryInvitationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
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
    public <R extends @Nullable Object> @Nullable R invitee(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("invitee", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R inviter(final Function<GitHubUserSelector, R> selection) {
        return cursor.requiredObject("inviter", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }

    @Override
    public String permalink() {
        return cursor.requiredScalar("permalink", LeafType.STRING);
    }

    @Override
    public GitHubRepositoryPermission permission() {
        return cursor.requiredScalar(
                "permission", LeafType.ofEnum(GitHubRepositoryPermission::of, GitHubRepositoryPermission.ADMIN));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repository(
            final Function<GitHubRepositoryInfoSelector, R> selection) {
        return cursor.object("repository", child -> selection.apply(new GitHubRepositoryInfoSelectorImpl(child)));
    }
}
