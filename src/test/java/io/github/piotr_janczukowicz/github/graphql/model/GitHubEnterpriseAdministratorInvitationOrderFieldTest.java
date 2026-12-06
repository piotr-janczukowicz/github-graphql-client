package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubEnterpriseAdministratorInvitationOrderFieldTest
        extends AbstractClosedStringEnumTest<GitHubEnterpriseAdministratorInvitationOrderField> {

    GitHubEnterpriseAdministratorInvitationOrderFieldTest() {
        super(
                GitHubEnterpriseAdministratorInvitationOrderField.class,
                GitHubEnterpriseAdministratorInvitationOrderField::of,
                GitHubEnterpriseAdministratorInvitationOrderField::value,
                "unknown-value");
    }
}
