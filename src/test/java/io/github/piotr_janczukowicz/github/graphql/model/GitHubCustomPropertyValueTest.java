package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCustomPropertyValueTest {

    @Test
    void of_shouldGiveText() {
        final GitHubCustomPropertyValue value = GitHubCustomPropertyValue.of("text");

        assertThat(value).isEqualTo(new GitHubCustomPropertyValue.Text("text"));
    }

    @Test
    void of_shouldGiveTexts() {
        final GitHubCustomPropertyValue value = GitHubCustomPropertyValue.of(List.of("a", "b"));

        assertThat(value).isEqualTo(new GitHubCustomPropertyValue.Texts(List.of("a", "b")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCustomPropertyValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenTextsValuesIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCustomPropertyValue.Texts(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }

    @Test
    void constructor_shouldRefuse_whenATextsItemIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCustomPropertyValue.Texts(Arrays.asList("a", null)));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("must not contain null elements");
    }

    @Test
    void constructor_shouldCopyTexts_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("a", "b"));
        final GitHubCustomPropertyValue.Texts value = new GitHubCustomPropertyValue.Texts(source);

        source.clear();

        assertThat(value.values()).isEqualTo(List.of("a", "b"));
    }

    @Test
    void values_shouldGiveTheTextAsTheOnlyItem() {
        assertThat(GitHubCustomPropertyValue.of("text").values()).isEqualTo(List.of("text"));
    }

    @Test
    void values_shouldGiveTheTexts() {
        assertThat(GitHubCustomPropertyValue.of(List.of("a", "b")).values()).isEqualTo(List.of("a", "b"));
    }

    @Test
    void values_shouldBeEmpty_whenGitHubCustomPropertyValueUnknown() {
        assertThat(new GitHubCustomPropertyValueUnknown(true).values()).isEmpty();
    }

    @Test
    void values_shouldRefuseChanges() {
        final Throwable thrown = catchThrowable(
                () -> GitHubCustomPropertyValue.of("text").values().add("other"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void constructor_shouldRefuseNull_whenGitHubCustomPropertyValueUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCustomPropertyValueUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitHubCustomPropertyValueUnknownIsGivenOne() {
        final GitHubCustomPropertyValueUnknown value = new GitHubCustomPropertyValueUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubCustomPropertyValueUnknownHoldsAMap() {
        final GitHubCustomPropertyValueUnknown unknown =
                new GitHubCustomPropertyValueUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubCustomPropertyValueUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubCustomPropertyValueUnknownHoldsAList() {
        final GitHubCustomPropertyValueUnknown unknown = new GitHubCustomPropertyValueUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitHubCustomPropertyValueUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitHubCustomPropertyValueUnknownHoldsAFlag() {
        final GitHubCustomPropertyValueUnknown unknown = new GitHubCustomPropertyValueUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitHubCustomPropertyValueUnknown[type=Boolean]");
    }
}
