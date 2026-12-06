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
class GitHubDismissalRestrictionInputTest {

    @Test
    void constructor_shouldRefuseNull_whenEnabledIsNull() {
        final GitHubDismissalRestrictionInputBuilder builder = GitHubDismissalRestrictionInputBuilder.builder(
                        ModelCatalogFixtures.dismissalRestrictionInput())
                .enabled(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enabled");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubDismissalRestrictionInput input =
                GitHubDismissalRestrictionInputBuilder.builder().enabled(true).build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("enabled", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubDismissalRestrictionInput input = GitHubDismissalRestrictionInputBuilder.builder()
                .allowedActors(List.of("x"))
                .enabled(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("allowedActors", List.of("x")), entry("enabled", true));
    }
}
