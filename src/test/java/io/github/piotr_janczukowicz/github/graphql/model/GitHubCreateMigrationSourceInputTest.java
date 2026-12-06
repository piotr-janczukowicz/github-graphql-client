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
class GitHubCreateMigrationSourceInputTest {

    private static GitHubCreateMigrationSourceInputBuilder valid() {
        return GitHubCreateMigrationSourceInputBuilder.builder(ModelCatalogFixtures.createMigrationSourceInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("ownerId", valid().ownerId(null)),
                Arguments.of("type", valid().type(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreateMigrationSourceInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenAccessTokenIsACredential() {
        final GitHubCreateMigrationSourceInput value = GitHubCreateMigrationSourceInputBuilder.builder(
                        ModelCatalogFixtures.createMigrationSourceInput())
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
        final GitHubCreateMigrationSourceInput value = GitHubCreateMigrationSourceInputBuilder.builder(
                        ModelCatalogFixtures.createMigrationSourceInput())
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
        final GitHubCreateMigrationSourceInput input = GitHubCreateMigrationSourceInputBuilder.builder()
                .name("x")
                .ownerId("x")
                .type(GitHubMigrationSourceType.AZURE_DEVOPS)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("name", "x"), entry("ownerId", "x"), entry("type", "AZURE_DEVOPS"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCreateMigrationSourceInput input = GitHubCreateMigrationSourceInputBuilder.builder()
                .accessToken("x")
                .clientMutationId("x")
                .githubPat("x")
                .name("x")
                .ownerId("x")
                .type(GitHubMigrationSourceType.AZURE_DEVOPS)
                .url("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("accessToken", "x"),
                        entry("clientMutationId", "x"),
                        entry("githubPat", "x"),
                        entry("name", "x"),
                        entry("ownerId", "x"),
                        entry("type", "AZURE_DEVOPS"),
                        entry("url", "x"));
    }
}
