package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubEnterpriseMemberOrderFieldTest extends AbstractClosedStringEnumTest<GitHubEnterpriseMemberOrderField> {

    GitHubEnterpriseMemberOrderFieldTest() {
        super(
                GitHubEnterpriseMemberOrderField.class,
                GitHubEnterpriseMemberOrderField::of,
                GitHubEnterpriseMemberOrderField::value,
                "unknown-value");
    }
}
