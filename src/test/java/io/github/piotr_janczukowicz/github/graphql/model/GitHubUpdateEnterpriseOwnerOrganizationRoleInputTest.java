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
class GitHubUpdateEnterpriseOwnerOrganizationRoleInputTest {

    private static GitHubUpdateEnterpriseOwnerOrganizationRoleInputBuilder valid() {
        return GitHubUpdateEnterpriseOwnerOrganizationRoleInputBuilder.builder(
                ModelCatalogFixtures.updateEnterpriseOwnerOrganizationRoleInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("enterpriseId", valid().enterpriseId(null)),
                Arguments.of("organizationId", valid().organizationId(null)),
                Arguments.of("organizationRole", valid().organizationRole(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubUpdateEnterpriseOwnerOrganizationRoleInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateEnterpriseOwnerOrganizationRoleInput input =
                GitHubUpdateEnterpriseOwnerOrganizationRoleInputBuilder.builder()
                        .enterpriseId("x")
                        .organizationId("x")
                        .organizationRole(GitHubRoleInOrganization.DIRECT_MEMBER)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("enterpriseId", "x"),
                        entry("organizationId", "x"),
                        entry("organizationRole", "DIRECT_MEMBER"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateEnterpriseOwnerOrganizationRoleInput input =
                GitHubUpdateEnterpriseOwnerOrganizationRoleInputBuilder.builder()
                        .clientMutationId("x")
                        .enterpriseId("x")
                        .organizationId("x")
                        .organizationRole(GitHubRoleInOrganization.DIRECT_MEMBER)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("enterpriseId", "x"),
                        entry("organizationId", "x"),
                        entry("organizationRole", "DIRECT_MEMBER"));
    }
}
