package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubActorSelector {

    String avatarUrl(GitHubActorAvatarUrlFilter filter);

    String avatarUrl();

    String login();

    String resourcePath();

    String url();

    <S, R extends @Nullable Object> @Nullable R on(Class<S> type, Function<S, R> selection);
}
