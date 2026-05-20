package com.deepspace.sleepmonitor.presentation.sound

import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.cardview.widget.CardView
import androidx.fragment.app.Fragment
import com.deepspace.sleepmonitor.R
import com.deepspace.sleepmonitor.databinding.FragmentSoundBinding

class SoundFragment : Fragment(R.layout.fragment_sound) {

    private var _binding: FragmentSoundBinding? = null
    private val binding get() = _binding!!

    private val activeColor = Color.parseColor("#1A1F40")
    private val inactiveColor = Color.parseColor("#1E2347")

    private var isPlaying = true

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentSoundBinding.bind(view)

        setupSoundCards()
        setupTimerChips()
        setupPlayButton()
    }

    private fun setupSoundCards() {
        val cards = listOf(
            binding.cardRain to "🌧 빗소리",
            binding.cardWaves to "🌊 파도",
            binding.cardForest to "🌿 숲속",
            binding.cardCampfire to "🔥 캠프파이어",
            binding.cardWind to "💨 바람",
            binding.cardThunder to "⚡ 천둥",
            binding.cardWhitenoise to "📻 백색소음",
            binding.cardNature to "🌙 자연소리"
        )

        cards.forEach { (card, _) ->
            card.setOnClickListener {
                val isActive = card.cardBackgroundColor.defaultColor == activeColor
                card.setCardBackgroundColor(
                    if (isActive) inactiveColor else activeColor
                )
                updateNowPlaying(cards)
            }
        }
    }

    private fun updateNowPlaying(cards: List<Pair<CardView, String>>) {
        val activeSounds = cards
            .filter { (card, _) ->
                card.cardBackgroundColor.defaultColor == activeColor
            }
            .map { (_, name) -> name }

        binding.tvNowPlaying.text = if (activeSounds.isEmpty()) {
            "재생 중인 사운드 없음"
        } else {
            activeSounds.joinToString(" + ") + " 재생 중"
        }
    }

    private fun setupTimerChips() {
        binding.chipGroupTimer.setOnCheckedStateChangeListener { _, checkedIds ->
            binding.tvTimerRemain.text = when {
                checkedIds.contains(R.id.chip_15)   -> "15:00"
                checkedIds.contains(R.id.chip_30)   -> "29:45"
                checkedIds.contains(R.id.chip_60)   -> "59:45"
                checkedIds.contains(R.id.chip_auto) -> "자동"
                else                                -> "--:--"
            }
        }
    }

    private fun setupPlayButton() {
        binding.btnPlayStop.setOnClickListener {
            isPlaying = !isPlaying
            if (isPlaying) {
                binding.btnPlayStop.text = "재생 중지"
                binding.btnPlayStop.backgroundTintList =
                    ColorStateList.valueOf(Color.parseColor("#4C5FD5"))
                binding.tvNowPlaying.text = "🌧 빗소리 + 🔥 캠프파이어 재생 중"
            } else {
                binding.btnPlayStop.text = "사운드 재생"
                binding.btnPlayStop.backgroundTintList =
                    ColorStateList.valueOf(Color.parseColor("#1E2347"))
                binding.tvNowPlaying.text = "재생 중지됨"
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
