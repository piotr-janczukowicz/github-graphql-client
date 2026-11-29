package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class UpdateEnterpriseMembersCanUpdateProtectedBranchesSettingPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenEnterpriseIdIsNull() {
        final UpdateEnterpriseMembersCanUpdateProtectedBranchesSettingPayloadBuilder builder =
                UpdateEnterpriseMembersCanUpdateProtectedBranchesSettingPayloadBuilder.builder(
                                ModelCatalogFixtures.updateEnterpriseMembersCanUpdateProtectedBranchesSettingPayload())
                        .enterpriseId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enterpriseId");
    }

    @Test
    void constructor_shouldRefuseNull_whenSettingValueIsNull() {
        final UpdateEnterpriseMembersCanUpdateProtectedBranchesSettingPayloadBuilder builder =
                UpdateEnterpriseMembersCanUpdateProtectedBranchesSettingPayloadBuilder.builder(
                                ModelCatalogFixtures.updateEnterpriseMembersCanUpdateProtectedBranchesSettingPayload())
                        .settingValue(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("settingValue");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final UpdateEnterpriseMembersCanUpdateProtectedBranchesSettingPayload input =
                UpdateEnterpriseMembersCanUpdateProtectedBranchesSettingPayloadBuilder.builder()
                        .enterpriseId("x")
                        .settingValue(EnterpriseEnabledDisabledSettingValue.DISABLED)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("enterpriseId", "x"), entry("settingValue", "DISABLED"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final UpdateEnterpriseMembersCanUpdateProtectedBranchesSettingPayload input =
                UpdateEnterpriseMembersCanUpdateProtectedBranchesSettingPayloadBuilder.builder()
                        .clientMutationId("x")
                        .enterpriseId("x")
                        .settingValue(EnterpriseEnabledDisabledSettingValue.DISABLED)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("enterpriseId", "x"), entry("settingValue", "DISABLED"));
    }
}
