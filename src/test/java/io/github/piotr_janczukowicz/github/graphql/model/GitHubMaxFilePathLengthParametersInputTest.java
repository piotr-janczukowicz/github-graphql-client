package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubMaxFilePathLengthParametersInputTest {

    @Test
    void constructor_shouldRefuseNull_whenMaxFilePathLengthIsNull() {
        final GitHubMaxFilePathLengthParametersInputBuilder builder =
                GitHubMaxFilePathLengthParametersInputBuilder.builder(
                                ModelCatalogFixtures.maxFilePathLengthParametersInput())
                        .maxFilePathLength(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("maxFilePathLength");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubMaxFilePathLengthParametersInput input = GitHubMaxFilePathLengthParametersInputBuilder.builder()
                .maxFilePathLength(1)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("maxFilePathLength", 1));
    }
}
