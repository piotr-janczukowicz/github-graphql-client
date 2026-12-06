package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProjectV2StatusUpdateStatusTest extends AbstractOpenStringEnumTest<GitHubProjectV2StatusUpdateStatus> {

    GitHubProjectV2StatusUpdateStatusTest() {
        super(
                GitHubProjectV2StatusUpdateStatus.class,
                GitHubProjectV2StatusUpdateStatus::of,
                GitHubProjectV2StatusUpdateStatus::value,
                "unknown-value",
                GitHubProjectV2StatusUpdateStatus.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitHubProjectV2StatusUpdateStatus.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
