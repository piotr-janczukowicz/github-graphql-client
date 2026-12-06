package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilter(
        @Nullable GitHubOrganizationInvitationSource invitationSource,
        @Nullable List<String> organizationLogins,
        @Nullable String query) {
    public GitHubEnterpriseOwnerInfoPendingMemberInvitationsFilter {
        organizationLogins = ListUtils.copy(organizationLogins);
    }
}
