package com.deepspace.sleepmonitor.presentation.challenge

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.deepspace.sleepmonitor.databinding.FragmentChallengeBinding
import com.deepspace.sleepmonitor.domain.model.SleepDisplayData

class ChallengeFragment : Fragment() {

    private var _binding: FragmentChallengeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentChallengeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val data = SleepDisplayData.DUMMY
        setupProgressView(data)
        setupStreakBanner(data)
        setupCalendar(data)
    }

    private fun setupProgressView(data: SleepDisplayData) {
        val completed = data.challengeDays      // 9
        val total = data.challengeTotalDays    // 21
        val remain = total - completed
        val percent = (completed.toFloat() / total * 100).toInt()

        binding.challengeProgressView.progress = completed.toFloat() / total
        binding.challengeProgressView.centerText = "$completed/$total"
        binding.challengeProgressView.subText = "진행도"

        binding.tvChallengeDays.text = "${completed}일 완료"
        binding.tvChallengeRemain.text = "${remain}일 남음"
        binding.tvChipStreak.text = "🔥 ${data.streakDays}일 연속"
        binding.tvChipProgress.text = "${percent}% 달성"
    }

    private fun setupStreakBanner(data: SleepDisplayData) {
        binding.tvStreakBanner.text = "🔥 ${data.streakDays}일 연속"
    }

    private fun setupCalendar(data: SleepDisplayData) {
        // 이번 달 1일이 수요일(3)부터 시작한다고 가정
        val startDayOfWeek = 3  // 0=일, 1=월, ..., 6=토
        val totalDays = 31
        val completed = data.challengeDays  // 9

        val days = mutableListOf<CalendarDay>()

        // 앞쪽 빈 칸 패딩
        repeat(startDayOfWeek) {
            days.add(CalendarDay(0, DayState.EMPTY))
        }

        // 실제 날짜 채우기
        for (d in 1..totalDays) {
            val state = when {
                d < completed -> DayState.SUCCESS
                d == completed -> DayState.TODAY
                else -> DayState.FUTURE
            }
            days.add(CalendarDay(d, state))
        }

        // 7열을 채우기 위한 뒷쪽 빈 칸
        val remainder = days.size % 7
        if (remainder != 0) {
            repeat(7 - remainder) {
                days.add(CalendarDay(0, DayState.EMPTY))
            }
        }

        binding.rvCalendar.layoutManager = GridLayoutManager(requireContext(), 7)
        binding.rvCalendar.adapter = CalendarDayAdapter(days)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
