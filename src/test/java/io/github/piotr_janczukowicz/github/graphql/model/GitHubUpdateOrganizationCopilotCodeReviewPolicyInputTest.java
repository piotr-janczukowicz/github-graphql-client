package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateOrganizationCopilotCodeReviewPolicyInputTest {

    @Test
    void constructor_shouldRefuseNull_whenOrganizationIdIsNull() {
        final GitHubUpdateOrganizationCopilotCodeReviewPolicyInputBuilder builder =
                GitHubUpdateOrganizationCopilotCodeReviewPolicyInputBuilder.builder(
                                ModelCatalogFixtures.updateOrganizationCopilotCodeReviewPolicyInput())
                        .organizationId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("organizationId");
    }

    @Test
    void constructor_shouldRefuseNull_whenStateIsNull() {
        final GitHubUpdateOrganizationCopilotCodeReviewPolicyInputBuilder builder =
                GitHubUpdateOrganizationCopilotCodeReviewPolicyInputBuilder.builder(
                                ModelCatalogFixtures.updateOrganizationCopilotCodeReviewPolicyInput())
                        .state(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("state");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateOrganizationCopilotCodeReviewPolicyInput input =
                GitHubUpdateOrganizationCopilotCodeReviewPolicyInputBuilder.builder()
                        .organizationId("x")
                        .state(GitHubOrganizationCopilotCodeReviewPolicyState.DISABLED)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("organizationId", "x"), entry("state", "DISABLED"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateOrganizationCopilotCodeReviewPolicyInput input =
                GitHubUpdateOrganizationCopilotCodeReviewPolicyInputBuilder.builder()
                        .clientMutationId("x")
                        .organizationId("x")
                        .state(GitHubOrganizationCopilotCodeReviewPolicyState.DISABLED)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("organizationId", "x"), entry("state", "DISABLED"));
    }
}
