package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class PullRequestBranchUpdateMethodTest extends AbstractClosedStringEnumTest<PullRequestBranchUpdateMethod> {

    PullRequestBranchUpdateMethodTest() {
        super(
                PullRequestBranchUpdateMethod.class,
                PullRequestBranchUpdateMethod::of,
                PullRequestBranchUpdateMethod::value,
                "unknown-value");
    }
}
