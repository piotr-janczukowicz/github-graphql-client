package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewEffortLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewDefaultEffortSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewPolicyManager;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubOrganizationCopilotCodeReviewDefaultEffortSelectorImpl
        implements GitHubOrganizationCopilotCodeReviewDefaultEffortSelector {

    private final Cursor cursor;

    GitHubOrganizationCopilotCodeReviewDefaultEffortSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitHubCopilotCodeReviewEffortLevel configured() {
        return cursor.scalar(
                "configured",
                LeafType.ofEnum(GitHubCopilotCodeReviewEffortLevel::of, GitHubCopilotCodeReviewEffortLevel.ADAPTIVE));
    }

    @Override
    public boolean editable() {
        return cursor.requiredScalar("editable", LeafType.BOOLEAN);
    }

    @Override
    public GitHubCopilotCodeReviewEffortLevel effective() {
        return cursor.requiredScalar(
                "effective",
                LeafType.ofEnum(GitHubCopilotCodeReviewEffortLevel::of, GitHubCopilotCodeReviewEffortLevel.ADAPTIVE));
    }

    @Override
    public GitHubCopilotCodeReviewEffortLevel githubDefault() {
        return cursor.requiredScalar(
                "githubDefault",
                LeafType.ofEnum(GitHubCopilotCodeReviewEffortLevel::of, GitHubCopilotCodeReviewEffortLevel.ADAPTIVE));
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
