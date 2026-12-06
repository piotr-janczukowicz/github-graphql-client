package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowFileReferenceSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubWorkflowsParametersSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"doNotEnforceOnCreate\":true" + "," + "\"workflows\":[{\"path\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitHubWorkflowsParametersSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.doNotEnforceOnCreate());
        values.add(selector.workflows(GitHubWorkflowFileReferenceSelector::path));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubWorkflowsParametersSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubWorkflowsParametersSelectorImpl::new,
                GitHubWorkflowsParametersSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, List.of("x"));
    }
}
