package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubEnterpriseMemberInvitationOrderFieldTest
        extends AbstractClosedStringEnumTest<GitHubEnterpriseMemberInvitationOrderField> {

    GitHubEnterpriseMemberInvitationOrderFieldTest() {
        super(
                GitHubEnterpriseMemberInvitationOrderField.class,
                GitHubEnterpriseMemberInvitationOrderField::of,
                GitHubEnterpriseMemberInvitationOrderField::value,
                "unknown-value");
    }
}
