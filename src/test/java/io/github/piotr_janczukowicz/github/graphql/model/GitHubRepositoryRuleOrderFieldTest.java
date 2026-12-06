package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRepositoryRuleOrderFieldTest extends AbstractClosedStringEnumTest<GitHubRepositoryRuleOrderField> {

    GitHubRepositoryRuleOrderFieldTest() {
        super(
                GitHubRepositoryRuleOrderField.class,
                GitHubRepositoryRuleOrderField::of,
                GitHubRepositoryRuleOrderField::value,
                "unknown-value");
    }
}
