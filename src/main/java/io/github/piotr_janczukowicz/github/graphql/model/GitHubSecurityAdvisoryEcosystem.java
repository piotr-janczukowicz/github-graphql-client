package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubSecurityAdvisoryEcosystem {
    ACTIONS("ACTIONS"),
    COMPOSER("COMPOSER"),
    ERLANG("ERLANG"),
    GO("GO"),
    MAVEN("MAVEN"),
    NPM("NPM"),
    NUGET("NUGET"),
    PIP("PIP"),
    PUB("PUB"),
    RUBYGEMS("RUBYGEMS"),
    RUST("RUST"),
    SWIFT("SWIFT"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubSecurityAdvisoryEcosystem> VALUE_INDEX =
            EnumUtils.index(GitHubSecurityAdvisoryEcosystem.class, constant -> constant.value);

    private final String value;

    GitHubSecurityAdvisoryEcosystem(final String value) {
        this.value = value;
    }

    /**
     * Returns the value sent and expected in JSON.
     *
     * @return the value
     * @throws IllegalArgumentException if this is {@link #UNRECOGNIZED}
     */
    public String value() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("UNRECOGNIZED cannot be sent");
        }
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitHubSecurityAdvisoryEcosystem of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
