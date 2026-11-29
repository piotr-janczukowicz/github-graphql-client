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
class CreateAttributionInvitationPayloadTest {

    private static CreateAttributionInvitationPayloadBuilder valid() {
        return CreateAttributionInvitationPayloadBuilder.builder(
                ModelCatalogFixtures.createAttributionInvitationPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("ownerId", valid().ownerId(null)),
                Arguments.of("sourceId", valid().sourceId(null)),
                Arguments.of("targetId", valid().targetId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final CreateAttributionInvitationPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final CreateAttributionInvitationPayload input = CreateAttributionInvitationPayloadBuilder.builder()
                .ownerId("x")
                .sourceId("x")
                .targetId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("ownerId", "x"), entry("sourceId", "x"), entry("targetId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final CreateAttributionInvitationPayload input = CreateAttributionInvitationPayloadBuilder.builder()
                .clientMutationId("x")
                .ownerId("x")
                .sourceId("x")
                .targetId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("ownerId", "x"),
                        entry("sourceId", "x"),
                        entry("targetId", "x"));
    }
}
