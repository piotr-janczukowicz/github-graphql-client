package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubProjectV2ItemFieldMilestoneValueSelector {

    <R extends @Nullable Object> R field(Function<GitHubProjectV2FieldConfigurationSelector, R> selection);

    <R extends @Nullable Object> @Nullable R milestone(Function<GitHubMilestoneSelector, R> selection);
}
