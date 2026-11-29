package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class CommentCannotUpdateReasonTest extends AbstractOpenStringEnumTest<CommentCannotUpdateReason> {

    CommentCannotUpdateReasonTest() {
        super(
                CommentCannotUpdateReason.class,
                CommentCannotUpdateReason::of,
                CommentCannotUpdateReason::value,
                "unknown-value",
                CommentCannotUpdateReason.UNRECOGNIZED);
    }
}
