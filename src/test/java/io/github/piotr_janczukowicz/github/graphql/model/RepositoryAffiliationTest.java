package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class RepositoryAffiliationTest extends AbstractClosedStringEnumTest<RepositoryAffiliation> {

    RepositoryAffiliationTest() {
        super(RepositoryAffiliation.class, RepositoryAffiliation::of, RepositoryAffiliation::value, "unknown-value");
    }
}
