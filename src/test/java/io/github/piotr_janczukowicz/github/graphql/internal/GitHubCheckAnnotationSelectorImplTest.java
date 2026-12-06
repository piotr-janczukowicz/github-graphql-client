package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckAnnotationLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckAnnotationPositionSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitHubCheckAnnotationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"annotationLevel\":\"FAILURE\"" + "," + "\"blobUrl\":\"x\"" + ","
            + "\"databaseId\":1" + "," + "\"fullDatabaseId\":\"1\"" + "," + "\"location\":{\"end\": {\"column\": 1}}"
            + "," + "\"message\":\"x\"" + "," + "\"path\":\"x\"" + "," + "\"rawDetails\":\"x\"" + ","
            + "\"title\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubCheckAnnotationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.annotationLevel());
        values.add(selector.blobUrl());
        values.add(selector.databaseId());
        values.add(selector.fullDatabaseId());
        values.add(selector.location(child -> child.end(GitHubCheckAnnotationPositionSelector::column)));
        values.add(selector.message());
        values.add(selector.path());
        values.add(selector.rawDetails());
        values.add(selector.title());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubCheckAnnotationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubCheckAnnotationSelectorImpl::new,
                GitHubCheckAnnotationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(GitHubCheckAnnotationLevel.FAILURE, "x", 1, BigInteger.ONE, 1, "x", "x", "x", "x");
    }
}
