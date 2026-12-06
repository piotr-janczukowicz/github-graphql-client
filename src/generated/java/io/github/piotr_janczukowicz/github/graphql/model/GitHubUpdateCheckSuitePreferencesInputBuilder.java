package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateCheckSuitePreferencesInputBuilder {

    private List<GitHubCheckSuiteAutoTriggerPreference> autoTriggerPreferences;
    private String clientMutationId;
    private String repositoryId;

    private GitHubUpdateCheckSuitePreferencesInputBuilder() {}

    public static GitHubUpdateCheckSuitePreferencesInputBuilder builder() {
        return new GitHubUpdateCheckSuitePreferencesInputBuilder();
    }

    public static GitHubUpdateCheckSuitePreferencesInputBuilder builder(final GitHubUpdateCheckSuitePreferencesInput from) {
        return new GitHubUpdateCheckSuitePreferencesInputBuilder()
                .autoTriggerPreferences(from.autoTriggerPreferences())
                .clientMutationId(from.clientMutationId())
                .repositoryId(from.repositoryId());
    }

    public GitHubUpdateCheckSuitePreferencesInputBuilder autoTriggerPreferences(final List<GitHubCheckSuiteAutoTriggerPreference> autoTriggerPreferences) {
        this.autoTriggerPreferences = autoTriggerPreferences;
        return this;
    }

    public GitHubUpdateCheckSuitePreferencesInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateCheckSuitePreferencesInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubUpdateCheckSuitePreferencesInput build() {
        return new GitHubUpdateCheckSuitePreferencesInput(autoTriggerPreferences, clientMutationId, repositoryId);
    }
}
