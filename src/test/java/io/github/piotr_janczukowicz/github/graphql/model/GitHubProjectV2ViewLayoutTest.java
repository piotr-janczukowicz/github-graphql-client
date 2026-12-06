package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProjectV2ViewLayoutTest extends AbstractOpenStringEnumTest<GitHubProjectV2ViewLayout> {

    GitHubProjectV2ViewLayoutTest() {
        super(
                GitHubProjectV2ViewLayout.class,
                GitHubProjectV2ViewLayout::of,
                GitHubProjectV2ViewLayout::value,
                "unknown-value",
                GitHubProjectV2ViewLayout.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitHubProjectV2ViewLayout.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
