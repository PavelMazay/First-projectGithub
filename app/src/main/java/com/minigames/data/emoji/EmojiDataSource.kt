package com.minigames.data.emoji

import android.content.Context
import com.minigames.R
import com.minigames.domain.model.EmojiTask

object EmojiDataSource {

    private data class TaskDef(
        val emoji: String,
        val optionsArrayId: Int,
        val correctIndex: Int
    )

    private val taskDefs = listOf(
        TaskDef("🍎➕🍎", R.array.emoji_task_1_options, 0),
        TaskDef("🐕➕🐕", R.array.emoji_task_2_options, 1),
        TaskDef("☀️➕🌧️", R.array.emoji_task_3_options, 0),
        TaskDef("❤️➕💔", R.array.emoji_task_4_options, 0),
        TaskDef("📱➕💻", R.array.emoji_task_5_options, 1),
        TaskDef("🍕➕🍟", R.array.emoji_task_6_options, 0),
        TaskDef("⚽➕🏀", R.array.emoji_task_7_options, 1),
        TaskDef("🎂➕🕯️", R.array.emoji_task_8_options, 1),
        TaskDef("🚗➕🛣️", R.array.emoji_task_9_options, 1),
        TaskDef("📚➕✏️", R.array.emoji_task_10_options, 1),
        TaskDef("🎵➕🎸", R.array.emoji_task_11_options, 1),
        TaskDef("🌙➕⭐", R.array.emoji_task_12_options, 1),
        TaskDef("🏠➕👨‍👩‍👧‍👦", R.array.emoji_task_13_options, 1),
        TaskDef("☕➕🍩", R.array.emoji_task_14_options, 1),
        TaskDef("🎬➕🍿", R.array.emoji_task_15_options, 0),
        TaskDef("🏖️➕☀️", R.array.emoji_task_16_options, 1),
        TaskDef("🎄➕🎁", R.array.emoji_task_17_options, 1),
        TaskDef("🐱➕🐟", R.array.emoji_task_18_options, 1),
        TaskDef("🌸➕🦋", R.array.emoji_task_19_options, 1),
        TaskDef("🚀➕🌙", R.array.emoji_task_20_options, 1),
        TaskDef("💰➕🛒", R.array.emoji_task_21_options, 1),
        TaskDef("🎮➕🕹️", R.array.emoji_task_22_options, 1),
        TaskDef("🌧️☔", R.array.emoji_task_23_options, 0),
        TaskDef("🍳🥓", R.array.emoji_task_24_options, 1),
        TaskDef("📷🌅", R.array.emoji_task_25_options, 0),
        TaskDef("🎭🎪", R.array.emoji_task_26_options, 1),
        TaskDef("🏃🏁", R.array.emoji_task_27_options, 0),
        TaskDef("🎨🖼️", R.array.emoji_task_28_options, 2),
        TaskDef("🐻🍯", R.array.emoji_task_29_options, 0),
        TaskDef("🌊🏄", R.array.emoji_task_30_options, 1),
        TaskDef("🎤🎧", R.array.emoji_task_31_options, 0),
        TaskDef("🧳✈️", R.array.emoji_task_32_options, 1),
        TaskDef("📞💬", R.array.emoji_task_33_options, 0),
        TaskDef("🥗🥤", R.array.emoji_task_34_options, 2),
        TaskDef("🐝🌸", R.array.emoji_task_35_options, 0),
        TaskDef("⚡💡", R.array.emoji_task_36_options, 1),
        TaskDef("🏋️💪", R.array.emoji_task_37_options, 0),
        TaskDef("🎂🎈", R.array.emoji_task_38_options, 1),
        TaskDef("🌻🐝", R.array.emoji_task_39_options, 0),
        TaskDef("🍂🦃", R.array.emoji_task_40_options, 1),
        TaskDef("❄️⛷️", R.array.emoji_task_41_options, 0),
        TaskDef("🐸🌿", R.array.emoji_task_42_options, 1),
        TaskDef("🦊🍇", R.array.emoji_task_43_options, 0),
        TaskDef("🐳🌊", R.array.emoji_task_44_options, 1),
        TaskDef("🦁👑", R.array.emoji_task_45_options, 0),
        TaskDef("🐘🌴", R.array.emoji_task_46_options, 1),
        TaskDef("🐧❄️", R.array.emoji_task_47_options, 0),
        TaskDef("🦉🌙", R.array.emoji_task_48_options, 1),
        TaskDef("🍎📖", R.array.emoji_task_49_options, 2),
        TaskDef("🔬🧪", R.array.emoji_task_50_options, 0),
        TaskDef("✍️📝", R.array.emoji_task_51_options, 1),
        TaskDef("🗺️🧭", R.array.emoji_task_52_options, 0),
        TaskDef("🏺🏛️", R.array.emoji_task_53_options, 1),
        TaskDef("🎪🎢", R.array.emoji_task_54_options, 0),
        TaskDef("🍿📺", R.array.emoji_task_55_options, 1),
        TaskDef("🎧🎶", R.array.emoji_task_56_options, 0),
        TaskDef("📱💬", R.array.emoji_task_57_options, 1),
        TaskDef("🖥️⌨️", R.array.emoji_task_58_options, 0),
        TaskDef("🛋️📺", R.array.emoji_task_59_options, 1),
        TaskDef("🚿🛁", R.array.emoji_task_60_options, 0),
        TaskDef("🛏️😴", R.array.emoji_task_61_options, 1),
        TaskDef("🍳☕", R.array.emoji_task_62_options, 0),
        TaskDef("🌙🦉", R.array.emoji_task_63_options, 1),
        TaskDef("🥪🍎", R.array.emoji_task_64_options, 0),
        TaskDef("🍽️🕯️", R.array.emoji_task_65_options, 1),
        TaskDef("🎁🎉", R.array.emoji_task_66_options, 0),
        TaskDef("💍💒", R.array.emoji_task_67_options, 1),
        TaskDef("🎓🎉", R.array.emoji_task_68_options, 0),
        TaskDef("🏥💊", R.array.emoji_task_69_options, 1),
        TaskDef("🚑🚨", R.array.emoji_task_70_options, 0),
        TaskDef("🚒🔥", R.array.emoji_task_71_options, 1),
        TaskDef("👮🚔", R.array.emoji_task_72_options, 0),
        TaskDef("🧑‍🚀🛸", R.array.emoji_task_73_options, 1),
        TaskDef("👨‍🍳👩‍🍳", R.array.emoji_task_74_options, 0),
        TaskDef("🎬🎥", R.array.emoji_task_75_options, 1),
        TaskDef("📰📱", R.array.emoji_task_76_options, 0),
        TaskDef("🔐🔑", R.array.emoji_task_77_options, 1),
        TaskDef("⏰🛎️", R.array.emoji_task_78_options, 0),
        TaskDef("🧸🛏️", R.array.emoji_task_79_options, 1),
        TaskDef("🌈☀️", R.array.emoji_task_80_options, 0),
        TaskDef("🌪️🏠", R.array.emoji_task_81_options, 1),
        TaskDef("🌋🔥", R.array.emoji_task_82_options, 0),
        TaskDef("🏔️⛰️", R.array.emoji_task_83_options, 1),
        TaskDef("🏜️🐪", R.array.emoji_task_84_options, 0),
        TaskDef("🐙🦑", R.array.emoji_task_85_options, 1),
        TaskDef("🐠🐡", R.array.emoji_task_86_options, 0),
        TaskDef("🦀🏖️", R.array.emoji_task_87_options, 1),
        TaskDef("🦞🍽️", R.array.emoji_task_88_options, 0),
        TaskDef("🍣🥢", R.array.emoji_task_89_options, 1),
        TaskDef("🍜🥡", R.array.emoji_task_90_options, 0),
        TaskDef("🥟🍲", R.array.emoji_task_91_options, 1),
        TaskDef("🍰🍮", R.array.emoji_task_92_options, 0),
        TaskDef("🍦☀️", R.array.emoji_task_93_options, 1),
        TaskDef("🍩☕", R.array.emoji_task_94_options, 0),
        TaskDef("🥐🧈", R.array.emoji_task_95_options, 1),
        TaskDef("🍇🍷", R.array.emoji_task_96_options, 0),
        TaskDef("🍺🥤", R.array.emoji_task_97_options, 1),
        TaskDef("🧋🍵", R.array.emoji_task_98_options, 0),
        TaskDef("🎲🃏", R.array.emoji_task_99_options, 1),
        TaskDef("🧩📦", R.array.emoji_task_100_options, 0)
    )

    fun getTasks(context: Context, count: Int): List<EmojiTask> =
        taskDefs.shuffled().take(count).map { def ->
            val options = context.resources.getStringArray(def.optionsArrayId).toList().shuffled()
            val correctAnswer = context.resources.getStringArray(def.optionsArrayId)[def.correctIndex]
            val correctIndex = options.indexOfFirst {
                it.equals(correctAnswer, ignoreCase = true)
            }.coerceAtLeast(0)
            EmojiTask(
                emoji = def.emoji,
                correctAnswer = options[correctIndex],
                options = options,
                correctIndex = correctIndex
            )
        }
}
