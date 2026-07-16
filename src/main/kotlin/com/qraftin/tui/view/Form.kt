package com.qraftin.tui.view

data class FormField(val name: String, val type: FieldType)

enum class FieldType {
    INTEGER {
        override fun validate(value: String): Boolean {
            return value.matches(Regex("^[+-]?[0-9]+$"))
        }
    },
    DOUBLE {
        override fun validate(value: String): Boolean {
            val value = value.toDoubleOrNull() ?: return false
            return true
        }
    },
    BOOLEAN {
        override fun validate(value: String): Boolean {
            return value.trim().toBooleanStrictOrNull() ?: false
        }
    },
    TEXT {
        override fun validate(value: String): Boolean {
            return true
        }
    },
    URL {
        override fun validate(value: String): Boolean {
            return value.matches(Regex("^(https?://)?([a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,}(:\\d+)?(/.*)?$"))
        }
    };
    abstract fun validate(value: String): Boolean
}

abstract class Form : View() {
    abstract val title: String
    abstract val fields : List<FormField>
    val formData : MutableMap<String, String> = mutableMapOf<String , String>()

    override fun draw() {
        val maxLeftColumnLength = (fields.map {it.name.length}).max()
        val estMaxColumnLength = 2 * maxLeftColumnLength + 3 + 2 //3 paddings 2 separators
        drawHeader(estMaxColumnLength)
        var i = 0
        while(i < fields.size) {
            val field = fields[i]
            drawRow("| %-${maxLeftColumnLength}s | " .format(field.name), false)
            val value = readln().trim()

            if(value.isNotBlank() && field.type.validate(value)) {
               formData[field.name] = value
                i++
            } else {
                drawRow("| ⚠\uFE0F Invalid ${field.type.name}")
            }
        }
        drawRow("-".repeat(estMaxColumnLength))
    }

    private fun drawHeader(estMaxColumnLength: Int) {
        drawRow("-".repeat(estMaxColumnLength))
        drawRow("| %-${estMaxColumnLength - 4}s |".format(title))
        drawRow("-".repeat(estMaxColumnLength))
    }
}