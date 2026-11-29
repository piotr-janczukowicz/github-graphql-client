package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class SquashMergeCommitTitleTest extends AbstractOpenStringEnumTest<SquashMergeCommitTitle> {

    SquashMergeCommitTitleTest() {
        super(
                SquashMergeCommitTitle.class,
                SquashMergeCommitTitle::of,
                SquashMergeCommitTitle::value,
                "unknown-value",
                SquashMergeCommitTitle.UNRECOGNIZED);
    }
}
