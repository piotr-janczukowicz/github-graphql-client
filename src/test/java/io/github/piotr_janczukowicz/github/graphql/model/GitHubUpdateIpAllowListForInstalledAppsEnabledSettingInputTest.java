package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInputTest {

    @Test
    void constructor_shouldRefuseNull_whenOwnerIdIsNull() {
        final GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInputBuilder builder =
                GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInputBuilder.builder(
                                ModelCatalogFixtures.updateIpAllowListForInstalledAppsEnabledSettingInput())
                        .ownerId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ownerId");
    }

    @Test
    void constructor_shouldRefuseNull_whenSettingValueIsNull() {
        final GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInputBuilder builder =
                GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInputBuilder.builder(
                                ModelCatalogFixtures.updateIpAllowListForInstalledAppsEnabledSettingInput())
                        .settingValue(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("settingValue");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInput input =
                GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInputBuilder.builder()
                        .ownerId("x")
                        .settingValue(GitHubIpAllowListForInstalledAppsEnabledSettingValue.DISABLED)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("ownerId", "x"), entry("settingValue", "DISABLED"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInput input =
                GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInputBuilder.builder()
                        .clientMutationId("x")
                        .ownerId("x")
                        .settingValue(GitHubIpAllowListForInstalledAppsEnabledSettingValue.DISABLED)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("ownerId", "x"), entry("settingValue", "DISABLED"));
    }
}
