package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;

public interface GitHubRequiredReviewerConfigurationSelector {

    List<String> filePatterns();

    int minimumApprovals();

    String reviewerId();
}
