package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubProjectV2CustomFieldTypeTest extends AbstractClosedStringEnumTest<GitHubProjectV2CustomFieldType> {

    GitHubProjectV2CustomFieldTypeTest() {
        super(
                GitHubProjectV2CustomFieldType.class,
                GitHubProjectV2CustomFieldType::of,
                GitHubProjectV2CustomFieldType::value,
                "unknown-value");
    }
}
