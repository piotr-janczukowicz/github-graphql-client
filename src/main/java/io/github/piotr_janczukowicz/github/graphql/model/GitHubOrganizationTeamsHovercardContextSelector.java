package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubOrganizationTeamsHovercardContextSelector {

    String message();

    String octicon();

    <R extends @Nullable Object> Connection<R> relevantTeams(Paging paging, Function<GitHubTeamSelector, R> selection);

    String teamsResourcePath();

    String teamsUrl();

    int totalTeamCount();
}
