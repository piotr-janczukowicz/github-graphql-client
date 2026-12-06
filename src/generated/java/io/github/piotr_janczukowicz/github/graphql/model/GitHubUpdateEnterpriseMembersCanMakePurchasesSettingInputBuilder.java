package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private GitHubEnterpriseMembersCanMakePurchasesSettingValue settingValue;

    private GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInputBuilder() {}

    public static GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInputBuilder builder() {
        return new GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInputBuilder();
    }

    public static GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInputBuilder builder(final GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInput from) {
        return new GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .settingValue(from.settingValue());
    }

    public GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInputBuilder settingValue(final GitHubEnterpriseMembersCanMakePurchasesSettingValue settingValue) {
        this.settingValue = settingValue;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInput build() {
        return new GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInput(clientMutationId, enterpriseId, settingValue);
    }
}
