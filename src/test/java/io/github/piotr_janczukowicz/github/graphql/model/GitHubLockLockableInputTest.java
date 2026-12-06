package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubLockLockableInputTest {

    @Test
    void constructor_shouldRefuseNull_whenLockableIdIsNull() {
        final GitHubLockLockableInputBuilder builder = GitHubLockLockableInputBuilder.builder(
                        ModelCatalogFixtures.lockLockableInput())
                .lockableId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("lockableId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubLockLockableInput input =
                GitHubLockLockableInputBuilder.builder().lockableId("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("lockableId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubLockLockableInput input = GitHubLockLockableInputBuilder.builder()
                .clientMutationId("x")
                .lockReason(GitHubLockReason.OFF_TOPIC)
                .lockableId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"), entry("lockReason", "OFF_TOPIC"), entry("lockableId", "x"));
    }
}
