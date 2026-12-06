package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateOrganizationCopilotCodeReviewSettingsInputTest {

    @Test
    void constructor_shouldRefuseNull_whenOrganizationIdIsNull() {
        final GitHubUpdateOrganizationCopilotCodeReviewSettingsInputBuilder builder =
                GitHubUpdateOrganizationCopilotCodeReviewSettingsInputBuilder.builder(
                                ModelCatalogFixtures.updateOrganizationCopilotCodeReviewSettingsInput())
                        .organizationId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("organizationId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateOrganizationCopilotCodeReviewSettingsInput input =
                GitHubUpdateOrganizationCopilotCodeReviewSettingsInputBuilder.builder()
                        .organizationId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("organizationId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateOrganizationCopilotCodeReviewSettingsInput input =
                GitHubUpdateOrganizationCopilotCodeReviewSettingsInputBuilder.builder()
                        .clientMutationId("x")
                        .defaultReviewEffort(GitHubOrganizationCopilotCodeReviewEffortSetting.ADAPTIVE)
                        .organizationId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("defaultReviewEffort", "ADAPTIVE"),
                        entry("organizationId", "x"));
    }
}
