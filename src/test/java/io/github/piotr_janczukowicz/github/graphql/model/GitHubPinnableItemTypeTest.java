package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubPinnableItemTypeTest extends AbstractClosedStringEnumTest<GitHubPinnableItemType> {

    GitHubPinnableItemTypeTest() {
        super(GitHubPinnableItemType.class, GitHubPinnableItemType::of, GitHubPinnableItemType::value, "unknown-value");
    }
}
