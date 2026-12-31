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
    private static final String PROJECT_DEPRECATION =
        "The SigningExtension.project property has been deprecated. " +
            "This is scheduled to be removed in Gradle 10. " +
            "Use the owning project directly instead. " +
            "Consult the upgrading guide for further information: https://docs.gradle.org/current/userguide/upgrading_version_9.html#deprecated_signing_extension_project"

    def "reading the signing extension project using #access is deprecated"() {
        given:
        buildFile """
            plugins {
                id 'signing'
            }

            def owningProject = project
            ${usage}
        """

        expect:
        executer.expectDocumentedDeprecationWarning(PROJECT_DEPRECATION)
        succeeds("help")
        outputContains("Same project: true")

        where:
        access                   | usage
        "signing.project"        | 'println "Same project: " + signing.project.is(owningProject)'
        "signing.getProject()"   | 'println "Same project: " + signing.getProject().is(owningProject)'
        "project inside signing" | 'signing { println "Same project: " + project.is(owningProject) }'
    }

    def "reading project inside the Kotlin signing block is deprecated"() {
        given:
        buildKotlinFile << """
            plugins {
                signing
            }

            val owningProject = project
            signing {
                println("Same project: " + (project === owningProject))
            }
        """

        expect:
        executer.expectDocumentedDeprecationWarning(PROJECT_DEPRECATION)
        succeeds("help")
        outputContains("Same project: true")
    }
}
