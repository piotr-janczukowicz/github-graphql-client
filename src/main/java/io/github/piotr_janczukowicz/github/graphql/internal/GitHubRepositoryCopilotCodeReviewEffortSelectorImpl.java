package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewEffortLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCopilotCodeReviewEffortSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubRepositoryCopilotCodeReviewEffortSelectorImpl
        implements GitHubRepositoryCopilotCodeReviewEffortSelector {

    private final Cursor cursor;

    GitHubRepositoryCopilotCodeReviewEffortSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitHubCopilotCodeReviewEffortLevel configured() {
        return cursor.scalar(
                "configured",
                LeafType.ofEnum(GitHubCopilotCodeReviewEffortLevel::of, GitHubCopilotCodeReviewEffortLevel.ADAPTIVE));
    }

    @Override
    public GitHubCopilotCodeReviewEffortLevel effective() {
        return cursor.requiredScalar(
                "effective",
                LeafType.ofEnum(GitHubCopilotCodeReviewEffortLevel::of, GitHubCopilotCodeReviewEffortLevel.ADAPTIVE));
    }
}
