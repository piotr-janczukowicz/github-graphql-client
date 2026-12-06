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
class GitHubFileExtensionRestrictionParametersInputTest {

    @Test
    void constructor_shouldRefuseNull_whenRestrictedFileExtensionsIsNull() {
        final GitHubFileExtensionRestrictionParametersInputBuilder builder =
                GitHubFileExtensionRestrictionParametersInputBuilder.builder(
                                ModelCatalogFixtures.fileExtensionRestrictionParametersInput())
                        .restrictedFileExtensions(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("restrictedFileExtensions");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubFileExtensionRestrictionParametersInput input =
                GitHubFileExtensionRestrictionParametersInputBuilder.builder()
                        .restrictedFileExtensions(List.of("x"))
                        .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("restrictedFileExtensions", List.of("x")));
    }
}
