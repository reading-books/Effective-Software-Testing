package ch2

object SubstringsBetween {

    fun substringBetween(
        str: String?,
        open: String?,
        close: String?,
    ): List<String>? {
        if (str == null || open == null || close == null) return null

        if (str.isEmpty()) return emptyList()

        val strLen = str.length
        val closeLen = close.length
        val openLen = open.length
        val list = arrayListOf<String>()
        var pos = 0

        while (pos < strLen - closeLen) {
            var start = str.indexOf(open, pos)

            if (start < 0) break

            start += openLen
            val end = str.indexOf(close, start)
            if (end < 0) break

            list.add(str.substring(start, end))
            pos = end + closeLen
        }

        if (list.isEmpty()) return null

        return list
    }
}