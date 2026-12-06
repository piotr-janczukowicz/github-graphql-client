package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubMilestoneOrderFieldTest extends AbstractClosedStringEnumTest<GitHubMilestoneOrderField> {

    GitHubMilestoneOrderFieldTest() {
        super(
                GitHubMilestoneOrderField.class,
                GitHubMilestoneOrderField::of,
                GitHubMilestoneOrderField::value,
                "unknown-value");
    }
}
