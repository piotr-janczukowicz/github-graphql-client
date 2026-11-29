package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class RepositoryInteractionLimitExpiryTest extends AbstractClosedStringEnumTest<RepositoryInteractionLimitExpiry> {

    RepositoryInteractionLimitExpiryTest() {
        super(
                RepositoryInteractionLimitExpiry.class,
                RepositoryInteractionLimitExpiry::of,
                RepositoryInteractionLimitExpiry::value,
                "unknown-value");
    }
}
