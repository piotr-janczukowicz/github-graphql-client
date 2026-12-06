package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubDependencyGraphEcosystemTest extends AbstractClosedStringEnumTest<GitHubDependencyGraphEcosystem> {

    GitHubDependencyGraphEcosystemTest() {
        super(
                GitHubDependencyGraphEcosystem.class,
                GitHubDependencyGraphEcosystem::of,
                GitHubDependencyGraphEcosystem::value,
                "unknown-value");
    }
}
