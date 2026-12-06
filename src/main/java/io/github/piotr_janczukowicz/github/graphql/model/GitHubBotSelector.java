package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitHubBotSelector {

    String avatarUrl(GitHubBotAvatarUrlFilter filter);

    String avatarUrl();

    Instant createdAt();

    @Nullable Integer databaseId();

    String id();

    String login();

    String resourcePath();

    Instant updatedAt();

    String url();
}
