package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCommitContributionOrderFieldTest extends AbstractClosedStringEnumTest<GitHubCommitContributionOrderField> {

    GitHubCommitContributionOrderFieldTest() {
        super(
                GitHubCommitContributionOrderField.class,
                GitHubCommitContributionOrderField::of,
                GitHubCommitContributionOrderField::value,
                "unknown-value");
    }
}
