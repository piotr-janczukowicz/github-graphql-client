package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class RepositoryRuleOrderFieldTest extends AbstractClosedStringEnumTest<RepositoryRuleOrderField> {

    RepositoryRuleOrderFieldTest() {
        super(
                RepositoryRuleOrderField.class,
                RepositoryRuleOrderField::of,
                RepositoryRuleOrderField::value,
                "unknown-value");
    }
}
