package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class ArchiveRepositoryPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIdIsNull() {
        final ArchiveRepositoryPayloadBuilder builder = ArchiveRepositoryPayloadBuilder.builder(
                        ModelCatalogFixtures.archiveRepositoryPayload())
                .repositoryId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final ArchiveRepositoryPayload input =
                ArchiveRepositoryPayloadBuilder.builder().repositoryId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("repositoryId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final ArchiveRepositoryPayload input = ArchiveRepositoryPayloadBuilder.builder()
                .clientMutationId("x")
                .repositoryId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("repositoryId", "x"));
    }
}
