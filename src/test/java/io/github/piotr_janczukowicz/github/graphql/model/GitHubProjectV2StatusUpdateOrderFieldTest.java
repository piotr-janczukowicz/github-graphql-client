package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubProjectV2StatusUpdateOrderFieldTest
        extends AbstractClosedStringEnumTest<GitHubProjectV2StatusUpdateOrderField> {

    GitHubProjectV2StatusUpdateOrderFieldTest() {
        super(
                GitHubProjectV2StatusUpdateOrderField.class,
                GitHubProjectV2StatusUpdateOrderField::of,
                GitHubProjectV2StatusUpdateOrderField::value,
                "unknown-value");
    }
}
