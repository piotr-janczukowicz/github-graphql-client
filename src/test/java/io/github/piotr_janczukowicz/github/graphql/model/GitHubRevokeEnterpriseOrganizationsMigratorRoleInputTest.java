package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRevokeEnterpriseOrganizationsMigratorRoleInputTest {

    @Test
    void constructor_shouldRefuseNull_whenEnterpriseIdIsNull() {
        final GitHubRevokeEnterpriseOrganizationsMigratorRoleInputBuilder builder =
                GitHubRevokeEnterpriseOrganizationsMigratorRoleInputBuilder.builder(
                                ModelCatalogFixtures.revokeEnterpriseOrganizationsMigratorRoleInput())
                        .enterpriseId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enterpriseId");
    }

    @Test
    void constructor_shouldRefuseNull_whenLoginIsNull() {
        final GitHubRevokeEnterpriseOrganizationsMigratorRoleInputBuilder builder =
                GitHubRevokeEnterpriseOrganizationsMigratorRoleInputBuilder.builder(
                                ModelCatalogFixtures.revokeEnterpriseOrganizationsMigratorRoleInput())
                        .login(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("login");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubRevokeEnterpriseOrganizationsMigratorRoleInput input =
                GitHubRevokeEnterpriseOrganizationsMigratorRoleInputBuilder.builder()
                        .enterpriseId("x")
                        .login("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("enterpriseId", "x"), entry("login", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubRevokeEnterpriseOrganizationsMigratorRoleInput input =
                GitHubRevokeEnterpriseOrganizationsMigratorRoleInputBuilder.builder()
                        .clientMutationId("x")
                        .enterpriseId("x")
                        .login("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("enterpriseId", "x"), entry("login", "x"));
    }
}
