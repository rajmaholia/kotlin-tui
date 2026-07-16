package com.qraftin.tui.view

class Dialog(val message : String) : View() {
    override val autoClose: Boolean = true

    var userAction : Boolean = false
    override fun draw() {
        val dialogWidth = message.length + 4 // 2 padding and 2 |
        viewWidth = dialogWidth

        drawRow("-".repeat(dialogWidth))
        drawRow("| $message |")
        drawRow("-".repeat(dialogWidth))
    }

    override fun onCommand(command: String) {
        userAction =  when (command) {
            "Y" -> true
            else -> false
        }
    }

    override fun open() {
        Navigator.nesting++
        draw()
        inputListener()
        Navigator.nesting--
    }

    override fun inputListener() {
        drawRow("| No | Yes[Y] | > " , false)
        val input = readln().trim()
        drawRow("-".repeat(viewWidth))

        onCommand(input)
    }
}