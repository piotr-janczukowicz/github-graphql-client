package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateEnterpriseCopilotCodeReviewPolicyInputTest {

    @Test
    void constructor_shouldRefuseNull_whenEnterpriseIdIsNull() {
        final GitHubUpdateEnterpriseCopilotCodeReviewPolicyInputBuilder builder =
                GitHubUpdateEnterpriseCopilotCodeReviewPolicyInputBuilder.builder(
                                ModelCatalogFixtures.updateEnterpriseCopilotCodeReviewPolicyInput())
                        .enterpriseId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enterpriseId");
    }

    @Test
    void constructor_shouldRefuseNull_whenPolicyStateIsNull() {
        final GitHubUpdateEnterpriseCopilotCodeReviewPolicyInputBuilder builder =
                GitHubUpdateEnterpriseCopilotCodeReviewPolicyInputBuilder.builder(
                                ModelCatalogFixtures.updateEnterpriseCopilotCodeReviewPolicyInput())
                        .policyState(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("policyState");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateEnterpriseCopilotCodeReviewPolicyInput input =
                GitHubUpdateEnterpriseCopilotCodeReviewPolicyInputBuilder.builder()
                        .enterpriseId("x")
                        .policyState(GitHubEnterpriseCopilotCodeReviewPolicyState.CONFIGURED_BY_ORGANIZATION_ADMINS)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("enterpriseId", "x"), entry("policyState", "CONFIGURED_BY_ORGANIZATION_ADMINS"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateEnterpriseCopilotCodeReviewPolicyInput input =
                GitHubUpdateEnterpriseCopilotCodeReviewPolicyInputBuilder.builder()
                        .clientMutationId("x")
                        .enterpriseId("x")
                        .policyState(GitHubEnterpriseCopilotCodeReviewPolicyState.CONFIGURED_BY_ORGANIZATION_ADMINS)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("enterpriseId", "x"),
                        entry("policyState", "CONFIGURED_BY_ORGANIZATION_ADMINS"));
    }
}
