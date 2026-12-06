package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubProjectV2ItemTypeTest extends AbstractOpenStringEnumTest<GitHubProjectV2ItemType> {

    GitHubProjectV2ItemTypeTest() {
        super(
                GitHubProjectV2ItemType.class,
                GitHubProjectV2ItemType::of,
                GitHubProjectV2ItemType::value,
                "unknown-value",
                GitHubProjectV2ItemType.UNRECOGNIZED);
    }
}
