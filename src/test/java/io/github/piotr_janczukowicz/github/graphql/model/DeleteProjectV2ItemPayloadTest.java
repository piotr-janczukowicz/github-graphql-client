package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class DeleteProjectV2ItemPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenItemIdIsNull() {
        final DeleteProjectV2ItemPayloadBuilder builder = DeleteProjectV2ItemPayloadBuilder.builder(
                        ModelCatalogFixtures.deleteProjectV2ItemPayload())
                .itemId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("itemId");
    }

    @Test
    void constructor_shouldRefuseNull_whenProjectIdIsNull() {
        final DeleteProjectV2ItemPayloadBuilder builder = DeleteProjectV2ItemPayloadBuilder.builder(
                        ModelCatalogFixtures.deleteProjectV2ItemPayload())
                .projectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final DeleteProjectV2ItemPayload input = DeleteProjectV2ItemPayloadBuilder.builder()
                .itemId("x")
                .projectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("itemId", "x"), entry("projectId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final DeleteProjectV2ItemPayload input = DeleteProjectV2ItemPayloadBuilder.builder()
                .clientMutationId("x")
                .itemId("x")
                .projectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("itemId", "x"), entry("projectId", "x"));
    }
}
