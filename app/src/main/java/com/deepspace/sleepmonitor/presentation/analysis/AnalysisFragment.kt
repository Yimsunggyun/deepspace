package com.deepspace.sleepmonitor.presentation.analysis

import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.deepspace.sleepmonitor.R
import com.deepspace.sleepmonitor.databinding.FragmentAnalysisBinding
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.components.LimitLine
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.*
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter

class AnalysisFragment : Fragment(R.layout.fragment_analysis) {

    private var _binding: FragmentAnalysisBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentAnalysisBinding.bind(view)

        setupBarChart()
        setupPieCharts()
    }

    private fun setupBarChart() {
        val sleepHours = floatArrayOf(6.5f, 7.2f, 8.1f, 5.8f, 7.5f, 6.9f, 7.7f)
        val labels = listOf("일", "월", "화", "수", "목", "금", "토")
        val barColors = listOf(
            Color.parseColor("#4C5FD5"),
            Color.parseColor("#4C5FD5"),
            Color.parseColor("#A78BFA"),
            Color.parseColor("#F87171"),
            Color.parseColor("#4C5FD5"),
            Color.parseColor("#818CF8"),
            Color.parseColor("#38BDF8")
        )

        val entries = sleepHours.mapIndexed { i, v -> BarEntry(i.toFloat(), v) }
        val dataSet = BarDataSet(entries, "수면 시간").apply {
            colors = barColors
            setDrawValues(true)
            valueTextColor = Color.parseColor("#9CA3AF")
            valueTextSize = 9f
        }

        binding.barChartSleep.apply {
            data = BarData(dataSet).apply { barWidth = 0.6f }
            description.isEnabled = false
            legend.isEnabled = false
            setDrawGridBackground(false)
            setBackgroundColor(Color.TRANSPARENT)

            xAxis.apply {
                valueFormatter = IndexAxisValueFormatter(labels)
                position = XAxis.XAxisPosition.BOTTOM
                setDrawGridLines(false)
                textColor = Color.parseColor("#9CA3AF")
                textSize = 11f
                granularity = 1f
            }

            axisLeft.apply {
                axisMinimum = 0f
                axisMaximum = 10f
                textColor = Color.parseColor("#9CA3AF")
                gridColor = Color.parseColor("#2A2F5A")
                val limitLine = LimitLine(7.4f, "평균").apply {
                    lineColor = Color.parseColor("#818CF8")
                    lineWidth = 1.5f
                    enableDashedLine(10f, 5f, 0f)
                    textColor = Color.parseColor("#818CF8")
                    textSize = 10f
                }
                addLimitLine(limitLine)
            }

            axisRight.isEnabled = false
            animateY(800)
            invalidate()
        }
    }

    private fun setupPieChart(
        chart: PieChart,
        percent: Float,
        color: String,
        label: String
    ) {
        val mainColor = Color.parseColor(color)
        val bgColor = Color.parseColor("#1E2347")

        val entries = listOf(
            PieEntry(percent, label),
            PieEntry(100f - percent, "")
        )

        val dataSet = PieDataSet(entries, "").apply {
            colors = listOf(mainColor, bgColor)
            setDrawValues(false)
            sliceSpace = 0f
        }

        chart.apply {
            data = PieData(dataSet)
            description.isEnabled = false
            legend.isEnabled = false
            isDrawHoleEnabled = true
            holeRadius = 70f
            transparentCircleRadius = 72f
            setHoleColor(Color.TRANSPARENT)
            setTransparentCircleColor(Color.TRANSPARENT)
            centerText = "${percent.toInt()}%"
            setCenterTextColor(mainColor)
            setCenterTextSize(14f)
            setBackgroundColor(Color.TRANSPARENT)
            setTouchEnabled(false)
            animateXY(1000, 1000)
            invalidate()
        }
    }

    private fun setupPieCharts() {
        setupPieChart(binding.pieDeepSleep, 31f, "#818CF8", "깊은잠")
        setupPieChart(binding.pieLightSleep, 59f, "#38BDF8", "얕은잠")
        setupPieChart(binding.pieAwake, 8f, "#FBBF24", "깨어있음")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
