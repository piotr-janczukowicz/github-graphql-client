package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubFundingPlatform {
    BUY_ME_A_COFFEE("BUY_ME_A_COFFEE"),
    COMMUNITY_BRIDGE("COMMUNITY_BRIDGE"),
    CUSTOM("CUSTOM"),
    GITHUB("GITHUB"),
    ISSUEHUNT("ISSUEHUNT"),
    KO_FI("KO_FI"),
    LFX_CROWDFUNDING("LFX_CROWDFUNDING"),
    LIBERAPAY("LIBERAPAY"),
    OPEN_COLLECTIVE("OPEN_COLLECTIVE"),
    PATREON("PATREON"),
    POLAR("POLAR"),
    THANKS_DEV("THANKS_DEV"),
    TIDELIFT("TIDELIFT"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubFundingPlatform> VALUE_INDEX =
            EnumUtils.index(GitHubFundingPlatform.class, GitHubFundingPlatform::value);

    private final String value;

    GitHubFundingPlatform(final String value) {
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
    public static GitHubFundingPlatform of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
