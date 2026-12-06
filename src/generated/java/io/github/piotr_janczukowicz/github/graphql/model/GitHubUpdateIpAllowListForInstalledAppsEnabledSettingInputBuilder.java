package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInputBuilder {

    private String clientMutationId;
    private String ownerId;
    private GitHubIpAllowListForInstalledAppsEnabledSettingValue settingValue;

    private GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInputBuilder() {}

    public static GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInputBuilder builder() {
        return new GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInputBuilder();
    }

    public static GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInputBuilder builder(final GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInput from) {
        return new GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .ownerId(from.ownerId())
                .settingValue(from.settingValue());
    }

    public GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInputBuilder ownerId(final String ownerId) {
        this.ownerId = ownerId;
        return this;
    }

    public GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInputBuilder settingValue(final GitHubIpAllowListForInstalledAppsEnabledSettingValue settingValue) {
        this.settingValue = settingValue;
        return this;
    }

    public GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInput build() {
        return new GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInput(clientMutationId, ownerId, settingValue);
    }
}
