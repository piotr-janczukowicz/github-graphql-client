package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubDeploymentProtectionRuleSelector {

    @Nullable Integer databaseId();

    @Nullable Boolean preventSelfReview();

    <R extends @Nullable Object> Connection<R> reviewers(
            Paging paging, Function<GitHubDeploymentReviewerSelector, R> selection);

    int timeout();

    GitHubDeploymentProtectionRuleType type();
}
