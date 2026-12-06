package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubTeamChildTeamsFilter(
        @Nullable Boolean immediateOnly,
        @Nullable GitHubTeamOrder orderBy,
        @Nullable List<String> userLogins) {
    public GitHubTeamChildTeamsFilter {
        userLogins = ListUtils.copy(userLogins);
    }
}
