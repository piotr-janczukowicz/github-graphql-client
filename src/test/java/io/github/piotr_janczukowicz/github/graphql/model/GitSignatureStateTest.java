package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitSignatureStateTest extends AbstractOpenStringEnumTest<GitSignatureState> {

    GitSignatureStateTest() {
        super(
                GitSignatureState.class,
                GitSignatureState::of,
                GitSignatureState::value,
                "unknown-value",
                GitSignatureState.UNRECOGNIZED);
    }
}
