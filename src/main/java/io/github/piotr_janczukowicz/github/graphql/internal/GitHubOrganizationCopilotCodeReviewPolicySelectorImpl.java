package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewPolicyManager;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewPolicySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewPolicyState;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubOrganizationCopilotCodeReviewPolicySelectorImpl
        implements GitHubOrganizationCopilotCodeReviewPolicySelector {

    private final Cursor cursor;

    GitHubOrganizationCopilotCodeReviewPolicySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitHubOrganizationCopilotCodeReviewPolicyState configuredState() {
        return cursor.scalar(
                "configuredState",
                LeafType.ofEnum(
                        GitHubOrganizationCopilotCodeReviewPolicyState::of,
                        GitHubOrganizationCopilotCodeReviewPolicyState.DISABLED));
    }

    @Override
    public boolean editable() {
        return cursor.requiredScalar("editable", LeafType.BOOLEAN);
    }

    @Override
    public GitHubOrganizationCopilotCodeReviewPolicyState effectiveState() {
        return cursor.requiredScalar(
                "effectiveState",
                LeafType.ofEnum(
                        GitHubOrganizationCopilotCodeReviewPolicyState::of,
                        GitHubOrganizationCopilotCodeReviewPolicyState.DISABLED));
    }

    @Override
    public GitHubOrganizationCopilotCodeReviewPolicyManager managedBy() {
        return cursor.requiredScalar(
                "managedBy",
                LeafType.ofEnum(
                        GitHubOrganizationCopilotCodeReviewPolicyManager::of,
                        GitHubOrganizationCopilotCodeReviewPolicyManager.ENTERPRISE));
    }
}
