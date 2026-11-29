package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class RemoveEnterpriseOrganizationPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenEnterpriseIdIsNull() {
        final RemoveEnterpriseOrganizationPayloadBuilder builder = RemoveEnterpriseOrganizationPayloadBuilder.builder(
                        ModelCatalogFixtures.removeEnterpriseOrganizationPayload())
                .enterpriseId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enterpriseId");
    }

    @Test
    void constructor_shouldRefuseNull_whenOrganizationIdIsNull() {
        final RemoveEnterpriseOrganizationPayloadBuilder builder = RemoveEnterpriseOrganizationPayloadBuilder.builder(
                        ModelCatalogFixtures.removeEnterpriseOrganizationPayload())
                .organizationId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("organizationId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final RemoveEnterpriseOrganizationPayload input = RemoveEnterpriseOrganizationPayloadBuilder.builder()
                .enterpriseId("x")
                .organizationId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("enterpriseId", "x"), entry("organizationId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final RemoveEnterpriseOrganizationPayload input = RemoveEnterpriseOrganizationPayloadBuilder.builder()
                .clientMutationId("x")
                .enterpriseId("x")
                .organizationId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("enterpriseId", "x"), entry("organizationId", "x"));
    }
}
