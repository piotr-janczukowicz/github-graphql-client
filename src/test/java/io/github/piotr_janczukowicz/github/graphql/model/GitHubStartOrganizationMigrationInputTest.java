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
class GitHubStartOrganizationMigrationInputTest {

    private static GitHubStartOrganizationMigrationInputBuilder valid() {
        return GitHubStartOrganizationMigrationInputBuilder.builder(
                ModelCatalogFixtures.startOrganizationMigrationInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("sourceAccessToken", valid().sourceAccessToken(null)),
                Arguments.of("sourceOrgUrl", valid().sourceOrgUrl(null)),
                Arguments.of("targetEnterpriseId", valid().targetEnterpriseId(null)),
                Arguments.of("targetOrgName", valid().targetOrgName(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubStartOrganizationMigrationInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenSourceAccessTokenIsACredential() {
        final GitHubStartOrganizationMigrationInput value = GitHubStartOrganizationMigrationInputBuilder.builder(
                        ModelCatalogFixtures.startOrganizationMigrationInput())
                .sourceAccessToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("sourceAccessToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.sourceAccessToken()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubStartOrganizationMigrationInput input = GitHubStartOrganizationMigrationInputBuilder.builder()
                .sourceAccessToken("x")
                .sourceOrgUrl("x")
                .targetEnterpriseId("x")
                .targetOrgName("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("sourceAccessToken", "x"),
                        entry("sourceOrgUrl", "x"),
                        entry("targetEnterpriseId", "x"),
                        entry("targetOrgName", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubStartOrganizationMigrationInput input = GitHubStartOrganizationMigrationInputBuilder.builder()
                .clientMutationId("x")
                .sourceAccessToken("x")
                .sourceOrgUrl("x")
                .targetEnterpriseId("x")
                .targetOrgName("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("sourceAccessToken", "x"),
                        entry("sourceOrgUrl", "x"),
                        entry("targetEnterpriseId", "x"),
                        entry("targetOrgName", "x"));
    }
}
