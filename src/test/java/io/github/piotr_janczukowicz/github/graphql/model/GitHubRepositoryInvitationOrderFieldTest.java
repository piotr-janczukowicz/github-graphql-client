package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRepositoryInvitationOrderFieldTest
        extends AbstractClosedStringEnumTest<GitHubRepositoryInvitationOrderField> {

    GitHubRepositoryInvitationOrderFieldTest() {
        super(
                GitHubRepositoryInvitationOrderField.class,
                GitHubRepositoryInvitationOrderField::of,
                GitHubRepositoryInvitationOrderField::value,
                "unknown-value");
    }
}
