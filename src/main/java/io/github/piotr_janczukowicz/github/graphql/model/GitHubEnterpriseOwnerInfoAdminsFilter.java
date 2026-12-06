package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubEnterpriseOwnerInfoAdminsFilter(
        @Nullable Boolean hasTwoFactorEnabled,
        @Nullable GitHubEnterpriseMemberOrder orderBy,
        @Nullable List<String> organizationLogins,
        @Nullable String query,
        @Nullable GitHubEnterpriseAdministratorRole role,
        @Nullable GitHubTwoFactorCredentialSecurityType twoFactorMethodSecurity) {
    public GitHubEnterpriseOwnerInfoAdminsFilter {
        organizationLogins = ListUtils.copy(organizationLogins);
    }
}
