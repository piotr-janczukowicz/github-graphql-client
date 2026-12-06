package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewSourceKind;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewSourceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubCopilotCodeReviewSourceSelectorImpl implements GitHubCopilotCodeReviewSourceSelector {

    private final Cursor cursor;

    GitHubCopilotCodeReviewSourceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitHubCopilotCodeReviewSourceKind kind() {
        return cursor.requiredScalar(
                "kind",
                LeafType.ofEnum(
                        GitHubCopilotCodeReviewSourceKind::of, GitHubCopilotCodeReviewSourceKind.CUSTOM_INSTRUCTIONS));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String path() {
        return cursor.scalar("path", LeafType.STRING);
    }
}
