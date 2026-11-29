package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class DeleteIssueTypePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenIssueTypeIdIsNull() {
        final DeleteIssueTypePayloadBuilder builder = DeleteIssueTypePayloadBuilder.builder(
                        ModelCatalogFixtures.deleteIssueTypePayload())
                .issueTypeId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issueTypeId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final DeleteIssueTypePayload input =
                DeleteIssueTypePayloadBuilder.builder().issueTypeId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("issueTypeId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final DeleteIssueTypePayload input = DeleteIssueTypePayloadBuilder.builder()
                .clientMutationId("x")
                .issueTypeId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("issueTypeId", "x"));
    }
}
