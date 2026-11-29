package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class OrgEnterpriseOwnerOrderFieldTest extends AbstractClosedStringEnumTest<OrgEnterpriseOwnerOrderField> {

    OrgEnterpriseOwnerOrderFieldTest() {
        super(
                OrgEnterpriseOwnerOrderField.class,
                OrgEnterpriseOwnerOrderField::of,
                OrgEnterpriseOwnerOrderField::value,
                "unknown-value");
    }
}
