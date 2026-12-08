package com.dapsom.buildlogic

import com.android.build.api.dsl.Lint

/**
 * Regras de Lint comuns. Avisos viram erro, exceto os que só informam
 * versões mais novas: atualizações seguem o fluxo próprio (Renovate).
 */
internal fun Lint.configureDapsomLint() {
    abortOnError = true
    warningsAsErrors = true
    checkDependencies = true
    disable +=
        setOf(
            "GradleDependency",
            "AndroidGradlePluginVersion",
            "NewerVersionAvailable",
            "OldTargetApi",
        )
}
