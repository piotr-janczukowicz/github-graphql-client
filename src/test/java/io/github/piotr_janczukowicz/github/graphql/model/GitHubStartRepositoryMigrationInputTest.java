package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubStartRepositoryMigrationInputTest {

    private static GitHubStartRepositoryMigrationInputBuilder valid() {
        return GitHubStartRepositoryMigrationInputBuilder.builder(ModelCatalogFixtures.startRepositoryMigrationInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("ownerId", valid().ownerId(null)),
                Arguments.of("repositoryName", valid().repositoryName(null)),
                Arguments.of("sourceId", valid().sourceId(null)),
                Arguments.of("sourceRepositoryUrl", valid().sourceRepositoryUrl(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubStartRepositoryMigrationInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenAccessTokenIsACredential() {
        final GitHubStartRepositoryMigrationInput value = GitHubStartRepositoryMigrationInputBuilder.builder(
                        ModelCatalogFixtures.startRepositoryMigrationInput())
                .accessToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("accessToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.accessToken()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenGithubPatIsACredential() {
        final GitHubStartRepositoryMigrationInput value = GitHubStartRepositoryMigrationInputBuilder.builder(
                        ModelCatalogFixtures.startRepositoryMigrationInput())
                .githubPat("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("githubPat=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.githubPat()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubStartRepositoryMigrationInput input = GitHubStartRepositoryMigrationInputBuilder.builder()
                .ownerId("x")
                .repositoryName("x")
                .sourceId("x")
                .sourceRepositoryUrl("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("ownerId", "x"),
                        entry("repositoryName", "x"),
                        entry("sourceId", "x"),
                        entry("sourceRepositoryUrl", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubStartRepositoryMigrationInput input = GitHubStartRepositoryMigrationInputBuilder.builder()
                .accessToken("x")
                .clientMutationId("x")
                .continueOnError(true)
                .gitArchiveUrl("x")
                .githubPat("x")
                .lockSource(true)
                .metadataArchiveUrl("x")
                .ownerId("x")
                .repositoryName("x")
                .skipReleases(true)
                .sourceId("x")
                .sourceRepositoryUrl("x")
                .targetRepoVisibility("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("accessToken", "x"),
                        entry("clientMutationId", "x"),
                        entry("continueOnError", true),
                        entry("gitArchiveUrl", "x"),
                        entry("githubPat", "x"),
                        entry("lockSource", true),
                        entry("metadataArchiveUrl", "x"),
                        entry("ownerId", "x"),
                        entry("repositoryName", "x"),
                        entry("skipReleases", true),
                        entry("sourceId", "x"),
                        entry("sourceRepositoryUrl", "x"),
                        entry("targetRepoVisibility", "x"));
    }
}
