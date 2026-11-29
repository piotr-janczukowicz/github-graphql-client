package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SamlDigestAlgorithmTest extends AbstractOpenStringEnumTest<SamlDigestAlgorithm> {

    SamlDigestAlgorithmTest() {
        super(
                SamlDigestAlgorithm.class,
                SamlDigestAlgorithm::of,
                SamlDigestAlgorithm::value,
                "unknown-value",
                SamlDigestAlgorithm.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(SamlDigestAlgorithm.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
