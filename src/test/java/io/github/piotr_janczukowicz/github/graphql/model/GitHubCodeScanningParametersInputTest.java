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
class GitHubCodeScanningParametersInputTest {

    @Test
    void constructor_shouldRefuseNull_whenCodeScanningToolsIsNull() {
        final GitHubCodeScanningParametersInputBuilder builder = GitHubCodeScanningParametersInputBuilder.builder(
                        ModelCatalogFixtures.codeScanningParametersInput())
                .codeScanningTools(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("codeScanningTools");
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCodeScanningParametersInput input = GitHubCodeScanningParametersInputBuilder.builder()
                .codeScanningTools(List.of(GitHubCodeScanningToolInputBuilder.builder()
                        .alertsThreshold("x")
                        .securityAlertsThreshold("x")
                        .tool("x")
                        .build()))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry(
                        "codeScanningTools",
                        List.of(Map.ofEntries(
                                entry("alertsThreshold", "x"),
                                entry("securityAlertsThreshold", "x"),
                                entry("tool", "x")))));
    }
}
