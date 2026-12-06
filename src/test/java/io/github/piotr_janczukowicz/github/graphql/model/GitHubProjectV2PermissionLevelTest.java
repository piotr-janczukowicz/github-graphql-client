package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubProjectV2PermissionLevelTest extends AbstractClosedStringEnumTest<GitHubProjectV2PermissionLevel> {

    GitHubProjectV2PermissionLevelTest() {
        super(
                GitHubProjectV2PermissionLevel.class,
                GitHubProjectV2PermissionLevel::of,
                GitHubProjectV2PermissionLevel::value,
                "unknown-value");
    }
}
