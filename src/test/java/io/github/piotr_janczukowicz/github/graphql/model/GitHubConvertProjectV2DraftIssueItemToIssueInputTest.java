package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubConvertProjectV2DraftIssueItemToIssueInputTest {

    @Test
    void constructor_shouldRefuseNull_whenItemIdIsNull() {
        final GitHubConvertProjectV2DraftIssueItemToIssueInputBuilder builder =
                GitHubConvertProjectV2DraftIssueItemToIssueInputBuilder.builder(
                                ModelCatalogFixtures.convertProjectV2DraftIssueItemToIssueInput())
                        .itemId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("itemId");
    }

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIdIsNull() {
        final GitHubConvertProjectV2DraftIssueItemToIssueInputBuilder builder =
                GitHubConvertProjectV2DraftIssueItemToIssueInputBuilder.builder(
                                ModelCatalogFixtures.convertProjectV2DraftIssueItemToIssueInput())
                        .repositoryId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubConvertProjectV2DraftIssueItemToIssueInput input =
                GitHubConvertProjectV2DraftIssueItemToIssueInputBuilder.builder()
                        .itemId("x")
                        .repositoryId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("itemId", "x"), entry("repositoryId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubConvertProjectV2DraftIssueItemToIssueInput input =
                GitHubConvertProjectV2DraftIssueItemToIssueInputBuilder.builder()
                        .clientMutationId("x")
                        .itemId("x")
                        .repositoryId("x")
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("itemId", "x"), entry("repositoryId", "x"));
    }
}
