package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAddEnterpriseOrganizationMemberInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private String organizationId;
    private GitHubOrganizationMemberRole role;
    private List<String> userIds;

    private GitHubAddEnterpriseOrganizationMemberInputBuilder() {}

    public static GitHubAddEnterpriseOrganizationMemberInputBuilder builder() {
        return new GitHubAddEnterpriseOrganizationMemberInputBuilder();
    }

    public static GitHubAddEnterpriseOrganizationMemberInputBuilder builder(final GitHubAddEnterpriseOrganizationMemberInput from) {
        return new GitHubAddEnterpriseOrganizationMemberInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .organizationId(from.organizationId())
                .role(from.role())
                .userIds(from.userIds());
    }

    public GitHubAddEnterpriseOrganizationMemberInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAddEnterpriseOrganizationMemberInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubAddEnterpriseOrganizationMemberInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubAddEnterpriseOrganizationMemberInputBuilder role(final GitHubOrganizationMemberRole role) {
        this.role = role;
        return this;
    }

    public GitHubAddEnterpriseOrganizationMemberInputBuilder userIds(final List<String> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitHubAddEnterpriseOrganizationMemberInput build() {
        return new GitHubAddEnterpriseOrganizationMemberInput(clientMutationId, enterpriseId, organizationId, role, userIds);
    }
}
