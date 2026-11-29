package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class PinnedDiscussionGradientTest extends AbstractOpenStringEnumTest<PinnedDiscussionGradient> {

    PinnedDiscussionGradientTest() {
        super(
                PinnedDiscussionGradient.class,
                PinnedDiscussionGradient::of,
                PinnedDiscussionGradient::value,
                "unknown-value",
                PinnedDiscussionGradient.UNRECOGNIZED);
    }
}
