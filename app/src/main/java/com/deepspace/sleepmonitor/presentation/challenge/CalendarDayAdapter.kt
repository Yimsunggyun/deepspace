package com.deepspace.sleepmonitor.presentation.challenge

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.deepspace.sleepmonitor.databinding.ItemCalendarDayBinding

enum class DayState {
    EMPTY,      // 빈 칸 (월 시작 전 패딩)
    FUTURE,     // 아직 오지 않은 날
    SUCCESS,    // 달성 완료
    FAIL,       // 미달성
    TODAY       // 오늘
}

data class CalendarDay(
    val dayNumber: Int,   // 0 = 빈 칸
    val state: DayState
)

class CalendarDayAdapter(
    private val days: List<CalendarDay>
) : RecyclerView.Adapter<CalendarDayAdapter.DayViewHolder>() {

    inner class DayViewHolder(
        private val binding: ItemCalendarDayBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(day: CalendarDay) {
            if (day.state == DayState.EMPTY) {
                binding.tvDayNum.text = ""
                binding.vDayBg.setBackgroundColor(Color.TRANSPARENT)
                binding.tvDayNum.setBackgroundColor(Color.TRANSPARENT)
                return
            }

            binding.tvDayNum.text = day.dayNumber.toString()

            when (day.state) {
                DayState.SUCCESS -> {
                    binding.vDayBg.setBackgroundColor(Color.parseColor("#818CF8"))
                    binding.tvDayNum.setTextColor(Color.WHITE)
                    binding.tvDayNum.setBackgroundColor(Color.TRANSPARENT)
                }
                DayState.FAIL -> {
                    binding.vDayBg.setBackgroundColor(Color.parseColor("#2A2F5A"))
                    binding.tvDayNum.setTextColor(Color.parseColor("#F87171"))
                    binding.tvDayNum.setBackgroundColor(Color.TRANSPARENT)
                }
                DayState.TODAY -> {
                    binding.vDayBg.setBackgroundColor(Color.parseColor("#A78BFA"))
                    binding.tvDayNum.setTextColor(Color.WHITE)
                    binding.tvDayNum.setBackgroundColor(Color.TRANSPARENT)
                }
                DayState.FUTURE -> {
                    binding.vDayBg.setBackgroundColor(Color.parseColor("#141836"))
                    binding.tvDayNum.setTextColor(Color.parseColor("#4B5280"))
                    binding.tvDayNum.setBackgroundColor(Color.TRANSPARENT)
                }
                else -> {}
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DayViewHolder {
        val binding = ItemCalendarDayBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return DayViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DayViewHolder, position: Int) {
        holder.bind(days[position])
    }

    override fun getItemCount() = days.size
}
