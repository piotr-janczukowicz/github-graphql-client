package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class CreateCommitOnBranchPayloadTest {

    private static CreateCommitOnBranchPayloadBuilder valid() {
        return CreateCommitOnBranchPayloadBuilder.builder(ModelCatalogFixtures.createCommitOnBranchPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("branch", valid().branch(null)),
                Arguments.of("expectedHeadOid", valid().expectedHeadOid(null)),
                Arguments.of("message", valid().message(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final CreateCommitOnBranchPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final CreateCommitOnBranchPayload input = CreateCommitOnBranchPayloadBuilder.builder()
                .branch(CommittableBranchBuilder.builder().build())
                .expectedHeadOid("x")
                .message(CommitMessageBuilder.builder().headline("x").build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("branch", Map.ofEntries()),
                        entry("expectedHeadOid", "x"),
                        entry("message", Map.ofEntries(entry("headline", "x"))));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final CreateCommitOnBranchPayload input = CreateCommitOnBranchPayloadBuilder.builder()
                .branch(CommittableBranchBuilder.builder().build())
                .clientMutationId("x")
                .expectedHeadOid("x")
                .fileChanges(FileChangesBuilder.builder().build())
                .message(CommitMessageBuilder.builder().headline("x").build())
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("branch", Map.ofEntries()),
                        entry("clientMutationId", "x"),
                        entry("expectedHeadOid", "x"),
                        entry("fileChanges", Map.ofEntries()),
                        entry("message", Map.ofEntries(entry("headline", "x"))));
    }
}
