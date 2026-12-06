package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubSocialAccountProvider {
    BLUESKY("BLUESKY"),
    FACEBOOK("FACEBOOK"),
    GENERIC("GENERIC"),
    HOMETOWN("HOMETOWN"),
    INSTAGRAM("INSTAGRAM"),
    LINKEDIN("LINKEDIN"),
    MASTODON("MASTODON"),
    NPM("NPM"),
    REDDIT("REDDIT"),
    THREADS("THREADS"),
    TWITCH("TWITCH"),
    TWITTER("TWITTER"),
    YOUTUBE("YOUTUBE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubSocialAccountProvider> VALUE_INDEX =
            EnumUtils.index(GitHubSocialAccountProvider.class, GitHubSocialAccountProvider::value);

    private final String value;

    GitHubSocialAccountProvider(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitHubSocialAccountProvider of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
