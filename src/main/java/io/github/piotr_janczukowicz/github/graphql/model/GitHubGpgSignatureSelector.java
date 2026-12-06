package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubGpgSignatureSelector {

    String email();

    boolean isValid();

    @Nullable String keyId();

    String payload();

    String signature();

    <R extends @Nullable Object> @Nullable R signer(Function<GitHubUserSelector, R> selection);

    GitHubGitSignatureState state();

    @Nullable Instant verifiedAt();

    boolean wasSignedByGitHub();
}
