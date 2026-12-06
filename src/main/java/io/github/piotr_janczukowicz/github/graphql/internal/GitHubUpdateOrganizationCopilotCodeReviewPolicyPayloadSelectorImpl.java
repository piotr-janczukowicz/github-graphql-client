package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewPolicyConflict;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewPolicySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateOrganizationCopilotCodeReviewPolicyPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUpdateOrganizationCopilotCodeReviewPolicyPayloadSelectorImpl
        implements GitHubUpdateOrganizationCopilotCodeReviewPolicyPayloadSelector {

    private final Cursor cursor;

    GitHubUpdateOrganizationCopilotCodeReviewPolicyPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public @Nullable GitHubOrganizationCopilotCodeReviewPolicyConflict conflict() {
        return cursor.scalar(
                "conflict",
                LeafType.ofEnum(
                        GitHubOrganizationCopilotCodeReviewPolicyConflict::of,
                        GitHubOrganizationCopilotCodeReviewPolicyConflict.POLICY_MANAGED_BY_ENTERPRISE));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R policy(
            final Function<GitHubOrganizationCopilotCodeReviewPolicySelector, R> selection) {
        return cursor.object(
                "policy", child -> selection.apply(new GitHubOrganizationCopilotCodeReviewPolicySelectorImpl(child)));
    }
}
