package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;

public interface RequiredReviewerConfigurationSelector {

    List<String> filePatterns();

    int minimumApprovals();

    String reviewerId();
}
