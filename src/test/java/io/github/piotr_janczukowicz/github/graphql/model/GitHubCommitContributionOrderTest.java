package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCommitContributionOrderTest {

    @Test
    void constructor_shouldRefuseNull_whenDirectionIsNull() {
        final GitHubCommitContributionOrderBuilder builder = GitHubCommitContributionOrderBuilder.builder(
                        ModelCatalogFixtures.commitContributionOrder())
                .direction(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("direction");
    }

    @Test
    void constructor_shouldRefuseNull_whenFieldIsNull() {
        final GitHubCommitContributionOrderBuilder builder = GitHubCommitContributionOrderBuilder.builder(
                        ModelCatalogFixtures.commitContributionOrder())
                .field(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("field");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCommitContributionOrder input = GitHubCommitContributionOrderBuilder.builder()
                .direction(GitHubOrderDirection.ASC)
                .field(GitHubCommitContributionOrderField.COMMIT_COUNT)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("direction", "ASC"), entry("field", "COMMIT_COUNT"));
    }
}
