package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInputTest {

    @Test
    void constructor_shouldRefuseNull_whenOrganizationIdIsNull() {
        final GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInputBuilder builder =
                GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInputBuilder.builder(
                                ModelCatalogFixtures.updateOrganizationCopilotCodeReviewRunnerConfigurationInput())
                        .organizationId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("organizationId");
    }

    @Test
    void constructor_shouldRefuseNull_whenRunnerTypeIsNull() {
        final GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInputBuilder builder =
                GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInputBuilder.builder(
                                ModelCatalogFixtures.updateOrganizationCopilotCodeReviewRunnerConfigurationInput())
                        .runnerType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("runnerType");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInput input =
                GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInputBuilder.builder()
                        .organizationId("x")
                        .runnerType(GitHubCopilotCodeReviewRunnerType.LABELED)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("organizationId", "x"), entry("runnerType", "LABELED"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInput input =
                GitHubUpdateOrganizationCopilotCodeReviewRunnerConfigurationInputBuilder.builder()
                        .allowRepositoryCustomization(true)
                        .clientMutationId("x")
                        .organizationId("x")
                        .runnerGroupName("x")
                        .runnerLabels(List.of("x"))
                        .runnerType(GitHubCopilotCodeReviewRunnerType.LABELED)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("allowRepositoryCustomization", true),
                        entry("clientMutationId", "x"),
                        entry("organizationId", "x"),
                        entry("runnerGroupName", "x"),
                        entry("runnerLabels", List.of("x")),
                        entry("runnerType", "LABELED"));
    }
}
