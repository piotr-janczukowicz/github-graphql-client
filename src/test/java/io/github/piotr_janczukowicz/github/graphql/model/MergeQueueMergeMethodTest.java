package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MergeQueueMergeMethodTest extends AbstractOpenStringEnumTest<MergeQueueMergeMethod> {

    MergeQueueMergeMethodTest() {
        super(
                MergeQueueMergeMethod.class,
                MergeQueueMergeMethod::of,
                MergeQueueMergeMethod::value,
                "unknown-value",
                MergeQueueMergeMethod.UNRECOGNIZED);
    }

    @Test
    void value_shouldRefuse_whenTheConstantIsUnrecognized() {
        final Throwable thrown = catchThrowable(MergeQueueMergeMethod.UNRECOGNIZED::value);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage("UNRECOGNIZED cannot be sent");
    }
}
