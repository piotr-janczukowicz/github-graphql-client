package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateRepositoryCustomPropertyInputBuilder {

    private List<String> allowedValues;
    private String clientMutationId;
    private String defaultValue;
    private String description;
    private String propertyName;
    private String regex;
    private Boolean requireExplicitValues;
    private Boolean required;
    private String sourceId;
    private GitHubCustomPropertyValueType valueType;
    private GitHubRepositoryCustomPropertyValuesEditableBy valuesEditableBy;

    private GitHubCreateRepositoryCustomPropertyInputBuilder() {}

    public static GitHubCreateRepositoryCustomPropertyInputBuilder builder() {
        return new GitHubCreateRepositoryCustomPropertyInputBuilder();
    }

    public static GitHubCreateRepositoryCustomPropertyInputBuilder builder(final GitHubCreateRepositoryCustomPropertyInput from) {
        return new GitHubCreateRepositoryCustomPropertyInputBuilder()
                .allowedValues(from.allowedValues())
                .clientMutationId(from.clientMutationId())
                .defaultValue(from.defaultValue())
                .description(from.description())
                .propertyName(from.propertyName())
                .regex(from.regex())
                .requireExplicitValues(from.requireExplicitValues())
                .required(from.required())
                .sourceId(from.sourceId())
                .valueType(from.valueType())
                .valuesEditableBy(from.valuesEditableBy());
    }

    public GitHubCreateRepositoryCustomPropertyInputBuilder allowedValues(final List<String> allowedValues) {
        this.allowedValues = allowedValues;
        return this;
    }

    public GitHubCreateRepositoryCustomPropertyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateRepositoryCustomPropertyInputBuilder defaultValue(final String defaultValue) {
        this.defaultValue = defaultValue;
        return this;
    }

    public GitHubCreateRepositoryCustomPropertyInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateRepositoryCustomPropertyInputBuilder propertyName(final String propertyName) {
        this.propertyName = propertyName;
        return this;
    }

    public GitHubCreateRepositoryCustomPropertyInputBuilder regex(final String regex) {
        this.regex = regex;
        return this;
    }

    public GitHubCreateRepositoryCustomPropertyInputBuilder requireExplicitValues(final Boolean requireExplicitValues) {
        this.requireExplicitValues = requireExplicitValues;
        return this;
    }

    public GitHubCreateRepositoryCustomPropertyInputBuilder required(final Boolean required) {
        this.required = required;
        return this;
    }

    public GitHubCreateRepositoryCustomPropertyInputBuilder sourceId(final String sourceId) {
        this.sourceId = sourceId;
        return this;
    }

    public GitHubCreateRepositoryCustomPropertyInputBuilder valueType(final GitHubCustomPropertyValueType valueType) {
        this.valueType = valueType;
        return this;
    }

    public GitHubCreateRepositoryCustomPropertyInputBuilder valuesEditableBy(final GitHubRepositoryCustomPropertyValuesEditableBy valuesEditableBy) {
        this.valuesEditableBy = valuesEditableBy;
        return this;
    }

    public GitHubCreateRepositoryCustomPropertyInput build() {
        return new GitHubCreateRepositoryCustomPropertyInput(allowedValues, clientMutationId, defaultValue, description, propertyName, regex, requireExplicitValues, required, sourceId, valueType, valuesEditableBy);
    }
}
