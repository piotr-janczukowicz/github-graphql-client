package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private GitHubEnterpriseDefaultRepositoryPermissionSettingValue settingValue;

    private GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInputBuilder() {}

    public static GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInputBuilder builder() {
        return new GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInputBuilder();
    }

    public static GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInputBuilder builder(final GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInput from) {
        return new GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .settingValue(from.settingValue());
    }

    public GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInputBuilder settingValue(final GitHubEnterpriseDefaultRepositoryPermissionSettingValue settingValue) {
        this.settingValue = settingValue;
        return this;
    }

    public GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInput build() {
        return new GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInput(clientMutationId, enterpriseId, settingValue);
    }
}
