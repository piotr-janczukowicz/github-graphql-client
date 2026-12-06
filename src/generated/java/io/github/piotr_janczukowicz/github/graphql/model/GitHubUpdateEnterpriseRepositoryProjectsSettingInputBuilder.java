package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseRepositoryProjectsSettingInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private GitHubEnterpriseEnabledDisabledSettingValue settingValue;

    private GitHubUpdateEnterpriseRepositoryProjectsSettingInputBuilder() {}

    public static GitHubUpdateEnterpriseRepositoryProjectsSettingInputBuilder builder() {
        return new GitHubUpdateEnterpriseRepositoryProjectsSettingInputBuilder();
    }

    public static GitHubUpdateEnterpriseRepositoryProjectsSettingInputBuilder builder(final GitHubUpdateEnterpriseRepositoryProjectsSettingInput from) {
        return new GitHubUpdateEnterpriseRepositoryProjectsSettingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .settingValue(from.settingValue());
    }

    public GitHubUpdateEnterpriseRepositoryProjectsSettingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateEnterpriseRepositoryProjectsSettingInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubUpdateEnterpriseRepositoryProjectsSettingInputBuilder settingValue(final GitHubEnterpriseEnabledDisabledSettingValue settingValue) {
        this.settingValue = settingValue;
        return this;
    }

    public GitHubUpdateEnterpriseRepositoryProjectsSettingInput build() {
        return new GitHubUpdateEnterpriseRepositoryProjectsSettingInput(clientMutationId, enterpriseId, settingValue);
    }
}
