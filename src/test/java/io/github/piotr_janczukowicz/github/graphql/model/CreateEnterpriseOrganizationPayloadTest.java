package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class CreateEnterpriseOrganizationPayloadTest {

    private static CreateEnterpriseOrganizationPayloadBuilder valid() {
        return CreateEnterpriseOrganizationPayloadBuilder.builder(
                ModelCatalogFixtures.createEnterpriseOrganizationPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("adminLogins", valid().adminLogins(null)),
                Arguments.of("billingEmail", valid().billingEmail(null)),
                Arguments.of("enterpriseId", valid().enterpriseId(null)),
                Arguments.of("login", valid().login(null)),
                Arguments.of("profileName", valid().profileName(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final CreateEnterpriseOrganizationPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final CreateEnterpriseOrganizationPayload input = CreateEnterpriseOrganizationPayloadBuilder.builder()
                .adminLogins(List.of("x"))
                .billingEmail("x")
                .enterpriseId("x")
                .login("x")
                .profileName("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("adminLogins", List.of("x")),
                        entry("billingEmail", "x"),
                        entry("enterpriseId", "x"),
                        entry("login", "x"),
                        entry("profileName", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final CreateEnterpriseOrganizationPayload input = CreateEnterpriseOrganizationPayloadBuilder.builder()
                .adminLogins(List.of("x"))
                .billingEmail("x")
                .clientMutationId("x")
                .enterpriseId("x")
                .login("x")
                .profileName("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("adminLogins", List.of("x")),
                        entry("billingEmail", "x"),
                        entry("clientMutationId", "x"),
                        entry("enterpriseId", "x"),
                        entry("login", "x"),
                        entry("profileName", "x"));
    }
}
