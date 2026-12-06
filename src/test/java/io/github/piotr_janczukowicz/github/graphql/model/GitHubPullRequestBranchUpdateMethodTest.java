package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubPullRequestBranchUpdateMethodTest
        extends AbstractClosedStringEnumTest<GitHubPullRequestBranchUpdateMethod> {

    GitHubPullRequestBranchUpdateMethodTest() {
        super(
                GitHubPullRequestBranchUpdateMethod.class,
                GitHubPullRequestBranchUpdateMethod::of,
                GitHubPullRequestBranchUpdateMethod::value,
                "unknown-value");
    }
}
