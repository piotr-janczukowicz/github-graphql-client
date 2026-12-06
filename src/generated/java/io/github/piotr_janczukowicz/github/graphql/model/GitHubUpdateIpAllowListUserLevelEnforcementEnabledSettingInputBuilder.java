package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingInputBuilder {

    private String clientMutationId;
    private String ownerId;
    private GitHubIpAllowListUserLevelEnforcementEnabledSettingValue settingValue;

    private GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingInputBuilder() {}

    public static GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingInputBuilder builder() {
        return new GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingInputBuilder();
    }

    public static GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingInputBuilder builder(final GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingInput from) {
        return new GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .ownerId(from.ownerId())
                .settingValue(from.settingValue());
    }

    public GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingInputBuilder ownerId(final String ownerId) {
        this.ownerId = ownerId;
        return this;
    }

    public GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingInputBuilder settingValue(final GitHubIpAllowListUserLevelEnforcementEnabledSettingValue settingValue) {
        this.settingValue = settingValue;
        return this;
    }

    public GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingInput build() {
        return new GitHubUpdateIpAllowListUserLevelEnforcementEnabledSettingInput(clientMutationId, ownerId, settingValue);
    }
}
