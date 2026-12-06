package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseMembersCanDeleteIssuesSettingInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private GitHubEnterpriseEnabledDisabledSettingValue settingValue;

    private GitHubUpdateEnterpriseMembersCanDeleteIssuesSettingInputBuilder() {}

    public static GitHubUpdateEnterpriseMembersCanDeleteIssuesSettingInputBuilder builder() {
        return new GitHubUpdateEnterpriseMembersCanDeleteIssuesSettingInputBuilder();
    }

    public static GitHubUpdateEnterpriseMembersCanDeleteIssuesSettingInputBuilder builder(final GitHubUpdateEnterpriseMembersCanDeleteIssuesSettingInput from) {
        return new GitHubUpdateEnterpriseMembersCanDeleteIssuesSettingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .settingValue(from.settingValue());
    }

    public GitHubUpdateEnterpriseMembersCanDeleteIssuesSettingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanDeleteIssuesSettingInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanDeleteIssuesSettingInputBuilder settingValue(final GitHubEnterpriseEnabledDisabledSettingValue settingValue) {
        this.settingValue = settingValue;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanDeleteIssuesSettingInput build() {
        return new GitHubUpdateEnterpriseMembersCanDeleteIssuesSettingInput(clientMutationId, enterpriseId, settingValue);
    }
}
