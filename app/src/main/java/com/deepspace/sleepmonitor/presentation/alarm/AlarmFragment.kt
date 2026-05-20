package com.deepspace.sleepmonitor.presentation.alarm

import android.app.TimePickerDialog
import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.deepspace.sleepmonitor.R
import com.deepspace.sleepmonitor.databinding.FragmentAlarmBinding
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter

class AlarmFragment : Fragment(R.layout.fragment_alarm) {

    private var _binding: FragmentAlarmBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentAlarmBinding.bind(view)

        setupLineChart()
        setupControls()
    }

    private fun setupLineChart() {
        val entries = listOf(
            Entry(0f, 0.8f), Entry(1f, 0.3f),
            Entry(2f, 0.1f), Entry(3f, 0.05f),
            Entry(4f, 0.15f), Entry(5f, 0.45f),
            Entry(6f, 0.2f), Entry(7f, 0.05f),
            Entry(8f, 0.6f), Entry(9f, 0.85f)
        )

        val dataSet = LineDataSet(entries, "수면 깊이").apply {
            color = Color.parseColor("#818CF8")
            setCircleColor(Color.parseColor("#818CF8"))
            circleRadius = 3f
            lineWidth = 2f
            setDrawFilled(true)
            fillColor = Color.parseColor("#818CF8")
            fillAlpha = 40
            mode = LineDataSet.Mode.CUBIC_BEZIER
            setDrawValues(false)
        }

        val xLabels = listOf(
            "23:30", "", "01:00", "", "02:30",
            "", "04:00", "", "05:30", "06:30"
        )

        binding.lineChartSleep.apply {
            data = LineData(dataSet)
            description.isEnabled = false
            legend.isEnabled = false
            setBackgroundColor(Color.TRANSPARENT)
            setDrawGridBackground(false)
            setTouchEnabled(false)

            xAxis.apply {
                position = XAxis.XAxisPosition.BOTTOM
                setDrawGridLines(false)
                textColor = Color.parseColor("#4B5280")
                textSize = 9f
                valueFormatter = IndexAxisValueFormatter(xLabels)
                granularity = 1f
            }

            axisLeft.apply {
                isInverted = true
                axisMinimum = 0f
                axisMaximum = 1f
                setDrawGridLines(true)
                gridColor = Color.parseColor("#2A2F5A")
                textColor = Color.TRANSPARENT
            }

            axisRight.isEnabled = false
            animateX(800)
            invalidate()
        }
    }

    private fun setupControls() {
        binding.seekbarRange.setOnSeekBarChangeListener(
            object : android.widget.SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(
                    seekBar: android.widget.SeekBar?,
                    progress: Int,
                    fromUser: Boolean
                ) {
                    binding.tvRangeValue.text = "${progress}분 전부터"
                }
                override fun onStartTrackingTouch(seekBar: android.widget.SeekBar?) {}
                override fun onStopTrackingTouch(seekBar: android.widget.SeekBar?) {}
            }
        )

        binding.btnChangeTime.setOnClickListener {
            TimePickerDialog(
                requireContext(),
                { _, hour, minute ->
                    val amPm = if (hour < 12) "AM" else "PM"
                    val displayHour = when {
                        hour == 0 -> 12
                        hour > 12 -> hour - 12
                        else -> hour
                    }
                    binding.tvAlarmTime.text =
                        String.format("%02d:%02d", displayHour, minute)
                },
                6, 30, false
            ).show()
        }

        binding.switchSmartAlarm.setOnCheckedChangeListener { _, isChecked ->
            binding.tvAlarmStatus.text =
                if (isChecked) "스마트 알람 활성화됨"
                else "일반 알람 모드"
            binding.tvAlarmStatus.setTextColor(
                if (isChecked) Color.parseColor("#34D399")
                else Color.parseColor("#9CA3AF")
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
