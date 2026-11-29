package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class RepositoryLockReasonTest extends AbstractOpenStringEnumTest<RepositoryLockReason> {

    RepositoryLockReasonTest() {
        super(
                RepositoryLockReason.class,
                RepositoryLockReason::of,
                RepositoryLockReason::value,
                "unknown-value",
                RepositoryLockReason.UNRECOGNIZED);
    }
}
