package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCheckRunFilterTest {

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubCheckRunFilter input = GitHubCheckRunFilterBuilder.builder().build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).isEmpty();
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCheckRunFilter input = GitHubCheckRunFilterBuilder.builder()
                .appId(1)
                .checkName("x")
                .checkType(GitHubCheckRunType.ALL)
                .conclusions(List.of(GitHubCheckConclusionState.ACTION_REQUIRED))
                .status(GitHubCheckStatusState.COMPLETED)
                .statuses(List.of(GitHubCheckStatusState.COMPLETED))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("appId", 1),
                        entry("checkName", "x"),
                        entry("checkType", "ALL"),
                        entry("conclusions", List.of("ACTION_REQUIRED")),
                        entry("status", "COMPLETED"),
                        entry("statuses", List.of("COMPLETED")));
    }
}
