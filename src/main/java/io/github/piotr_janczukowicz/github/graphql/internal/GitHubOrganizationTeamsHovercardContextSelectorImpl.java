package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationTeamsHovercardContextSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubOrganizationTeamsHovercardContextSelectorImpl
        implements GitHubOrganizationTeamsHovercardContextSelector {

    private final Cursor cursor;

    GitHubOrganizationTeamsHovercardContextSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String message() {
        return cursor.requiredScalar("message", LeafType.STRING);
    }

    @Override
    public String octicon() {
        return cursor.requiredScalar("octicon", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> relevantTeams(
            final Paging paging, final Function<GitHubTeamSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "relevantTeams",
                child -> selection.apply(new GitHubTeamSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public String teamsResourcePath() {
        return cursor.requiredScalar("teamsResourcePath", LeafType.STRING);
    }

    @Override
    public String teamsUrl() {
        return cursor.requiredScalar("teamsUrl", LeafType.STRING);
    }

    @Override
    public int totalTeamCount() {
        return cursor.requiredScalar("totalTeamCount", LeafType.INT);
    }
}
