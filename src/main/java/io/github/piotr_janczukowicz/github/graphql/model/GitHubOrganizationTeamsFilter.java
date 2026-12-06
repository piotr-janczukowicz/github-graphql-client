package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubOrganizationTeamsFilter(
        @Nullable Boolean ldapMapped,
        @Nullable GitHubTeamNotificationSetting notificationSetting,
        @Nullable GitHubTeamOrder orderBy,
        @Nullable GitHubTeamPrivacy privacy,
        @Nullable String query,
        @Nullable GitHubTeamRole role,
        @Nullable Boolean rootTeamsOnly,
        @Nullable List<String> userLogins) {
    public GitHubOrganizationTeamsFilter {
        userLogins = ListUtils.copy(userLogins);
    }
}
