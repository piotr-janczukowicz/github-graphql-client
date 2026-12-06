package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRepositoryAffiliationTest extends AbstractClosedStringEnumTest<GitHubRepositoryAffiliation> {

    GitHubRepositoryAffiliationTest() {
        super(
                GitHubRepositoryAffiliation.class,
                GitHubRepositoryAffiliation::of,
                GitHubRepositoryAffiliation::value,
                "unknown-value");
    }
}
