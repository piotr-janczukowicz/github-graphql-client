package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseMembersCanViewDependencyInsightsSettingInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private GitHubEnterpriseEnabledDisabledSettingValue settingValue;

    private GitHubUpdateEnterpriseMembersCanViewDependencyInsightsSettingInputBuilder() {}

    public static GitHubUpdateEnterpriseMembersCanViewDependencyInsightsSettingInputBuilder builder() {
        return new GitHubUpdateEnterpriseMembersCanViewDependencyInsightsSettingInputBuilder();
    }

    public static GitHubUpdateEnterpriseMembersCanViewDependencyInsightsSettingInputBuilder builder(final GitHubUpdateEnterpriseMembersCanViewDependencyInsightsSettingInput from) {
        return new GitHubUpdateEnterpriseMembersCanViewDependencyInsightsSettingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .settingValue(from.settingValue());
    }

    public GitHubUpdateEnterpriseMembersCanViewDependencyInsightsSettingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanViewDependencyInsightsSettingInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanViewDependencyInsightsSettingInputBuilder settingValue(final GitHubEnterpriseEnabledDisabledSettingValue settingValue) {
        this.settingValue = settingValue;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanViewDependencyInsightsSettingInput build() {
        return new GitHubUpdateEnterpriseMembersCanViewDependencyInsightsSettingInput(clientMutationId, enterpriseId, settingValue);
    }
}
