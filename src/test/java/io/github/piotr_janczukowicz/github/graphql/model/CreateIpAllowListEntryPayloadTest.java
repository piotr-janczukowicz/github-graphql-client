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
class CreateIpAllowListEntryPayloadTest {

    private static CreateIpAllowListEntryPayloadBuilder valid() {
        return CreateIpAllowListEntryPayloadBuilder.builder(ModelCatalogFixtures.createIpAllowListEntryPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("allowListValue", valid().allowListValue(null)),
                Arguments.of("isActive", valid().isActive(null)),
                Arguments.of("ownerId", valid().ownerId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final CreateIpAllowListEntryPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final CreateIpAllowListEntryPayload input = CreateIpAllowListEntryPayloadBuilder.builder()
                .allowListValue("x")
                .isActive(true)
                .ownerId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("allowListValue", "x"), entry("isActive", true), entry("ownerId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final CreateIpAllowListEntryPayload input = CreateIpAllowListEntryPayloadBuilder.builder()
                .allowListValue("x")
                .clientMutationId("x")
                .isActive(true)
                .name("x")
                .ownerId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("allowListValue", "x"),
                        entry("clientMutationId", "x"),
                        entry("isActive", true),
                        entry("name", "x"),
                        entry("ownerId", "x"));
    }
}
