package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class IssueTimelineItemsItemTypeTest extends AbstractClosedStringEnumTest<IssueTimelineItemsItemType> {

    IssueTimelineItemsItemTypeTest() {
        super(
                IssueTimelineItemsItemType.class,
                IssueTimelineItemsItemType::of,
                IssueTimelineItemsItemType::value,
                "unknown-value");
    }
}
