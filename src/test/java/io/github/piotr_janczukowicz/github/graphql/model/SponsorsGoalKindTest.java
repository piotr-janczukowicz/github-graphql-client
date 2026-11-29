package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class SponsorsGoalKindTest extends AbstractOpenStringEnumTest<SponsorsGoalKind> {

    SponsorsGoalKindTest() {
        super(
                SponsorsGoalKind.class,
                SponsorsGoalKind::of,
                SponsorsGoalKind::value,
                "unknown-value",
                SponsorsGoalKind.UNRECOGNIZED);
    }
}
