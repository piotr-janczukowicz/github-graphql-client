package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSamlDigestAlgorithmTest extends AbstractOpenStringEnumTest<GitHubSamlDigestAlgorithm> {

    GitHubSamlDigestAlgorithmTest() {
        super(
                GitHubSamlDigestAlgorithm.class,
                GitHubSamlDigestAlgorithm::of,
                GitHubSamlDigestAlgorithm::value,
                "unknown-value",
                GitHubSamlDigestAlgorithm.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(GitHubSamlDigestAlgorithm.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
