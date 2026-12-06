package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWorkflowFileReferenceSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"path\":\"x\"" + "," + "\"ref\":\"x\"" + "," + "\"repositoryId\":1" + "," + "\"sha\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitHubWorkflowFileReferenceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.path());
        values.add(selector.ref());
        values.add(selector.repositoryId());
        values.add(selector.sha());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubWorkflowFileReferenceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubWorkflowFileReferenceSelectorImpl::new,
                GitHubWorkflowFileReferenceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", 1, "x");
    }
}
