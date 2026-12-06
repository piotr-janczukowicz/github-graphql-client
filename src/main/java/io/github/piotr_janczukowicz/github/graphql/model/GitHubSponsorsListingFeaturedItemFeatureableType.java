package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubSponsorsListingFeaturedItemFeatureableType {
    REPOSITORY("REPOSITORY"),
    USER("USER");

    private static final EnumUtils.ValueIndex<GitHubSponsorsListingFeaturedItemFeatureableType> VALUE_INDEX =
            EnumUtils.index(
                    GitHubSponsorsListingFeaturedItemFeatureableType.class,
                    GitHubSponsorsListingFeaturedItemFeatureableType::value);

    private final String value;

    GitHubSponsorsListingFeaturedItemFeatureableType(final String value) {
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
    public static GitHubSponsorsListingFeaturedItemFeatureableType of(final String value) {
        return VALUE_INDEX.require(value, "sponsors listing featured item featureable type");
    }
}
