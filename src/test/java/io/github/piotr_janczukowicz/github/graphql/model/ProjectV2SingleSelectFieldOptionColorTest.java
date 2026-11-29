package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectV2SingleSelectFieldOptionColorTest
        extends AbstractOpenStringEnumTest<ProjectV2SingleSelectFieldOptionColor> {

    ProjectV2SingleSelectFieldOptionColorTest() {
        super(
                ProjectV2SingleSelectFieldOptionColor.class,
                ProjectV2SingleSelectFieldOptionColor::of,
                ProjectV2SingleSelectFieldOptionColor::value,
                "unknown-value",
                ProjectV2SingleSelectFieldOptionColor.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(ProjectV2SingleSelectFieldOptionColor.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
