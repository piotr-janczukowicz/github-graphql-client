package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilter(
        @Nullable Boolean hasTwoFactorEnabled,
        @Nullable String login,
        @Nullable GitHubEnterpriseMemberOrder orderBy,
        @Nullable List<String> organizationLogins,
        @Nullable String query,
        @Nullable GitHubTwoFactorCredentialSecurityType twoFactorMethodSecurity,
        @Nullable GitHubRepositoryVisibility visibility) {
    public GitHubEnterpriseOwnerInfoOutsideCollaboratorsFilter {
        organizationLogins = ListUtils.copy(organizationLogins);
    }
}
