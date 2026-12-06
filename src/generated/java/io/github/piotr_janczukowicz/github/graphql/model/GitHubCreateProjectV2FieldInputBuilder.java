package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateProjectV2FieldInputBuilder {

    private String clientMutationId;
    private GitHubProjectV2CustomFieldType dataType;
    private GitHubProjectV2IterationFieldConfigurationInput iterationConfiguration;
    private List<GitHubProjectV2MultiSelectFieldOptionInput> multiSelectOptions;
    private String name;
    private String projectId;
    private List<GitHubProjectV2SingleSelectFieldOptionInput> singleSelectOptions;

    private GitHubCreateProjectV2FieldInputBuilder() {}

    public static GitHubCreateProjectV2FieldInputBuilder builder() {
        return new GitHubCreateProjectV2FieldInputBuilder();
    }

    public static GitHubCreateProjectV2FieldInputBuilder builder(final GitHubCreateProjectV2FieldInput from) {
        return new GitHubCreateProjectV2FieldInputBuilder()
                .clientMutationId(from.clientMutationId())
                .dataType(from.dataType())
                .iterationConfiguration(from.iterationConfiguration())
                .multiSelectOptions(from.multiSelectOptions())
                .name(from.name())
                .projectId(from.projectId())
                .singleSelectOptions(from.singleSelectOptions());
    }

    public GitHubCreateProjectV2FieldInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateProjectV2FieldInputBuilder dataType(final GitHubProjectV2CustomFieldType dataType) {
        this.dataType = dataType;
        return this;
    }

    public GitHubCreateProjectV2FieldInputBuilder iterationConfiguration(final GitHubProjectV2IterationFieldConfigurationInput iterationConfiguration) {
        this.iterationConfiguration = iterationConfiguration;
        return this;
    }

    public GitHubCreateProjectV2FieldInputBuilder multiSelectOptions(final List<GitHubProjectV2MultiSelectFieldOptionInput> multiSelectOptions) {
        this.multiSelectOptions = multiSelectOptions;
        return this;
    }

    public GitHubCreateProjectV2FieldInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateProjectV2FieldInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubCreateProjectV2FieldInputBuilder singleSelectOptions(final List<GitHubProjectV2SingleSelectFieldOptionInput> singleSelectOptions) {
        this.singleSelectOptions = singleSelectOptions;
        return this;
    }

    public GitHubCreateProjectV2FieldInput build() {
        return new GitHubCreateProjectV2FieldInput(clientMutationId, dataType, iterationConfiguration, multiSelectOptions, name, projectId, singleSelectOptions);
    }
}
