package io.github.mangi.eta.ui.app

/**
 * 聊天输入框斜杠命令解析器。
 *
 * 支持不经模型直接执行的快捷会话控制命令：
 * - `/new` 或 `/clear`：新建会话
 * - `/rename <新名称>`：重命名当前会话
 * - `/fluid on|off`：开启或降级流体云实时通知（`off` 为降级为普通通知）
 * - `/status`：查看当前会话消息数与流体云通知模式
 * - `/help`：列出全部可用斜杠命令
 */
internal data class ParsedSlashCommand(
    val name: String,
    val argument: String,
)

internal object AgentSlashCommands {

    const val NEW = "new"
    const val CLEAR = "clear"
    const val RENAME = "rename"
    const val FLUID = "fluid"
    const val STATUS = "status"
    const val HELP = "help"

    private val knownNames = setOf(NEW, CLEAR, RENAME, FLUID, STATUS, HELP)

    fun parse(raw: String): ParsedSlashCommand? {
        val trimmed = raw.trim()
        if (!trimmed.startsWith("/") || trimmed.length < 2) return null
        val body = trimmed.substring(1)
        val splitIndex = body.indexOfFirst { it.isWhitespace() }
        val name = (if (splitIndex < 0) body else body.substring(0, splitIndex)).lowercase()
        if (name !in knownNames) return null
        val arg = if (splitIndex < 0) "" else body.substring(splitIndex + 1).trim()
        return ParsedSlashCommand(name = name, argument = arg)
    }

    fun helpText(): String = listOf(
        "/new 或 /clear — 新建会话",
        "/rename <名称> — 重命名当前会话",
        "/fluid on|off — 开启/降级流体云通知",
        "/status — 查看当前会话与通知状态",
        "/help — 显示此帮助",
    ).joinToString("\n")
}
