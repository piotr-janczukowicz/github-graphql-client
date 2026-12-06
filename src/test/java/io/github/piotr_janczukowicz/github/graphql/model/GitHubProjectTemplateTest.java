package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubProjectTemplateTest extends AbstractClosedStringEnumTest<GitHubProjectTemplate> {

    GitHubProjectTemplateTest() {
        super(GitHubProjectTemplate.class, GitHubProjectTemplate::of, GitHubProjectTemplate::value, "unknown-value");
    }
}
