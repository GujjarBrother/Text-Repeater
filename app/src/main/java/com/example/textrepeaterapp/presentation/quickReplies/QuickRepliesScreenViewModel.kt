package com.example.textrepeaterapp.presentation.quickReplies

import androidx.lifecycle.ViewModel
import com.example.textrepeaterapp.R
import com.example.textrepeaterapp.domain.models.History
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class QuickRepliesScreenState(
    val quickRepliesTabsList: List<Int>? = emptyList(),
    val loveList: List<History>? = emptyList(),
    val funnyList: List<History>? = emptyList(),
    val goodMorningList: List<History>? = emptyList(),
    val goodNightList: List<History>? = emptyList(),
    val motivationList: List<History>? = emptyList(),
    val friendshipList: List<History>? = emptyList(),
    val sorryList: List<History>? = emptyList(),
    val thankYouList: List<History>? = emptyList(),
    val birthdayList: List<History>? = emptyList(),
    val islamicList: List<History>? = emptyList(),
    val dailyList: List<History>? = emptyList()
)

val tabsList = listOf(
    R.string.love_text,
    R.string.funny_text,
    R.string.good_morning_text,
    R.string.good_night_text,
    R.string.motivation_text,
    R.string.friendship_text,
    R.string.sorry_text,
    R.string.thank_you_text,
    R.string.birthday_text,
    R.string.islamic_text,
    R.string.daily_text
)
val loveList = listOf(
    History(repeatText = R.string.i_love_you_text, repeatCount = R.string.x100_repeat_count_text),
    History(repeatText = R.string.miss_you_so_much_text, repeatCount = R.string.x120_repeat_count_text),
    History(repeatText = R.string.you_mean_everything_to_me_text, repeatCount = R.string.x150_repeat_count_text),
    History(repeatText = R.string.thinking_about_you_text, repeatCount = R.string.x100_repeat_count_text),
    History(repeatText = R.string.forever_yours_text, repeatCount = R.string.x180_repeat_count_text)
)
val funnyList = listOf(
    History(repeatText = R.string.i_am_not_lazy_i_am_on_energy_saving_mode_text, repeatCount = R.string.x300_repeat_count_text),
    History(repeatText = R.string.i_was_going_to_be_productive_today_then_netflix_happened_text, repeatCount = R.string.x310_repeat_count_text),
    History(repeatText = R.string.my_brain_has_too_many_tabs_open_text, repeatCount = R.string.x320_repeat_count_text),
    History(repeatText = R.string.i_need_a_six_month_vacation_twice_a_year_text, repeatCount = R.string.x330_repeat_count_text),
    History(repeatText = R.string.i_am_not_short_i_am_just_concentrated_awesome_text, repeatCount = R.string.x340_repeat_count_text),
    History(repeatText = R.string.if_sleeping_was_a_job_i_d_be_a_billionaire_text, repeatCount = R.string.x350_repeat_count_text),
    History(repeatText = R.string.i_am_not_ignoring_you_i_am_just_busy_doing_nothing_text, repeatCount = R.string.x360_repeat_count_text),
    History(repeatText = R.string.my_phone_battery_lasts_longer_than_my_motivation_text, repeatCount = R.string.x370_repeat_count_text),
    History(repeatText = R.string.i_am_99_percent_sure_i_am_awesome_text, repeatCount = R.string.x380_repeat_count_text),
    History(repeatText = R.string.life_is_short_smile_while_you_still_have_teeth_text, repeatCount = R.string.x390_repeat_count_text)
)
val goodMorningList = listOf(
    History(repeatText = R.string.good_morning_quick_reply_text, repeatCount = R.string.x100_repeat_count_text),
    History(repeatText = R.string.rise_and_shine_text, repeatCount = R.string.x120_repeat_count_text),
    History(repeatText = R.string.have_a_beautiful_day_text, repeatCount = R.string.x150_repeat_count_text),
    History(repeatText = R.string.morning_sunshine_text, repeatCount = R.string.x130_repeat_count_text),
    History(repeatText = R.string.start_your_day_with_smile_text, repeatCount = R.string.x140_repeat_count_text)
)
val goodNightList = listOf(
    History(repeatText = R.string.good_night_quick_reply_text, repeatCount = R.string.x100_repeat_count_text),
    History(repeatText = R.string.sweet_dreams_text, repeatCount = R.string.x120_repeat_count_text),
    History(repeatText = R.string.sleep_well_text, repeatCount = R.string.x140_repeat_count_text),
    History(repeatText = R.string.night_night_text, repeatCount = R.string.x110_repeat_count_text),
    History(repeatText = R.string.dream_big_tonight_text, repeatCount = R.string.x130_repeat_count_text)
)
val motivationList = listOf(
    History(repeatText = R.string.never_give_up_text, repeatCount = R.string.x150_repeat_count_text),
    History(repeatText = R.string.stay_strong_text, repeatCount = R.string.x160_repeat_count_text),
    History(repeatText = R.string.believe_in_yourself_text, repeatCount = R.string.x180_repeat_count_text),
    History(repeatText = R.string.keep_going_text, repeatCount = R.string.x170_repeat_count_text),
    History(repeatText = R.string.you_can_do_it_text, repeatCount = R.string.x200_repeat_count_text)
)
val friendshipList = listOf(
    History(repeatText = R.string.best_friends_forever_text, repeatCount = R.string.x150_repeat_count_text),
    History(repeatText = R.string.lucky_to_have_you_as_friend_text, repeatCount = R.string.x140_repeat_count_text),
    History(repeatText = R.string.true_friends_are_precious_text, repeatCount = R.string.x160_repeat_count_text),
    History(repeatText = R.string.friends_for_life_text, repeatCount = R.string.x150_repeat_count_text),
    History(repeatText = R.string.you_are_my_best_buddy_text, repeatCount = R.string.x170_repeat_count_text)
)
val sorryList = listOf(
    History(repeatText = R.string.i_am_really_sorry_text, repeatCount = R.string.x120_repeat_count_text),
    History(repeatText = R.string.please_forgive_me_text, repeatCount = R.string.x130_repeat_count_text),
    History(repeatText = R.string.my_mistake_sorry_text, repeatCount = R.string.x140_repeat_count_text),
    History(repeatText = R.string.i_did_not_mean_it_text, repeatCount = R.string.x110_repeat_count_text)
)
val thankYouList = listOf(
    History(repeatText = R.string.thank_you_so_much_text, repeatCount = R.string.x120_repeat_count_text),
    History(repeatText = R.string.really_appreciate_it_text, repeatCount = R.string.x140_repeat_count_text),
    History(repeatText = R.string.thanks_a_lot_text, repeatCount = R.string.x130_repeat_count_text),
    History(repeatText = R.string.grateful_for_your_help_text, repeatCount = R.string.x150_repeat_count_text)
)
val birthdayList = listOf(
    History(repeatText = R.string.happy_birthday_text, repeatCount = R.string.x200_repeat_count_text),
    History(repeatText = R.string.many_happy_returns_text, repeatCount = R.string.x180_repeat_count_text),
    History(repeatText = R.string.have_an_amazing_birthday_text, repeatCount = R.string.x170_repeat_count_text),
    History(repeatText = R.string.wish_you_long_life_text, repeatCount = R.string.x160_repeat_count_text)
)
val islamicList = listOf(
    History(repeatText = R.string.jumma_mubarak_text, repeatCount = R.string.x150_repeat_count_text),
    History(repeatText = R.string.ALLAH_bless_you_text, repeatCount = R.string.x160_repeat_count_text),
    History(repeatText = R.string.MASHALLAH_text, repeatCount = R.string.x120_repeat_count_text),
    History(repeatText = R.string.alhamdulillah_text, repeatCount = R.string.x140_repeat_count_text)
)
val dailyList = listOf(
    History(repeatText = R.string.how_are_you_text, repeatCount = R.string.x100_repeat_count_text),
    History(repeatText = R.string.what_are_you_doing_text, repeatCount = R.string.x110_repeat_count_text),
    History(repeatText = R.string.lets_talk_text, repeatCount = R.string.x120_repeat_count_text),
    History(repeatText = R.string.long_time_no_see_text, repeatCount = R.string.x130_repeat_count_text),
    History(repeatText = R.string.all_good_on_your_side_text, repeatCount = R.string.x210_repeat_count_text),
    History(repeatText = R.string.just_checking_in_text, repeatCount = R.string.x220_repeat_count_text),
    History(repeatText = R.string.busy_or_free_text, repeatCount = R.string.x230_repeat_count_text),
    History(repeatText = R.string.hope_you_are_doing_well_text, repeatCount = R.string.x150_repeat_count_text),
    History(repeatText = R.string.hi_jaan_text, repeatCount = R.string.x150_repeat_count_text)
)

class QuickRepliesScreenViewModel : ViewModel() {

    private val _state = MutableStateFlow(value = QuickRepliesScreenState())
    val state = _state.asStateFlow()

    init {
        _state.update {
            it.copy(
                quickRepliesTabsList = tabsList,
                loveList = loveList,
                funnyList = funnyList,
                goodMorningList = goodMorningList,
                goodNightList = goodNightList,
                motivationList = motivationList,
                friendshipList = friendshipList,
                sorryList = sorryList,
                thankYouList = thankYouList,
                birthdayList = birthdayList,
                islamicList = islamicList,
                dailyList = dailyList
            )
        }
    }
}