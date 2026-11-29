package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class PullRequestTimelineItemsItemTypeTest extends AbstractClosedStringEnumTest<PullRequestTimelineItemsItemType> {

    PullRequestTimelineItemsItemTypeTest() {
        super(
                PullRequestTimelineItemsItemType.class,
                PullRequestTimelineItemsItemType::of,
                PullRequestTimelineItemsItemType::value,
                "unknown-value");
    }
}
