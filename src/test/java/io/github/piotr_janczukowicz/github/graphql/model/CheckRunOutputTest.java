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
class CheckRunOutputTest {

    @Test
    void constructor_shouldRefuseNull_whenSummaryIsNull() {
        final CheckRunOutputBuilder builder = CheckRunOutputBuilder.builder(ModelCatalogFixtures.checkRunOutput())
                .summary(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("summary");
    }

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final CheckRunOutputBuilder builder = CheckRunOutputBuilder.builder(ModelCatalogFixtures.checkRunOutput())
                .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final CheckRunOutput input =
                CheckRunOutputBuilder.builder().summary("x").title("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("summary", "x"), entry("title", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final CheckRunOutput input = CheckRunOutputBuilder.builder()
                .annotations(List.of(CheckAnnotationDataBuilder.builder()
                        .annotationLevel(CheckAnnotationLevel.FAILURE)
                        .location(CheckAnnotationRangeBuilder.builder()
                                .endLine(1)
                                .startLine(1)
                                .build())
                        .message("x")
                        .path("x")
                        .build()))
                .images(List.of(CheckRunOutputImageBuilder.builder()
                        .alt("x")
                        .imageUrl("x")
                        .build()))
                .summary("x")
                .text("x")
                .title("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry(
                                "annotations",
                                List.of(Map.ofEntries(
                                        entry("annotationLevel", "FAILURE"),
                                        entry("location", Map.ofEntries(entry("endLine", 1), entry("startLine", 1))),
                                        entry("message", "x"),
                                        entry("path", "x")))),
                        entry("images", List.of(Map.ofEntries(entry("alt", "x"), entry("imageUrl", "x")))),
                        entry("summary", "x"),
                        entry("text", "x"),
                        entry("title", "x"));
    }
}
