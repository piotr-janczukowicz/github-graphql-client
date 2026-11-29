package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectV2StatusUpdateStatusTest extends AbstractOpenStringEnumTest<ProjectV2StatusUpdateStatus> {

    ProjectV2StatusUpdateStatusTest() {
        super(
                ProjectV2StatusUpdateStatus.class,
                ProjectV2StatusUpdateStatus::of,
                ProjectV2StatusUpdateStatus::value,
                "unknown-value",
                ProjectV2StatusUpdateStatus.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(ProjectV2StatusUpdateStatus.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
