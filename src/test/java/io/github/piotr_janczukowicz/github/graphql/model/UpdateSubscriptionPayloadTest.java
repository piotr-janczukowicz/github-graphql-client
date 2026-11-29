package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class UpdateSubscriptionPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenStateIsNull() {
        final UpdateSubscriptionPayloadBuilder builder = UpdateSubscriptionPayloadBuilder.builder(
                        ModelCatalogFixtures.updateSubscriptionPayload())
                .state(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("state");
    }

    @Test
    void constructor_shouldRefuseNull_whenSubscribableIdIsNull() {
        final UpdateSubscriptionPayloadBuilder builder = UpdateSubscriptionPayloadBuilder.builder(
                        ModelCatalogFixtures.updateSubscriptionPayload())
                .subscribableId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("subscribableId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final UpdateSubscriptionPayload input = UpdateSubscriptionPayloadBuilder.builder()
                .state(SubscriptionState.IGNORED)
                .subscribableId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("state", "IGNORED"), entry("subscribableId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final UpdateSubscriptionPayload input = UpdateSubscriptionPayloadBuilder.builder()
                .clientMutationId("x")
                .state(SubscriptionState.IGNORED)
                .subscribableId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("state", "IGNORED"), entry("subscribableId", "x"));
    }
}
