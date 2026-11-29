package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class ProjectColumnPurposeTest extends AbstractOpenStringEnumTest<ProjectColumnPurpose> {

    ProjectColumnPurposeTest() {
        super(
                ProjectColumnPurpose.class,
                ProjectColumnPurpose::of,
                ProjectColumnPurpose::value,
                "unknown-value",
                ProjectColumnPurpose.UNRECOGNIZED);
    }
}
