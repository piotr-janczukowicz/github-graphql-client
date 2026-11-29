package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class MergeCommitTitleTest extends AbstractOpenStringEnumTest<MergeCommitTitle> {

    MergeCommitTitleTest() {
        super(
                MergeCommitTitle.class,
                MergeCommitTitle::of,
                MergeCommitTitle::value,
                "unknown-value",
                MergeCommitTitle.UNRECOGNIZED);
    }
}
