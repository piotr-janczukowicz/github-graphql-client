package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class CollaboratorAffiliationTest extends AbstractClosedStringEnumTest<CollaboratorAffiliation> {

    CollaboratorAffiliationTest() {
        super(
                CollaboratorAffiliation.class,
                CollaboratorAffiliation::of,
                CollaboratorAffiliation::value,
                "unknown-value");
    }
}
