package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateParametersInputTest {

    @Test
    void constructor_shouldRefuseNull_whenUpdateAllowsFetchAndMergeIsNull() {
        final GitHubUpdateParametersInputBuilder builder = GitHubUpdateParametersInputBuilder.builder(
                        ModelCatalogFixtures.updateParametersInput())
                .updateAllowsFetchAndMerge(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("updateAllowsFetchAndMerge");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubUpdateParametersInput input = GitHubUpdateParametersInputBuilder.builder()
                .updateAllowsFetchAndMerge(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("updateAllowsFetchAndMerge", true));
    }
}
