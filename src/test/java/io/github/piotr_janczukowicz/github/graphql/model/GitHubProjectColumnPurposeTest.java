package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubProjectColumnPurposeTest extends AbstractOpenStringEnumTest<GitHubProjectColumnPurpose> {

    GitHubProjectColumnPurposeTest() {
        super(
                GitHubProjectColumnPurpose.class,
                GitHubProjectColumnPurpose::of,
                GitHubProjectColumnPurpose::value,
                "unknown-value",
                GitHubProjectColumnPurpose.UNRECOGNIZED);
    }
}
