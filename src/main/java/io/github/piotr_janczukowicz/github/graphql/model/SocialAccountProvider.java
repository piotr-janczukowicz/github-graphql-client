package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum SocialAccountProvider {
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

    private static final EnumUtils.ValueIndex<SocialAccountProvider> VALUE_INDEX =
            EnumUtils.index(SocialAccountProvider.class, SocialAccountProvider::value);

    private final String value;

    SocialAccountProvider(final String value) {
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
    public static SocialAccountProvider of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
