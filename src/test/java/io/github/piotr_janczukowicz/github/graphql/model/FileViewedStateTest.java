package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class FileViewedStateTest extends AbstractOpenStringEnumTest<FileViewedState> {

    FileViewedStateTest() {
        super(
                FileViewedState.class,
                FileViewedState::of,
                FileViewedState::value,
                "unknown-value",
                FileViewedState.UNRECOGNIZED);
    }
}
