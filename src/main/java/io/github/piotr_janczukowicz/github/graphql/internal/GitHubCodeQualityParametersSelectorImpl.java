package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCodeQualityParametersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCodeQualitySeverity;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubCodeQualityParametersSelectorImpl implements GitHubCodeQualityParametersSelector {

    private final Cursor cursor;

    GitHubCodeQualityParametersSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitHubCodeQualitySeverity severity() {
        return cursor.requiredScalar(
                "severity", LeafType.ofEnum(GitHubCodeQualitySeverity::of, GitHubCodeQualitySeverity.ALL));
    }
}
