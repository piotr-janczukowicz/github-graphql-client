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
class GitHubCodeScanningToolInputTest {

    private static GitHubCodeScanningToolInputBuilder valid() {
        return GitHubCodeScanningToolInputBuilder.builder(ModelCatalogFixtures.codeScanningToolInput());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("alertsThreshold", valid().alertsThreshold(null)),
                Arguments.of("securityAlertsThreshold", valid().securityAlertsThreshold(null)),
                Arguments.of("tool", valid().tool(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCodeScanningToolInputBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCodeScanningToolInput input = GitHubCodeScanningToolInputBuilder.builder()
                .alertsThreshold("x")
                .securityAlertsThreshold("x")
                .tool("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("alertsThreshold", "x"), entry("securityAlertsThreshold", "x"), entry("tool", "x"));
    }
}
