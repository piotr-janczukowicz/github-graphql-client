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
class CreateProjectV2ViewPayloadTest {

    private static CreateProjectV2ViewPayloadBuilder valid() {
        return CreateProjectV2ViewPayloadBuilder.builder(ModelCatalogFixtures.createProjectV2ViewPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("layout", valid().layout(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("projectId", valid().projectId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final CreateProjectV2ViewPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final CreateProjectV2ViewPayload input = CreateProjectV2ViewPayloadBuilder.builder()
                .layout(ProjectV2ViewLayout.BOARD_LAYOUT)
                .name("x")
                .projectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("layout", "BOARD_LAYOUT"), entry("name", "x"), entry("projectId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final CreateProjectV2ViewPayload input = CreateProjectV2ViewPayloadBuilder.builder()
                .clientMutationId("x")
                .configuration(ProjectV2ViewConfigurationInputBuilder.builder().build())
                .layout(ProjectV2ViewLayout.BOARD_LAYOUT)
                .name("x")
                .projectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("configuration", Map.ofEntries()),
                        entry("layout", "BOARD_LAYOUT"),
                        entry("name", "x"),
                        entry("projectId", "x"));
    }
}
