package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class DiscussionPollOptionOrderFieldTest extends AbstractClosedStringEnumTest<DiscussionPollOptionOrderField> {

    DiscussionPollOptionOrderFieldTest() {
        super(
                DiscussionPollOptionOrderField.class,
                DiscussionPollOptionOrderField::of,
                DiscussionPollOptionOrderField::value,
                "unknown-value");
    }
}
