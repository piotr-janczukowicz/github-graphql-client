package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubPropertyTargetDefinitionInputBuilder {

    private String name;
    private List<String> propertyValues;
    private String source;

    private GitHubPropertyTargetDefinitionInputBuilder() {}

    public static GitHubPropertyTargetDefinitionInputBuilder builder() {
        return new GitHubPropertyTargetDefinitionInputBuilder();
    }

    public static GitHubPropertyTargetDefinitionInputBuilder builder(final GitHubPropertyTargetDefinitionInput from) {
        return new GitHubPropertyTargetDefinitionInputBuilder()
                .name(from.name())
                .propertyValues(from.propertyValues())
                .source(from.source());
    }

    public GitHubPropertyTargetDefinitionInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubPropertyTargetDefinitionInputBuilder propertyValues(final List<String> propertyValues) {
        this.propertyValues = propertyValues;
        return this;
    }

    public GitHubPropertyTargetDefinitionInputBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public GitHubPropertyTargetDefinitionInput build() {
        return new GitHubPropertyTargetDefinitionInput(name, propertyValues, source);
    }
}
