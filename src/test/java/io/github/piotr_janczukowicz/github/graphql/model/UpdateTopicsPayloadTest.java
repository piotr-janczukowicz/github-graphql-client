package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class UpdateTopicsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIdIsNull() {
        final UpdateTopicsPayloadBuilder builder = UpdateTopicsPayloadBuilder.builder(
                        ModelCatalogFixtures.updateTopicsPayload())
                .repositoryId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryId");
    }

    @Test
    void constructor_shouldRefuseNull_whenTopicNamesIsNull() {
        final UpdateTopicsPayloadBuilder builder = UpdateTopicsPayloadBuilder.builder(
                        ModelCatalogFixtures.updateTopicsPayload())
                .topicNames(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("topicNames");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final UpdateTopicsPayload input = UpdateTopicsPayloadBuilder.builder()
                .repositoryId("x")
                .topicNames(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("repositoryId", "x"), entry("topicNames", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final UpdateTopicsPayload input = UpdateTopicsPayloadBuilder.builder()
                .clientMutationId("x")
                .repositoryId("x")
                .topicNames(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("repositoryId", "x"), entry("topicNames", List.of("x")));
    }
}
