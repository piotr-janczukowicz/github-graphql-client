package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubProjectV2FieldTypeTest extends AbstractOpenStringEnumTest<GitHubProjectV2FieldType> {

    GitHubProjectV2FieldTypeTest() {
        super(
                GitHubProjectV2FieldType.class,
                GitHubProjectV2FieldType::of,
                GitHubProjectV2FieldType::value,
                "unknown-value",
                GitHubProjectV2FieldType.UNRECOGNIZED);
    }
}
