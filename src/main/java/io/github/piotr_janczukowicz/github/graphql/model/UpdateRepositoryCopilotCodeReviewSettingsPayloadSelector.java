package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface UpdateRepositoryCopilotCodeReviewSettingsPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R settings(Function<RepositoryCopilotCodeReviewSettingsSelector, R> selection);
}
