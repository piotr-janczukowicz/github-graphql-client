package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.OffsetDateTime;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubGitActorSelector {

    String avatarUrl(GitHubGitActorAvatarUrlFilter filter);

    String avatarUrl();

    @Nullable OffsetDateTime date();

    @Nullable String email();

    @Nullable String name();

    <R extends @Nullable Object> @Nullable R user(Function<GitHubUserSelector, R> selection);
}
