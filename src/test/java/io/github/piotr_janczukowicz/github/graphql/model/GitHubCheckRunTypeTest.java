package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCheckRunTypeTest extends AbstractClosedStringEnumTest<GitHubCheckRunType> {

    GitHubCheckRunTypeTest() {
        super(GitHubCheckRunType.class, GitHubCheckRunType::of, GitHubCheckRunType::value, "unknown-value");
    }
}
