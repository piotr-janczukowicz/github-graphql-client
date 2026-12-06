package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCheckRunOutputImageTest {

    @Test
    void constructor_shouldRefuseNull_whenAltIsNull() {
        final GitHubCheckRunOutputImageBuilder builder = GitHubCheckRunOutputImageBuilder.builder(
                        ModelCatalogFixtures.checkRunOutputImage())
                .alt(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("alt");
    }

    @Test
    void constructor_shouldRefuseNull_whenImageUrlIsNull() {
        final GitHubCheckRunOutputImageBuilder builder = GitHubCheckRunOutputImageBuilder.builder(
                        ModelCatalogFixtures.checkRunOutputImage())
                .imageUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("imageUrl");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubCheckRunOutputImage input = GitHubCheckRunOutputImageBuilder.builder()
                .alt("x")
                .imageUrl("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("alt", "x"), entry("imageUrl", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCheckRunOutputImage input = GitHubCheckRunOutputImageBuilder.builder()
                .alt("x")
                .caption("x")
                .imageUrl("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("alt", "x"), entry("caption", "x"), entry("imageUrl", "x"));
    }
}
