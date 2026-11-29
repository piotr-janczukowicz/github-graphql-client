package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepositoryInteractionLimitTest extends AbstractOpenStringEnumTest<RepositoryInteractionLimit> {

    RepositoryInteractionLimitTest() {
        super(
                RepositoryInteractionLimit.class,
                RepositoryInteractionLimit::of,
                RepositoryInteractionLimit::value,
                "unknown-value",
                RepositoryInteractionLimit.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(RepositoryInteractionLimit.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
