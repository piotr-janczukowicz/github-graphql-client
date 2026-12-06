package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubDependencyGraphEcosystem {
    ACTIONS("ACTIONS"),
    COMPOSER("COMPOSER"),
    GO("GO"),
    MAVEN("MAVEN"),
    NPM("NPM"),
    NUGET("NUGET"),
    PIP("PIP"),
    PUB("PUB"),
    RUBYGEMS("RUBYGEMS"),
    RUST("RUST"),
    SWIFT("SWIFT");

    private static final EnumUtils.ValueIndex<GitHubDependencyGraphEcosystem> VALUE_INDEX =
            EnumUtils.index(GitHubDependencyGraphEcosystem.class, GitHubDependencyGraphEcosystem::value);

    private final String value;

    GitHubDependencyGraphEcosystem(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    public static GitHubDependencyGraphEcosystem of(final String value) {
        return VALUE_INDEX.require(value, "dependency graph ecosystem");
    }
}
