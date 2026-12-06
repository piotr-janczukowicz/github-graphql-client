package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateIpAllowListEnabledSettingInputBuilder {

    private String clientMutationId;
    private String ownerId;
    private GitHubIpAllowListEnabledSettingValue settingValue;

    private GitHubUpdateIpAllowListEnabledSettingInputBuilder() {}

    public static GitHubUpdateIpAllowListEnabledSettingInputBuilder builder() {
        return new GitHubUpdateIpAllowListEnabledSettingInputBuilder();
    }

    public static GitHubUpdateIpAllowListEnabledSettingInputBuilder builder(final GitHubUpdateIpAllowListEnabledSettingInput from) {
        return new GitHubUpdateIpAllowListEnabledSettingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .ownerId(from.ownerId())
                .settingValue(from.settingValue());
    }

    public GitHubUpdateIpAllowListEnabledSettingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateIpAllowListEnabledSettingInputBuilder ownerId(final String ownerId) {
        this.ownerId = ownerId;
        return this;
    }

    public GitHubUpdateIpAllowListEnabledSettingInputBuilder settingValue(final GitHubIpAllowListEnabledSettingValue settingValue) {
        this.settingValue = settingValue;
        return this;
    }

    public GitHubUpdateIpAllowListEnabledSettingInput build() {
        return new GitHubUpdateIpAllowListEnabledSettingInput(clientMutationId, ownerId, settingValue);
    }
}
