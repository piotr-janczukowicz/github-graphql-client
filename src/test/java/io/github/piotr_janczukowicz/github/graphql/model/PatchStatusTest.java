package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class PatchStatusTest extends AbstractOpenStringEnumTest<PatchStatus> {

    PatchStatusTest() {
        super(PatchStatus.class, PatchStatus::of, PatchStatus::value, "unknown-value", PatchStatus.UNRECOGNIZED);
    }
}
