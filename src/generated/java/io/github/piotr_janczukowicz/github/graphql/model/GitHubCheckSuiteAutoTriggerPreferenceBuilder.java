package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCheckSuiteAutoTriggerPreferenceBuilder {

    private String appId;
    private Boolean setting;

    private GitHubCheckSuiteAutoTriggerPreferenceBuilder() {}

    public static GitHubCheckSuiteAutoTriggerPreferenceBuilder builder() {
        return new GitHubCheckSuiteAutoTriggerPreferenceBuilder();
    }

    public static GitHubCheckSuiteAutoTriggerPreferenceBuilder builder(final GitHubCheckSuiteAutoTriggerPreference from) {
        return new GitHubCheckSuiteAutoTriggerPreferenceBuilder()
                .appId(from.appId())
                .setting(from.setting());
    }

    public GitHubCheckSuiteAutoTriggerPreferenceBuilder appId(final String appId) {
        this.appId = appId;
        return this;
    }

    public GitHubCheckSuiteAutoTriggerPreferenceBuilder setting(final Boolean setting) {
        this.setting = setting;
        return this;
    }

    public GitHubCheckSuiteAutoTriggerPreference build() {
        return new GitHubCheckSuiteAutoTriggerPreference(appId, setting);
    }
}
