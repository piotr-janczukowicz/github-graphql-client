package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseCopilotCodeReviewPolicySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateEnterpriseCopilotCodeReviewPolicyPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUpdateEnterpriseCopilotCodeReviewPolicyPayloadSelectorImpl
        implements GitHubUpdateEnterpriseCopilotCodeReviewPolicyPayloadSelector {

    private final Cursor cursor;

    GitHubUpdateEnterpriseCopilotCodeReviewPolicyPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R policy(
            final Function<GitHubEnterpriseCopilotCodeReviewPolicySelector, R> selection) {
        return cursor.object(
                "policy", child -> selection.apply(new GitHubEnterpriseCopilotCodeReviewPolicySelectorImpl(child)));
    }
}
