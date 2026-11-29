package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class UpdateRepositoryWebCommitSignoffSettingPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIdIsNull() {
        final UpdateRepositoryWebCommitSignoffSettingPayloadBuilder builder =
                UpdateRepositoryWebCommitSignoffSettingPayloadBuilder.builder(
                                ModelCatalogFixtures.updateRepositoryWebCommitSignoffSettingPayload())
                        .repositoryId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryId");
    }

    @Test
    void constructor_shouldRefuseNull_whenWebCommitSignoffRequiredIsNull() {
        final UpdateRepositoryWebCommitSignoffSettingPayloadBuilder builder =
                UpdateRepositoryWebCommitSignoffSettingPayloadBuilder.builder(
                                ModelCatalogFixtures.updateRepositoryWebCommitSignoffSettingPayload())
                        .webCommitSignoffRequired(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("webCommitSignoffRequired");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final UpdateRepositoryWebCommitSignoffSettingPayload input =
                UpdateRepositoryWebCommitSignoffSettingPayloadBuilder.builder()
                        .repositoryId("x")
                        .webCommitSignoffRequired(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("repositoryId", "x"), entry("webCommitSignoffRequired", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final UpdateRepositoryWebCommitSignoffSettingPayload input =
                UpdateRepositoryWebCommitSignoffSettingPayloadBuilder.builder()
                        .clientMutationId("x")
                        .repositoryId("x")
                        .webCommitSignoffRequired(true)
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("repositoryId", "x"),
                        entry("webCommitSignoffRequired", true));
    }
}
