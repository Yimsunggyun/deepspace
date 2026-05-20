package com.deepspace.sleepmonitor.presentation.home

import android.content.Intent
import android.content.pm.PackageManager
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.deepspace.sleepmonitor.data.service.SleepRecordingService
import com.deepspace.sleepmonitor.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.sleepData.observe(viewLifecycleOwner) { data ->
            binding.gaugeMain.sleepTimeText = "7:42"
            binding.gaugeMain.scorePercent = 82f
            binding.tvScore.text = "82"
            binding.tvBedtime.text = "23:10"
            binding.tvWake.text = "06:52"
            binding.tvDeepSleep.text = "2h 14m"
            binding.tvLightSleep.text = "4h 22m"
            binding.tvSnoring.text = "3회"
            binding.tvStreak.text = "🔥 5일"
            binding.pbChallenge.progress = 43
        }

        checkAndRequestPermissions()
        setupSleepButton()
    }

    private fun checkAndRequestPermissions() {
        val permissions = mutableListOf<String>()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (requireContext().checkSelfPermission(
                    android.Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                permissions.add(android.Manifest.permission.POST_NOTIFICATIONS)
            }
        }

        if (requireContext().checkSelfPermission(
                android.Manifest.permission.RECORD_AUDIO
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            permissions.add(android.Manifest.permission.RECORD_AUDIO)
        }

        if (permissions.isNotEmpty()) {
            requestPermissions(permissions.toTypedArray(), 100)
        }
    }

    private fun setupSleepButton() {
        // 앱 재진입 시 버튼 상태 복원
        if (SleepRecordingService.isRunning) {
            binding.btnStartSleep.text = "수면 중지"
            binding.btnStartSleep.backgroundTintList =
                ColorStateList.valueOf(Color.parseColor("#F87171"))
        }

        binding.btnStartSleep.setOnClickListener {
            if (SleepRecordingService.isRunning) {
                // 서비스 중지
                val stopIntent = Intent(
                    requireContext(),
                    SleepRecordingService::class.java
                ).apply { action = SleepRecordingService.ACTION_STOP }
                requireContext().stopService(stopIntent)

                binding.btnStartSleep.text = "수면 시작"
                binding.btnStartSleep.backgroundTintList =
                    ColorStateList.valueOf(Color.parseColor("#4C5FD5"))
            } else {
                // 권한 확인 후 서비스 시작
                checkAndRequestPermissions()

                val sessionId = System.currentTimeMillis()
                val startIntent = Intent(
                    requireContext(),
                    SleepRecordingService::class.java
                ).apply {
                    action = SleepRecordingService.ACTION_START
                    putExtra(SleepRecordingService.EXTRA_SESSION_ID, sessionId)
                }

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    requireContext().startForegroundService(startIntent)
                } else {
                    requireContext().startService(startIntent)
                }

                binding.btnStartSleep.text = "수면 중지"
                binding.btnStartSleep.backgroundTintList =
                    ColorStateList.valueOf(Color.parseColor("#F87171"))
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
