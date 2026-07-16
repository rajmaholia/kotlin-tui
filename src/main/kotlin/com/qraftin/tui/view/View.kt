package com.qraftin.tui.view


abstract class View {

    protected var viewWidth = 0

    open val autoClose: Boolean = true

    abstract fun draw()
    open fun onCommand(command: String) {}
    open fun close() {}
    open fun onClose() : Boolean {
        return true
    }

    open fun open() {
        Navigator.next(this)
        inputListener()
        Navigator.back()
    }

    open fun inputListener() {
        if(autoClose) return

        while(true) {
            drawRow("| > ", false)
            val command = readln().trim()

            if(command == "x" && onClose()) break

            onCommand(command)
        }
    }


    fun drawRow(row : String , newLine: Boolean = true) {
        val eol = if (newLine) "\n" else ""
        indent()
        print(row + eol)
    }

    fun indent() {
        print("\t".repeat(Navigator.nesting))
    }
}