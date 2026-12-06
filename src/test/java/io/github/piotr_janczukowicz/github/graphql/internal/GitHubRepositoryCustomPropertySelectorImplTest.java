package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCustomPropertyValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCustomPropertyValueType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCustomPropertyValuesEditableBy;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryCustomPropertySelectorImplTest {

    private static final String RESPONSE = "{" + "\"allowedValues\":[\"x\"]" + "," + "\"defaultValue\":\"text\"" + ","
            + "\"description\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"propertyName\":\"x\"" + "," + "\"regex\":\"x\""
            + "," + "\"requireExplicitValues\":true" + "," + "\"required\":true" + ","
            + "\"source\":{\"__typename\": \"Enterprise\", \"avatarUrl\": \"x\"}" + ","
            + "\"valueType\":\"MULTI_SELECT\"" + "," + "\"valuesEditableBy\":\"ORG_ACTORS\"" + "}";

    private static List<Object> readWithArguments(final GitHubRepositoryCustomPropertySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allowedValues());
        values.add(selector.defaultValue());
        values.add(selector.description());
        values.add(selector.id());
        values.add(selector.propertyName());
        values.add(selector.regex());
        values.add(selector.requireExplicitValues());
        values.add(selector.required());
        values.add(selector.source(
                child -> child.on(GitHubEnterpriseSelector.class, GitHubEnterpriseSelector::avatarUrl)));
        values.add(selector.valueType());
        values.add(selector.valuesEditableBy());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRepositoryCustomPropertySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubRepositoryCustomPropertySelectorImpl::new,
                GitHubRepositoryCustomPropertySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        List.of("x"),
                        GitHubCustomPropertyValue.of("text"),
                        "x",
                        "x",
                        "x",
                        "x",
                        true,
                        true,
                        "x",
                        GitHubCustomPropertyValueType.MULTI_SELECT,
                        GitHubRepositoryCustomPropertyValuesEditableBy.ORG_ACTORS);
    }
}
