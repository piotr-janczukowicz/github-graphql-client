package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class UserStatusOrderFieldTest extends AbstractClosedStringEnumTest<UserStatusOrderField> {

    UserStatusOrderFieldTest() {
        super(UserStatusOrderField.class, UserStatusOrderField::of, UserStatusOrderField::value, "unknown-value");
    }
}
