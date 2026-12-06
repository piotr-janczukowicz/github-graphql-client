package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubEnterpriseMembershipTypeTest extends AbstractClosedStringEnumTest<GitHubEnterpriseMembershipType> {

    GitHubEnterpriseMembershipTypeTest() {
        super(
                GitHubEnterpriseMembershipType.class,
                GitHubEnterpriseMembershipType::of,
                GitHubEnterpriseMembershipType::value,
                "unknown-value");
    }
}
