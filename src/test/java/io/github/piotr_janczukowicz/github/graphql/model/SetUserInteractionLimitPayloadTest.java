package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class SetUserInteractionLimitPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenLimitIsNull() {
        final SetUserInteractionLimitPayloadBuilder builder = SetUserInteractionLimitPayloadBuilder.builder(
                        ModelCatalogFixtures.setUserInteractionLimitPayload())
                .limit(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("limit");
    }

    @Test
    void constructor_shouldRefuseNull_whenUserIdIsNull() {
        final SetUserInteractionLimitPayloadBuilder builder = SetUserInteractionLimitPayloadBuilder.builder(
                        ModelCatalogFixtures.setUserInteractionLimitPayload())
                .userId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("userId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final SetUserInteractionLimitPayload input = SetUserInteractionLimitPayloadBuilder.builder()
                .limit(RepositoryInteractionLimit.COLLABORATORS_ONLY)
                .userId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("limit", "COLLABORATORS_ONLY"), entry("userId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final SetUserInteractionLimitPayload input = SetUserInteractionLimitPayloadBuilder.builder()
                .clientMutationId("x")
                .expiry(RepositoryInteractionLimitExpiry.ONE_DAY)
                .limit(RepositoryInteractionLimit.COLLABORATORS_ONLY)
                .userId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("expiry", "ONE_DAY"),
                        entry("limit", "COLLABORATORS_ONLY"),
                        entry("userId", "x"));
    }
}
