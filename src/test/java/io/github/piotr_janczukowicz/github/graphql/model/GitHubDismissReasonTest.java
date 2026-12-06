package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubDismissReasonTest extends AbstractClosedStringEnumTest<GitHubDismissReason> {

    GitHubDismissReasonTest() {
        super(GitHubDismissReason.class, GitHubDismissReason::of, GitHubDismissReason::value, "unknown-value");
    }
}
