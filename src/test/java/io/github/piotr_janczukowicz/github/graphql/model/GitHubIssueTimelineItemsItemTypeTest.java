package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubIssueTimelineItemsItemTypeTest extends AbstractClosedStringEnumTest<GitHubIssueTimelineItemsItemType> {

    GitHubIssueTimelineItemsItemTypeTest() {
        super(
                GitHubIssueTimelineItemsItemType.class,
                GitHubIssueTimelineItemsItemType::of,
                GitHubIssueTimelineItemsItemType::value,
                "unknown-value");
    }
}
