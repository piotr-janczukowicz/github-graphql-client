package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class MinimizeCommentPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenClassifierIsNull() {
        final MinimizeCommentPayloadBuilder builder = MinimizeCommentPayloadBuilder.builder(
                        ModelCatalogFixtures.minimizeCommentPayload())
                .classifier(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("classifier");
    }

    @Test
    void constructor_shouldRefuseNull_whenSubjectIdIsNull() {
        final MinimizeCommentPayloadBuilder builder = MinimizeCommentPayloadBuilder.builder(
                        ModelCatalogFixtures.minimizeCommentPayload())
                .subjectId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("subjectId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final MinimizeCommentPayload input = MinimizeCommentPayloadBuilder.builder()
                .classifier(ReportedContentClassifiers.ABUSE)
                .subjectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("classifier", "ABUSE"), entry("subjectId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final MinimizeCommentPayload input = MinimizeCommentPayloadBuilder.builder()
                .classifier(ReportedContentClassifiers.ABUSE)
                .clientMutationId("x")
                .subjectId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("classifier", "ABUSE"), entry("clientMutationId", "x"), entry("subjectId", "x"));
    }
}
