package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class RepositoryInvitationOrderFieldTest extends AbstractClosedStringEnumTest<RepositoryInvitationOrderField> {

    RepositoryInvitationOrderFieldTest() {
        super(
                RepositoryInvitationOrderField.class,
                RepositoryInvitationOrderField::of,
                RepositoryInvitationOrderField::value,
                "unknown-value");
    }
}
