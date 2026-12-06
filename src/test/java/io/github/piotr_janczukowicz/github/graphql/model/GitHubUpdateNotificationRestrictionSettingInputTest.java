package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateNotificationRestrictionSettingInputTest {

    @Test
    void constructor_shouldRefuseNull_whenOwnerIdIsNull() {
        final GitHubUpdateNotificationRestrictionSettingInputBuilder builder =
                GitHubUpdateNotificationRestrictionSettingInputBuilder.builder(
                                ModelCatalogFixtures.updateNotificationRestrictionSettingInput())
                        .ownerId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ownerId");
    }

    @Test
    void constructor_shouldRefuseNull_whenSettingValueIsNull() {
        final GitHubUpdateNotificationRestrictionSettingInputBuilder builder =
                GitHubUpdateNotificationRestrictionSettingInputBuilder.builder(
                                ModelCatalogFixtures.updateNotificationRestrictionSettingInput())
                        .settingValue(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("settingValue");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateNotificationRestrictionSettingInput input =
                GitHubUpdateNotificationRestrictionSettingInputBuilder.builder()
                        .ownerId("x")
                        .settingValue(GitHubNotificationRestrictionSettingValue.DISABLED)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("ownerId", "x"), entry("settingValue", "DISABLED"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateNotificationRestrictionSettingInput input =
                GitHubUpdateNotificationRestrictionSettingInputBuilder.builder()
                        .clientMutationId("x")
                        .ownerId("x")
                        .settingValue(GitHubNotificationRestrictionSettingValue.DISABLED)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("ownerId", "x"), entry("settingValue", "DISABLED"));
    }
}
