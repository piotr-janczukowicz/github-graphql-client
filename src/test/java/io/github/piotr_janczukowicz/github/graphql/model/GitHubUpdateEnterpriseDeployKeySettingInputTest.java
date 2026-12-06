package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateEnterpriseDeployKeySettingInputTest {

    @Test
    void constructor_shouldRefuseNull_whenEnterpriseIdIsNull() {
        final GitHubUpdateEnterpriseDeployKeySettingInputBuilder builder =
                GitHubUpdateEnterpriseDeployKeySettingInputBuilder.builder(
                                ModelCatalogFixtures.updateEnterpriseDeployKeySettingInput())
                        .enterpriseId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enterpriseId");
    }

    @Test
    void constructor_shouldRefuseNull_whenSettingValueIsNull() {
        final GitHubUpdateEnterpriseDeployKeySettingInputBuilder builder =
                GitHubUpdateEnterpriseDeployKeySettingInputBuilder.builder(
                                ModelCatalogFixtures.updateEnterpriseDeployKeySettingInput())
                        .settingValue(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("settingValue");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateEnterpriseDeployKeySettingInput input =
                GitHubUpdateEnterpriseDeployKeySettingInputBuilder.builder()
                        .enterpriseId("x")
                        .settingValue(GitHubEnterpriseEnabledDisabledSettingValue.DISABLED)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("enterpriseId", "x"), entry("settingValue", "DISABLED"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateEnterpriseDeployKeySettingInput input =
                GitHubUpdateEnterpriseDeployKeySettingInputBuilder.builder()
                        .clientMutationId("x")
                        .enterpriseId("x")
                        .settingValue(GitHubEnterpriseEnabledDisabledSettingValue.DISABLED)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("enterpriseId", "x"), entry("settingValue", "DISABLED"));
    }
}
