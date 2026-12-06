package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubEnterpriseEnterpriseTeamsFilter(
        @Nullable GitHubEnterpriseTeamOrder orderBy,
        @Nullable String query,
        @Nullable List<String> userLogins) {
    public GitHubEnterpriseEnterpriseTeamsFilter {
        userLogins = ListUtils.copy(userLogins);
    }
}
