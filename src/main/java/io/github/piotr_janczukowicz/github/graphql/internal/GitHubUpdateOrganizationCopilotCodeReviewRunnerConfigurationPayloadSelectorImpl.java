package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationCopilotCodeReviewRunnerConfigurationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationPayloadSelectorImpl
        implements GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationPayloadSelector {

    private final Cursor cursor;

    GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R runnerConfiguration(
            final Function<GitHubOrganizationCopilotCodeReviewRunnerConfigurationSelector, R> selection) {
        return cursor.object(
                "runnerConfiguration",
                child ->
                        selection.apply(new GitHubOrganizationCopilotCodeReviewRunnerConfigurationSelectorImpl(child)));
    }
}
