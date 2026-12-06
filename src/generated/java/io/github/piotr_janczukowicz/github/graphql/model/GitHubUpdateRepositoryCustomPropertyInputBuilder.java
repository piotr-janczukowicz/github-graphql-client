package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateRepositoryCustomPropertyInputBuilder {

    private List<String> allowedValues;
    private String clientMutationId;
    private String defaultValue;
    private String description;
    private String regex;
    private String repositoryCustomPropertyId;
    private Boolean requireExplicitValues;
    private Boolean required;
    private GitHubRepositoryCustomPropertyValuesEditableBy valuesEditableBy;

    private GitHubUpdateRepositoryCustomPropertyInputBuilder() {}

    public static GitHubUpdateRepositoryCustomPropertyInputBuilder builder() {
        return new GitHubUpdateRepositoryCustomPropertyInputBuilder();
    }

    public static GitHubUpdateRepositoryCustomPropertyInputBuilder builder(final GitHubUpdateRepositoryCustomPropertyInput from) {
        return new GitHubUpdateRepositoryCustomPropertyInputBuilder()
                .allowedValues(from.allowedValues())
                .clientMutationId(from.clientMutationId())
                .defaultValue(from.defaultValue())
                .description(from.description())
                .regex(from.regex())
                .repositoryCustomPropertyId(from.repositoryCustomPropertyId())
                .requireExplicitValues(from.requireExplicitValues())
                .required(from.required())
                .valuesEditableBy(from.valuesEditableBy());
    }

    public GitHubUpdateRepositoryCustomPropertyInputBuilder allowedValues(final List<String> allowedValues) {
        this.allowedValues = allowedValues;
        return this;
    }

    public GitHubUpdateRepositoryCustomPropertyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateRepositoryCustomPropertyInputBuilder defaultValue(final String defaultValue) {
        this.defaultValue = defaultValue;
        return this;
    }

    public GitHubUpdateRepositoryCustomPropertyInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateRepositoryCustomPropertyInputBuilder regex(final String regex) {
        this.regex = regex;
        return this;
    }

    public GitHubUpdateRepositoryCustomPropertyInputBuilder repositoryCustomPropertyId(final String repositoryCustomPropertyId) {
        this.repositoryCustomPropertyId = repositoryCustomPropertyId;
        return this;
    }

    public GitHubUpdateRepositoryCustomPropertyInputBuilder requireExplicitValues(final Boolean requireExplicitValues) {
        this.requireExplicitValues = requireExplicitValues;
        return this;
    }

    public GitHubUpdateRepositoryCustomPropertyInputBuilder required(final Boolean required) {
        this.required = required;
        return this;
    }

    public GitHubUpdateRepositoryCustomPropertyInputBuilder valuesEditableBy(final GitHubRepositoryCustomPropertyValuesEditableBy valuesEditableBy) {
        this.valuesEditableBy = valuesEditableBy;
        return this;
    }

    public GitHubUpdateRepositoryCustomPropertyInput build() {
        return new GitHubUpdateRepositoryCustomPropertyInput(allowedValues, clientMutationId, defaultValue, description, regex, repositoryCustomPropertyId, requireExplicitValues, required, valuesEditableBy);
    }
}
