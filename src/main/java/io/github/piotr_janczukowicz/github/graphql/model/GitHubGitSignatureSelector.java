package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubGitSignatureSelector {

    String email();

    boolean isValid();

    String payload();

    String signature();

    <R extends @Nullable Object> @Nullable R signer(Function<GitHubUserSelector, R> selection);

    GitHubGitSignatureState state();

    @Nullable Instant verifiedAt();

    boolean wasSignedByGitHub();

    <S, R extends @Nullable Object> @Nullable R on(Class<S> type, Function<S, R> selection);
}
