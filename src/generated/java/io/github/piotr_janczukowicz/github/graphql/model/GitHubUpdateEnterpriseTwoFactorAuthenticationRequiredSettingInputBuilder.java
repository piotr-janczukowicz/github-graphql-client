package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseTwoFactorAuthenticationRequiredSettingInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private GitHubEnterpriseEnabledSettingValue settingValue;

    private GitHubUpdateEnterpriseTwoFactorAuthenticationRequiredSettingInputBuilder() {}

    public static GitHubUpdateEnterpriseTwoFactorAuthenticationRequiredSettingInputBuilder builder() {
        return new GitHubUpdateEnterpriseTwoFactorAuthenticationRequiredSettingInputBuilder();
    }

    public static GitHubUpdateEnterpriseTwoFactorAuthenticationRequiredSettingInputBuilder builder(final GitHubUpdateEnterpriseTwoFactorAuthenticationRequiredSettingInput from) {
        return new GitHubUpdateEnterpriseTwoFactorAuthenticationRequiredSettingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .settingValue(from.settingValue());
    }

    public GitHubUpdateEnterpriseTwoFactorAuthenticationRequiredSettingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateEnterpriseTwoFactorAuthenticationRequiredSettingInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubUpdateEnterpriseTwoFactorAuthenticationRequiredSettingInputBuilder settingValue(final GitHubEnterpriseEnabledSettingValue settingValue) {
        this.settingValue = settingValue;
        return this;
    }

    public GitHubUpdateEnterpriseTwoFactorAuthenticationRequiredSettingInput build() {
        return new GitHubUpdateEnterpriseTwoFactorAuthenticationRequiredSettingInput(clientMutationId, enterpriseId, settingValue);
    }
}
