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
class CreateIssueTypePayloadTest {

    private static CreateIssueTypePayloadBuilder valid() {
        return CreateIssueTypePayloadBuilder.builder(ModelCatalogFixtures.createIssueTypePayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("isEnabled", valid().isEnabled(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("ownerId", valid().ownerId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final CreateIssueTypePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final CreateIssueTypePayload input = CreateIssueTypePayloadBuilder.builder()
                .isEnabled(true)
                .name("x")
                .ownerId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("isEnabled", true), entry("name", "x"), entry("ownerId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final CreateIssueTypePayload input = CreateIssueTypePayloadBuilder.builder()
                .clientMutationId("x")
                .color(IssueTypeColor.BLUE)
                .description("x")
                .isEnabled(true)
                .name("x")
                .ownerId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("color", "BLUE"),
                        entry("description", "x"),
                        entry("isEnabled", true),
                        entry("name", "x"),
                        entry("ownerId", "x"));
    }
}
