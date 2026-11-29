package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class UserViewTypeTest extends AbstractOpenStringEnumTest<UserViewType> {

    UserViewTypeTest() {
        super(UserViewType.class, UserViewType::of, UserViewType::value, "unknown-value", UserViewType.UNRECOGNIZED);
    }
}
