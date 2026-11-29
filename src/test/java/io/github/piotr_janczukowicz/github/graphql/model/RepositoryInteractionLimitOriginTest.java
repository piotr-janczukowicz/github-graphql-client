package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class RepositoryInteractionLimitOriginTest extends AbstractOpenStringEnumTest<RepositoryInteractionLimitOrigin> {

    RepositoryInteractionLimitOriginTest() {
        super(
                RepositoryInteractionLimitOrigin.class,
                RepositoryInteractionLimitOrigin::of,
                RepositoryInteractionLimitOrigin::value,
                "unknown-value",
                RepositoryInteractionLimitOrigin.UNRECOGNIZED);
    }
}
