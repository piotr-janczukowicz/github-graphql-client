package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInputTest {

    @Test
    void constructor_shouldRefuseNull_whenEnterpriseIdIsNull() {
        final GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInputBuilder builder =
                GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInputBuilder.builder(
                                ModelCatalogFixtures.updateEnterpriseDefaultRepositoryPermissionSettingInput())
                        .enterpriseId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enterpriseId");
    }

    @Test
    void constructor_shouldRefuseNull_whenSettingValueIsNull() {
        final GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInputBuilder builder =
                GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInputBuilder.builder(
                                ModelCatalogFixtures.updateEnterpriseDefaultRepositoryPermissionSettingInput())
                        .settingValue(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("settingValue");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInput input =
                GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInputBuilder.builder()
                        .enterpriseId("x")
                        .settingValue(GitHubEnterpriseDefaultRepositoryPermissionSettingValue.ADMIN)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("enterpriseId", "x"), entry("settingValue", "ADMIN"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInput input =
                GitHubUpdateEnterpriseDefaultRepositoryPermissionSettingInputBuilder.builder()
                        .clientMutationId("x")
                        .enterpriseId("x")
                        .settingValue(GitHubEnterpriseDefaultRepositoryPermissionSettingValue.ADMIN)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("enterpriseId", "x"), entry("settingValue", "ADMIN"));
    }
}
