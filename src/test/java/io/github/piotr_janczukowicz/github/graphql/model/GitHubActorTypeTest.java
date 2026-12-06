package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubActorTypeTest extends AbstractClosedStringEnumTest<GitHubActorType> {

    GitHubActorTypeTest() {
        super(GitHubActorType.class, GitHubActorType::of, GitHubActorType::value, "unknown-value");
    }
}
