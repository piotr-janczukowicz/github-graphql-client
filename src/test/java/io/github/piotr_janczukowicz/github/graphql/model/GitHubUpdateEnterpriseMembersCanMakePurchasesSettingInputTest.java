package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInputTest {

    @Test
    void constructor_shouldRefuseNull_whenEnterpriseIdIsNull() {
        final GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInputBuilder builder =
                GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInputBuilder.builder(
                                ModelCatalogFixtures.updateEnterpriseMembersCanMakePurchasesSettingInput())
                        .enterpriseId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enterpriseId");
    }

    @Test
    void constructor_shouldRefuseNull_whenSettingValueIsNull() {
        final GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInputBuilder builder =
                GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInputBuilder.builder(
                                ModelCatalogFixtures.updateEnterpriseMembersCanMakePurchasesSettingInput())
                        .settingValue(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("settingValue");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInput input =
                GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInputBuilder.builder()
                        .enterpriseId("x")
                        .settingValue(GitHubEnterpriseMembersCanMakePurchasesSettingValue.DISABLED)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("enterpriseId", "x"), entry("settingValue", "DISABLED"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInput input =
                GitHubUpdateEnterpriseMembersCanMakePurchasesSettingInputBuilder.builder()
                        .clientMutationId("x")
                        .enterpriseId("x")
                        .settingValue(GitHubEnterpriseMembersCanMakePurchasesSettingValue.DISABLED)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("enterpriseId", "x"), entry("settingValue", "DISABLED"));
    }
}
