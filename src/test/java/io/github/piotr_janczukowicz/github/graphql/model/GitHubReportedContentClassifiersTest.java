package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubReportedContentClassifiersTest extends AbstractClosedStringEnumTest<GitHubReportedContentClassifiers> {

    GitHubReportedContentClassifiersTest() {
        super(
                GitHubReportedContentClassifiers.class,
                GitHubReportedContentClassifiers::of,
                GitHubReportedContentClassifiers::value,
                "unknown-value");
    }
}
