package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class TeamRepositoryOrderFieldTest extends AbstractClosedStringEnumTest<TeamRepositoryOrderField> {

    TeamRepositoryOrderFieldTest() {
        super(
                TeamRepositoryOrderField.class,
                TeamRepositoryOrderField::of,
                TeamRepositoryOrderField::value,
                "unknown-value");
    }
}
