package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubInviteEnterpriseAdminInputTest {

    @Test
    void constructor_shouldRefuseNull_whenEnterpriseIdIsNull() {
        final GitHubInviteEnterpriseAdminInputBuilder builder = GitHubInviteEnterpriseAdminInputBuilder.builder(
                        ModelCatalogFixtures.inviteEnterpriseAdminInput())
                .enterpriseId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enterpriseId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubInviteEnterpriseAdminInput input = GitHubInviteEnterpriseAdminInputBuilder.builder()
                .enterpriseId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("enterpriseId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubInviteEnterpriseAdminInput input = GitHubInviteEnterpriseAdminInputBuilder.builder()
                .clientMutationId("x")
                .email("x")
                .enterpriseId("x")
                .invitee("x")
                .role(GitHubEnterpriseAdministratorRole.BILLING_MANAGER)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("email", "x"),
                        entry("enterpriseId", "x"),
                        entry("invitee", "x"),
                        entry("role", "BILLING_MANAGER"));
    }
}
