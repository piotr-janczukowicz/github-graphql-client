package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubCustomPropertyValueInputBuilder {

    private String propertyName;
    private OptionalNull<GitHubCustomPropertyValue> value;

    private GitHubCustomPropertyValueInputBuilder() {}

    public static GitHubCustomPropertyValueInputBuilder builder() {
        return new GitHubCustomPropertyValueInputBuilder();
    }

    public static GitHubCustomPropertyValueInputBuilder builder(final GitHubCustomPropertyValueInput from) {
        return new GitHubCustomPropertyValueInputBuilder()
                .propertyName(from.propertyName())
                .value(from.value());
    }

    public GitHubCustomPropertyValueInputBuilder propertyName(final String propertyName) {
        this.propertyName = propertyName;
        return this;
    }

    public GitHubCustomPropertyValueInputBuilder value(final OptionalNull<GitHubCustomPropertyValue> value) {
        this.value = value;
        return this;
    }

    public GitHubCustomPropertyValueInput build() {
        return new GitHubCustomPropertyValueInput(propertyName, value);
    }
}
