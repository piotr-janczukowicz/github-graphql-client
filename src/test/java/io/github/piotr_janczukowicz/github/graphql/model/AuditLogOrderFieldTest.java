package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class AuditLogOrderFieldTest extends AbstractClosedStringEnumTest<AuditLogOrderField> {

    AuditLogOrderFieldTest() {
        super(AuditLogOrderField.class, AuditLogOrderField::of, AuditLogOrderField::value, "unknown-value");
    }
}
