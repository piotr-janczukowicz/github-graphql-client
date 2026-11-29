package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class PinnedDiscussionPatternTest extends AbstractOpenStringEnumTest<PinnedDiscussionPattern> {

    PinnedDiscussionPatternTest() {
        super(
                PinnedDiscussionPattern.class,
                PinnedDiscussionPattern::of,
                PinnedDiscussionPattern::value,
                "unknown-value",
                PinnedDiscussionPattern.UNRECOGNIZED);
    }
}
