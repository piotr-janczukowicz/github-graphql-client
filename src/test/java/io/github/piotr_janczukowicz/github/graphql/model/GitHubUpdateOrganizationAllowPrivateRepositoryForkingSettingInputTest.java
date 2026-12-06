package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInputTest {

    @Test
    void constructor_shouldRefuseNull_whenForkingEnabledIsNull() {
        final GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInputBuilder builder =
                GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInputBuilder.builder(
                                ModelCatalogFixtures.updateOrganizationAllowPrivateRepositoryForkingSettingInput())
                        .forkingEnabled(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("forkingEnabled");
    }

    @Test
    void constructor_shouldRefuseNull_whenOrganizationIdIsNull() {
        final GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInputBuilder builder =
                GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInputBuilder.builder(
                                ModelCatalogFixtures.updateOrganizationAllowPrivateRepositoryForkingSettingInput())
                        .organizationId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("organizationId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInput input =
                GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInputBuilder.builder()
                        .forkingEnabled(true)
                        .organizationId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("forkingEnabled", true), entry("organizationId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInput input =
                GitHubUpdateOrganizationAllowPrivateRepositoryForkingSettingInputBuilder.builder()
                        .clientMutationId("x")
                        .forkingEnabled(true)
                        .organizationId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("forkingEnabled", true), entry("organizationId", "x"));
    }
}
