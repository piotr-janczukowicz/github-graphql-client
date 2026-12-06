package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubEnterpriseMembersFilter(
        @Nullable GitHubEnterpriseUserDeployment deployment,
        @Nullable Boolean hasTwoFactorEnabled,
        @Nullable GitHubEnterpriseMemberOrder orderBy,
        @Nullable List<String> organizationLogins,
        @Nullable String query,
        @Nullable GitHubEnterpriseUserAccountMembershipRole role,
        @Nullable GitHubTwoFactorCredentialSecurityType twoFactorMethodSecurity) {
    public GitHubEnterpriseMembersFilter {
        organizationLogins = ListUtils.copy(organizationLogins);
    }
}
