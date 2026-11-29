package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class EnterpriseMemberInvitationOrderFieldTest
        extends AbstractClosedStringEnumTest<EnterpriseMemberInvitationOrderField> {

    EnterpriseMemberInvitationOrderFieldTest() {
        super(
                EnterpriseMemberInvitationOrderField.class,
                EnterpriseMemberInvitationOrderField::of,
                EnterpriseMemberInvitationOrderField::value,
                "unknown-value");
    }
}
