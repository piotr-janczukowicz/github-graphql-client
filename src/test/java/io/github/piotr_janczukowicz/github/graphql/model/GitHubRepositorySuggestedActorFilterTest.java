package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRepositorySuggestedActorFilterTest
        extends AbstractClosedStringEnumTest<GitHubRepositorySuggestedActorFilter> {

    GitHubRepositorySuggestedActorFilterTest() {
        super(
                GitHubRepositorySuggestedActorFilter.class,
                GitHubRepositorySuggestedActorFilter::of,
                GitHubRepositorySuggestedActorFilter::value,
                "unknown-value");
    }
}
