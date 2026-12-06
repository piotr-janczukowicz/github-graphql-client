package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateProjectV2FieldInputBuilder {

    private String clientMutationId;
    private String fieldId;
    private GitHubProjectV2IterationFieldConfigurationInput iterationConfiguration;
    private List<GitHubProjectV2MultiSelectFieldOptionInput> multiSelectOptions;
    private String name;
    private List<GitHubProjectV2SingleSelectFieldOptionInput> singleSelectOptions;

    private GitHubUpdateProjectV2FieldInputBuilder() {}

    public static GitHubUpdateProjectV2FieldInputBuilder builder() {
        return new GitHubUpdateProjectV2FieldInputBuilder();
    }

    public static GitHubUpdateProjectV2FieldInputBuilder builder(final GitHubUpdateProjectV2FieldInput from) {
        return new GitHubUpdateProjectV2FieldInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fieldId(from.fieldId())
                .iterationConfiguration(from.iterationConfiguration())
                .multiSelectOptions(from.multiSelectOptions())
                .name(from.name())
                .singleSelectOptions(from.singleSelectOptions());
    }

    public GitHubUpdateProjectV2FieldInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateProjectV2FieldInputBuilder fieldId(final String fieldId) {
        this.fieldId = fieldId;
        return this;
    }

    public GitHubUpdateProjectV2FieldInputBuilder iterationConfiguration(final GitHubProjectV2IterationFieldConfigurationInput iterationConfiguration) {
        this.iterationConfiguration = iterationConfiguration;
        return this;
    }

    public GitHubUpdateProjectV2FieldInputBuilder multiSelectOptions(final List<GitHubProjectV2MultiSelectFieldOptionInput> multiSelectOptions) {
        this.multiSelectOptions = multiSelectOptions;
        return this;
    }

    public GitHubUpdateProjectV2FieldInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateProjectV2FieldInputBuilder singleSelectOptions(final List<GitHubProjectV2SingleSelectFieldOptionInput> singleSelectOptions) {
        this.singleSelectOptions = singleSelectOptions;
        return this;
    }

    public GitHubUpdateProjectV2FieldInput build() {
        return new GitHubUpdateProjectV2FieldInput(clientMutationId, fieldId, iterationConfiguration, multiSelectOptions, name, singleSelectOptions);
    }
}
