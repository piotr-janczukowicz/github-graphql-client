package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubGitSignatureSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGitSignatureState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubGitSignatureSelectorImpl implements GitHubGitSignatureSelector {

    private final Cursor cursor;

    GitHubGitSignatureSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String email() {
        return cursor.requiredScalar("email", LeafType.STRING);
    }

    @Override
    public boolean isValid() {
        return cursor.requiredScalar("isValid", LeafType.BOOLEAN);
    }

    @Override
    public String payload() {
        return cursor.requiredScalar("payload", LeafType.STRING);
    }

    @Override
    public String signature() {
        return cursor.requiredScalar("signature", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R signer(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("signer", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }

    @Override
    public GitHubGitSignatureState state() {
        return cursor.requiredScalar(
                "state", LeafType.ofEnum(GitHubGitSignatureState::of, GitHubGitSignatureState.BAD_CERT));
    }

    @Override
    public @Nullable Instant verifiedAt() {
        return cursor.scalar("verifiedAt", LeafType.INSTANT);
    }

    @Override
    public boolean wasSignedByGitHub() {
        return cursor.requiredScalar("wasSignedByGitHub", LeafType.BOOLEAN);
    }

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitHubGitSignatureSelector.class, type, selection);
    }
}
