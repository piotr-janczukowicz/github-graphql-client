package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class DefaultRepositoryPermissionFieldTest extends AbstractClosedStringEnumTest<DefaultRepositoryPermissionField> {

    DefaultRepositoryPermissionFieldTest() {
        super(
                DefaultRepositoryPermissionField.class,
                DefaultRepositoryPermissionField::of,
                DefaultRepositoryPermissionField::value,
                "unknown-value");
    }
}
