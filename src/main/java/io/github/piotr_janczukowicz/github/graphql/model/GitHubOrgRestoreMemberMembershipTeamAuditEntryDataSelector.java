package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubOrgRestoreMemberMembershipTeamAuditEntryDataSelector {

    <R extends @Nullable Object> @Nullable R team(Function<GitHubTeamSelector, R> selection);

    @Nullable String teamName();

    @Nullable String teamResourcePath();

    @Nullable String teamUrl();
}
