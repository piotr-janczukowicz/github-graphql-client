package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class RemoveStarPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenStarrableIdIsNull() {
        final RemoveStarPayloadBuilder builder = RemoveStarPayloadBuilder.builder(
                        ModelCatalogFixtures.removeStarPayload())
                .starrableId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("starrableId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final RemoveStarPayload input =
                RemoveStarPayloadBuilder.builder().starrableId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("starrableId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final RemoveStarPayload input = RemoveStarPayloadBuilder.builder()
                .clientMutationId("x")
                .starrableId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("starrableId", "x"));
    }
}
