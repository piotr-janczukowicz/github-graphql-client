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
class UpdateProjectV2ItemFieldValuePayloadTest {

    private static UpdateProjectV2ItemFieldValuePayloadBuilder valid() {
        return UpdateProjectV2ItemFieldValuePayloadBuilder.builder(
                ModelCatalogFixtures.updateProjectV2ItemFieldValuePayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("fieldId", valid().fieldId(null)),
                Arguments.of("itemId", valid().itemId(null)),
                Arguments.of("projectId", valid().projectId(null)),
                Arguments.of("value", valid().value(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final UpdateProjectV2ItemFieldValuePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final UpdateProjectV2ItemFieldValuePayload input = UpdateProjectV2ItemFieldValuePayloadBuilder.builder()
                .fieldId("x")
                .itemId("x")
                .projectId("x")
                .value(ProjectV2FieldValueBuilder.builder().build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("fieldId", "x"),
                        entry("itemId", "x"),
                        entry("projectId", "x"),
                        entry("value", Map.ofEntries()));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final UpdateProjectV2ItemFieldValuePayload input = UpdateProjectV2ItemFieldValuePayloadBuilder.builder()
                .clientMutationId("x")
                .fieldId("x")
                .itemId("x")
                .projectId("x")
                .value(ProjectV2FieldValueBuilder.builder().build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("fieldId", "x"),
                        entry("itemId", "x"),
                        entry("projectId", "x"),
                        entry("value", Map.ofEntries()));
    }
}
