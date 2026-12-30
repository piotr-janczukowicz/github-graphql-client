package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewSourceKind;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewSourceScope;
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
    public @Nullable String contributorId() {
        return cursor.scalar("contributorId", LeafType.STRING);
    }

    @Override
    public GitHubCopilotCodeReviewSourceKind kind() {
        return cursor.requiredScalar(
                "kind",
                LeafType.ofEnum(GitHubCopilotCodeReviewSourceKind::of, GitHubCopilotCodeReviewSourceKind.CUSTOM_AGENT));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String path() {
        return cursor.scalar("path", LeafType.STRING);
    }

    @Override
    public @Nullable String pluginName() {
        return cursor.scalar("pluginName", LeafType.STRING);
    }

    @Override
    public @Nullable GitHubCopilotCodeReviewSourceScope scope() {
        return cursor.scalar(
                "scope",
                LeafType.ofEnum(GitHubCopilotCodeReviewSourceScope::of, GitHubCopilotCodeReviewSourceScope.ENTERPRISE));
    }
}
