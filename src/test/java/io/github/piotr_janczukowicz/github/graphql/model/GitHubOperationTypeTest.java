package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOperationTypeTest extends AbstractOpenStringEnumTest<GitHubOperationType> {

    GitHubOperationTypeTest() {
        super(
                GitHubOperationType.class,
                GitHubOperationType::of,
                GitHubOperationType::value,
                "unknown-value",
                GitHubOperationType.UNRECOGNIZED);
    }
}
