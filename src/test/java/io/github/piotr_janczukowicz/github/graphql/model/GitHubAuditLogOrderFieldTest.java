package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubAuditLogOrderFieldTest extends AbstractClosedStringEnumTest<GitHubAuditLogOrderField> {

    GitHubAuditLogOrderFieldTest() {
        super(
                GitHubAuditLogOrderField.class,
                GitHubAuditLogOrderField::of,
                GitHubAuditLogOrderField::value,
                "unknown-value");
    }
}
