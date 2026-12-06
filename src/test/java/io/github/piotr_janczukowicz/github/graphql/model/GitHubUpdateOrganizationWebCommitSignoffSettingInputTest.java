package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateOrganizationWebCommitSignoffSettingInputTest {

    @Test
    void constructor_shouldRefuseNull_whenOrganizationIdIsNull() {
        final GitHubUpdateOrganizationWebCommitSignoffSettingInputBuilder builder =
                GitHubUpdateOrganizationWebCommitSignoffSettingInputBuilder.builder(
                                ModelCatalogFixtures.updateOrganizationWebCommitSignoffSettingInput())
                        .organizationId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("organizationId");
    }

    @Test
    void constructor_shouldRefuseNull_whenWebCommitSignoffRequiredIsNull() {
        final GitHubUpdateOrganizationWebCommitSignoffSettingInputBuilder builder =
                GitHubUpdateOrganizationWebCommitSignoffSettingInputBuilder.builder(
                                ModelCatalogFixtures.updateOrganizationWebCommitSignoffSettingInput())
                        .webCommitSignoffRequired(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("webCommitSignoffRequired");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateOrganizationWebCommitSignoffSettingInput input =
                GitHubUpdateOrganizationWebCommitSignoffSettingInputBuilder.builder()
                        .organizationId("x")
                        .webCommitSignoffRequired(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("organizationId", "x"), entry("webCommitSignoffRequired", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateOrganizationWebCommitSignoffSettingInput input =
                GitHubUpdateOrganizationWebCommitSignoffSettingInputBuilder.builder()
                        .clientMutationId("x")
                        .organizationId("x")
                        .webCommitSignoffRequired(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("organizationId", "x"),
                        entry("webCommitSignoffRequired", true));
    }
}
