package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class ContributionLevelTest extends AbstractOpenStringEnumTest<ContributionLevel> {

    ContributionLevelTest() {
        super(
                ContributionLevel.class,
                ContributionLevel::of,
                ContributionLevel::value,
                "unknown-value",
                ContributionLevel.UNRECOGNIZED);
    }
}
