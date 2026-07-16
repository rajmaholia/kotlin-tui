package com.qraftin.tui.view

data class MenuItem(val title : String , val command : String )

abstract  class Menu : View() {
    abstract val title: String
    abstract val items: List<MenuItem>
    override val autoClose: Boolean = false

    private fun getMenuItems() : List<MenuItem> {
        return items + listOf(MenuItem("Close",  "x"))
    }

    override fun draw() {
        val maxColumnLengths = getMaxColumnWidths()
        val separator = "|"
        val totalSeparatorWidth = 3 * separator.length
        val padding = 1
        val totalPadding = padding * 4
        val totalMenuWidth = totalSeparatorWidth + totalPadding + maxColumnLengths.first() + maxColumnLengths.last()

        val mn = menuHeader(totalMenuWidth)
        drawRow(mn)
        //  println("$separator %-${maxColumnLengths.first()}s $separator %-${maxColumnLengths.last()}s $separator".format("Action", "Command"))
        for (item in getMenuItems())
            drawRow(
                "$separator %-${maxColumnLengths.first()}s $separator %-${maxColumnLengths.last()}s $separator".format(
                    item.title,
                    item.command
                )
            )
        drawRow("-".repeat(totalMenuWidth))
    }

    private fun menuHeader(menuWidth : Int) : String {
            val menuTitleLength = title.length
            val mandatoryDecorationLength = 4
            val maximumTitleLength = menuWidth - mandatoryDecorationLength //2 for - , and 2 for ]

            if(menuTitleLength <= maximumTitleLength) {
                val remL = menuWidth - menuTitleLength - mandatoryDecorationLength
                return "-[$title]-"+"-".repeat(remL)
            } else {
                val remainingTitleLength = maximumTitleLength - 3 // for 3 dot
                return "-[${title.substring(0, remainingTitleLength) + "..."}]-"
            }
    }

    private fun getMaxColumnWidths(): List<Int> {
        var maxColumn1 = 0
        var maxColumn2 = 0

        for (item in items) {
            if (item.title.length > maxColumn1) maxColumn1 = item.title.length
            if (item.command.length > maxColumn2) maxColumn2 = item.command.length
        }
        return listOf(maxColumn1, maxColumn2)
    }
}