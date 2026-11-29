package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class RepositoryContributionTypeTest extends AbstractClosedStringEnumTest<RepositoryContributionType> {

    RepositoryContributionTypeTest() {
        super(
                RepositoryContributionType.class,
                RepositoryContributionType::of,
                RepositoryContributionType::value,
                "unknown-value");
    }
}
