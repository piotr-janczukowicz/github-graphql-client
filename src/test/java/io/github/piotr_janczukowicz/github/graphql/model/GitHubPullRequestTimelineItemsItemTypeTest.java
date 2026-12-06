package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubPullRequestTimelineItemsItemTypeTest
        extends AbstractClosedStringEnumTest<GitHubPullRequestTimelineItemsItemType> {

    GitHubPullRequestTimelineItemsItemTypeTest() {
        super(
                GitHubPullRequestTimelineItemsItemType.class,
                GitHubPullRequestTimelineItemsItemType::of,
                GitHubPullRequestTimelineItemsItemType::value,
                "unknown-value");
    }
}
