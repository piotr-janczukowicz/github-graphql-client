package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubVerifiableDomainOrderFieldTest extends AbstractClosedStringEnumTest<GitHubVerifiableDomainOrderField> {

    GitHubVerifiableDomainOrderFieldTest() {
        super(
                GitHubVerifiableDomainOrderField.class,
                GitHubVerifiableDomainOrderField::of,
                GitHubVerifiableDomainOrderField::value,
                "unknown-value");
    }
}
