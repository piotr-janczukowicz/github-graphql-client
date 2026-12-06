package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubPatchStatusTest extends AbstractOpenStringEnumTest<GitHubPatchStatus> {

    GitHubPatchStatusTest() {
        super(
                GitHubPatchStatus.class,
                GitHubPatchStatus::of,
                GitHubPatchStatus::value,
                "unknown-value",
                GitHubPatchStatus.UNRECOGNIZED);
    }
}
