package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class UpdateIpAllowListForInstalledAppsEnabledSettingPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenOwnerIdIsNull() {
        final UpdateIpAllowListForInstalledAppsEnabledSettingPayloadBuilder builder =
                UpdateIpAllowListForInstalledAppsEnabledSettingPayloadBuilder.builder(
                                ModelCatalogFixtures.updateIpAllowListForInstalledAppsEnabledSettingPayload())
                        .ownerId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ownerId");
    }

    @Test
    void constructor_shouldRefuseNull_whenSettingValueIsNull() {
        final UpdateIpAllowListForInstalledAppsEnabledSettingPayloadBuilder builder =
                UpdateIpAllowListForInstalledAppsEnabledSettingPayloadBuilder.builder(
                                ModelCatalogFixtures.updateIpAllowListForInstalledAppsEnabledSettingPayload())
                        .settingValue(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("settingValue");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final UpdateIpAllowListForInstalledAppsEnabledSettingPayload input =
                UpdateIpAllowListForInstalledAppsEnabledSettingPayloadBuilder.builder()
                        .ownerId("x")
                        .settingValue(IpAllowListForInstalledAppsEnabledSettingValue.DISABLED)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("ownerId", "x"), entry("settingValue", "DISABLED"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final UpdateIpAllowListForInstalledAppsEnabledSettingPayload input =
                UpdateIpAllowListForInstalledAppsEnabledSettingPayloadBuilder.builder()
                        .clientMutationId("x")
                        .ownerId("x")
                        .settingValue(IpAllowListForInstalledAppsEnabledSettingValue.DISABLED)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("ownerId", "x"), entry("settingValue", "DISABLED"));
    }
}
