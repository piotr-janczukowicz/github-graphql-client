package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryCodeownersErrorSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"column\":1" + "," + "\"kind\":\"x\"" + "," + "\"line\":1" + "," + "\"message\":\"x\"" + ","
                    + "\"path\":\"x\"" + "," + "\"source\":\"x\"" + "," + "\"suggestion\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubRepositoryCodeownersErrorSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.column());
        values.add(selector.kind());
        values.add(selector.line());
        values.add(selector.message());
        values.add(selector.path());
        values.add(selector.source());
        values.add(selector.suggestion());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRepositoryCodeownersErrorSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRepositoryCodeownersErrorSelectorImpl::new,
                GitHubRepositoryCodeownersErrorSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, "x", 1, "x", "x", "x", "x");
    }
}
