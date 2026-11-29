package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class ClearProjectV2ItemFieldValuePayloadTest {

    private static ClearProjectV2ItemFieldValuePayloadBuilder valid() {
        return ClearProjectV2ItemFieldValuePayloadBuilder.builder(
                ModelCatalogFixtures.clearProjectV2ItemFieldValuePayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("fieldId", valid().fieldId(null)),
                Arguments.of("itemId", valid().itemId(null)),
                Arguments.of("projectId", valid().projectId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final ClearProjectV2ItemFieldValuePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final ClearProjectV2ItemFieldValuePayload input = ClearProjectV2ItemFieldValuePayloadBuilder.builder()
                .fieldId("x")
                .itemId("x")
                .projectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("fieldId", "x"), entry("itemId", "x"), entry("projectId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final ClearProjectV2ItemFieldValuePayload input = ClearProjectV2ItemFieldValuePayloadBuilder.builder()
                .clientMutationId("x")
                .fieldId("x")
                .itemId("x")
                .projectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("fieldId", "x"),
                        entry("itemId", "x"),
                        entry("projectId", "x"));
    }
}
