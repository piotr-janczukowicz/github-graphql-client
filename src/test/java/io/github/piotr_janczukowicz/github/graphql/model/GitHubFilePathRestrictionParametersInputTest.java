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
class GitHubFilePathRestrictionParametersInputTest {

    @Test
    void constructor_shouldRefuseNull_whenRestrictedFilePathsIsNull() {
        final GitHubFilePathRestrictionParametersInputBuilder builder =
                GitHubFilePathRestrictionParametersInputBuilder.builder(
                                ModelCatalogFixtures.filePathRestrictionParametersInput())
                        .restrictedFilePaths(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("restrictedFilePaths");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubFilePathRestrictionParametersInput input = GitHubFilePathRestrictionParametersInputBuilder.builder()
                .restrictedFilePaths(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("restrictedFilePaths", List.of("x")));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubFilePathRestrictionParametersInput input = GitHubFilePathRestrictionParametersInputBuilder.builder()
                .ignoredFilePaths(List.of("x"))
                .restrictedFilePaths(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("ignoredFilePaths", List.of("x")), entry("restrictedFilePaths", List.of("x")));
    }
}
