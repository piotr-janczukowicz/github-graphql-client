package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class ProjectTemplateTest extends AbstractClosedStringEnumTest<ProjectTemplate> {

    ProjectTemplateTest() {
        super(ProjectTemplate.class, ProjectTemplate::of, ProjectTemplate::value, "unknown-value");
    }
}
