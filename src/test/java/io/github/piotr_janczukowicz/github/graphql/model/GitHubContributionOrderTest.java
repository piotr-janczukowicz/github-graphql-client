package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubContributionOrderTest {

    @Test
    void constructor_shouldRefuseNull_whenDirectionIsNull() {
        final GitHubContributionOrderBuilder builder = GitHubContributionOrderBuilder.builder(
                        ModelCatalogFixtures.contributionOrder())
                .direction(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("direction");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubContributionOrder input = GitHubContributionOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("direction", "ASC"));
    }
}
