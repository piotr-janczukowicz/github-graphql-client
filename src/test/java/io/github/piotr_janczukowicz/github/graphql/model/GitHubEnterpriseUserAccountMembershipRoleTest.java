package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubEnterpriseUserAccountMembershipRoleTest
        extends AbstractClosedStringEnumTest<GitHubEnterpriseUserAccountMembershipRole> {

    GitHubEnterpriseUserAccountMembershipRoleTest() {
        super(
                GitHubEnterpriseUserAccountMembershipRole.class,
                GitHubEnterpriseUserAccountMembershipRole::of,
                GitHubEnterpriseUserAccountMembershipRole::value,
                "unknown-value");
    }
}
