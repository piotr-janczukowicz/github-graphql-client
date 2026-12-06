package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProjectV2SingleSelectFieldOptionColorTest
        extends AbstractOpenStringEnumTest<GitHubProjectV2SingleSelectFieldOptionColor> {

    GitHubProjectV2SingleSelectFieldOptionColorTest() {
        super(
                GitHubProjectV2SingleSelectFieldOptionColor.class,
                GitHubProjectV2SingleSelectFieldOptionColor::of,
                GitHubProjectV2SingleSelectFieldOptionColor::value,
                "unknown-value",
                GitHubProjectV2SingleSelectFieldOptionColor.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitHubProjectV2SingleSelectFieldOptionColor.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
