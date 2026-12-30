/*
 * Copyright 2026 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.gradle.plugins.signing

import org.gradle.integtests.fixtures.AbstractIntegrationSpec

class SigningProjectDeprecationIntegrationTest extends AbstractIntegrationSpec {
    def "reading the signing extension project using #access is deprecated"() {
        given:
        buildFile """
            plugins {
                id 'signing'
            }

            assert ${access}.is(project)
        """

        expect:
        executer.expectDocumentedDeprecationWarning(
            "The SigningExtension.project property has been deprecated. " +
                "This is scheduled to be removed in Gradle 10. " +
                "Use the owning project directly instead. " +
                "Consult the upgrading guide for further information: https://docs.gradle.org/current/userguide/upgrading_version_9.html#deprecated_signing_extension_project"
        )
        succeeds("help")

        where:
        access << ['signing.project', 'signing.getProject()']
    }
}
