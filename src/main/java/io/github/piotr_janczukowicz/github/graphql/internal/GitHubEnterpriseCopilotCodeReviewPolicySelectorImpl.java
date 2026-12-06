package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseCopilotCodeReviewPolicySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseCopilotCodeReviewPolicyState;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubEnterpriseCopilotCodeReviewPolicySelectorImpl
        implements GitHubEnterpriseCopilotCodeReviewPolicySelector {

    private final Cursor cursor;

    GitHubEnterpriseCopilotCodeReviewPolicySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitHubEnterpriseCopilotCodeReviewPolicyState policyState() {
        return cursor.scalar(
                "policyState",
                LeafType.ofEnum(
                        GitHubEnterpriseCopilotCodeReviewPolicyState::of,
                        GitHubEnterpriseCopilotCodeReviewPolicyState.CONFIGURED_BY_ORGANIZATION_ADMINS));
    }
}
