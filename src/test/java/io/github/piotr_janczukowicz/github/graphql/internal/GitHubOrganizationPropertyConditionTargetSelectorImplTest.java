package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrganizationPropertyTargetDefinitionSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOrganizationPropertyConditionTargetSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"exclude\":[{\"name\": \"x\"}]" + "," + "\"include\":[{\"name\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(
            final GitHubOrganizationPropertyConditionTargetSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.exclude(GitHubOrganizationPropertyTargetDefinitionSelector::name));
        values.add(selector.include(GitHubOrganizationPropertyTargetDefinitionSelector::name));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubOrganizationPropertyConditionTargetSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubOrganizationPropertyConditionTargetSelectorImpl::new,
                GitHubOrganizationPropertyConditionTargetSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), List.of("x"));
    }
}
