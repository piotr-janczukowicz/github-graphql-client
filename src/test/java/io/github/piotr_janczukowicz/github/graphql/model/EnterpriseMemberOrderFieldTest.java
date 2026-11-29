package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class EnterpriseMemberOrderFieldTest extends AbstractClosedStringEnumTest<EnterpriseMemberOrderField> {

    EnterpriseMemberOrderFieldTest() {
        super(
                EnterpriseMemberOrderField.class,
                EnterpriseMemberOrderField::of,
                EnterpriseMemberOrderField::value,
                "unknown-value");
    }
}
