package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private GitHubEnterpriseDisallowedMethodsSettingValue settingValue;

    private GitHubUpdateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingInputBuilder() {}

    public static GitHubUpdateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingInputBuilder builder() {
        return new GitHubUpdateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingInputBuilder();
    }

    public static GitHubUpdateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingInputBuilder builder(final GitHubUpdateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingInput from) {
        return new GitHubUpdateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .settingValue(from.settingValue());
    }

    public GitHubUpdateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubUpdateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingInputBuilder settingValue(final GitHubEnterpriseDisallowedMethodsSettingValue settingValue) {
        this.settingValue = settingValue;
        return this;
    }

    public GitHubUpdateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingInput build() {
        return new GitHubUpdateEnterpriseTwoFactorAuthenticationDisallowedMethodsSettingInput(clientMutationId, enterpriseId, settingValue);
    }
}
