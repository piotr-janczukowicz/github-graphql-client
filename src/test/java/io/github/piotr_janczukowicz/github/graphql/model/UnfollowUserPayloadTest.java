package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class UnfollowUserPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenUserIdIsNull() {
        final UnfollowUserPayloadBuilder builder = UnfollowUserPayloadBuilder.builder(
                        ModelCatalogFixtures.unfollowUserPayload())
                .userId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("userId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final UnfollowUserPayload input =
                UnfollowUserPayloadBuilder.builder().userId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("userId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final UnfollowUserPayload input = UnfollowUserPayloadBuilder.builder()
                .clientMutationId("x")
                .userId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("userId", "x"));
    }
}
