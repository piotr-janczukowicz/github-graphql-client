package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewRunnerConfiguredBy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewRunnerType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewRunnerConfigurationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitHubOrganizationCopilotCodeReviewRunnerConfigurationSelectorImpl
        implements GitHubOrganizationCopilotCodeReviewRunnerConfigurationSelector {

    private final Cursor cursor;

    GitHubOrganizationCopilotCodeReviewRunnerConfigurationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean allowRepositoryCustomization() {
        return cursor.requiredScalar("allowRepositoryCustomization", LeafType.BOOLEAN);
    }

    @Override
    public GitHubCopilotCodeReviewRunnerConfiguredBy configuredBy() {
        return cursor.requiredScalar(
                "configuredBy",
                LeafType.ofEnum(
                        GitHubCopilotCodeReviewRunnerConfiguredBy::of,
                        GitHubCopilotCodeReviewRunnerConfiguredBy.CODE_REVIEW));
    }

    @Override
    public @Nullable String runnerGroupName() {
        return cursor.scalar("runnerGroupName", LeafType.STRING);
    }

    @Override
    public List<String> runnerLabels() {
        return cursor.requiredScalarList("runnerLabels", LeafType.STRING);
    }

    @Override
    public GitHubCopilotCodeReviewRunnerType runnerType() {
        return cursor.requiredScalar(
                "runnerType",
                LeafType.ofEnum(GitHubCopilotCodeReviewRunnerType::of, GitHubCopilotCodeReviewRunnerType.LABELED));
    }
}
