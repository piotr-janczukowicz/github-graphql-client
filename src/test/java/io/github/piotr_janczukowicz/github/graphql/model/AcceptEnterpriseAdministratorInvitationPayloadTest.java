package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class AcceptEnterpriseAdministratorInvitationPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenInvitationIdIsNull() {
        final AcceptEnterpriseAdministratorInvitationPayloadBuilder builder =
                AcceptEnterpriseAdministratorInvitationPayloadBuilder.builder(
                                ModelCatalogFixtures.acceptEnterpriseAdministratorInvitationPayload())
                        .invitationId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("invitationId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final AcceptEnterpriseAdministratorInvitationPayload input =
                AcceptEnterpriseAdministratorInvitationPayloadBuilder.builder()
                        .invitationId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("invitationId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final AcceptEnterpriseAdministratorInvitationPayload input =
                AcceptEnterpriseAdministratorInvitationPayloadBuilder.builder()
                        .clientMutationId("x")
                        .invitationId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("invitationId", "x"));
    }
}
