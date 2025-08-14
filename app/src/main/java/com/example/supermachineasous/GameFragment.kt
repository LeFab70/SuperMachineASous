package com.example.supermachineasous

import android.os.Bundle
import android.view.*
import android.view.inputmethod.EditorInfo
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.supermachineasous.databinding.FragmentGameBinding

class GameFragment : Fragment() {

    private var _binding: FragmentGameBinding? = null
    private val binding get() = _binding!!

    private var solde = 100
    private var mise = 5
    private var coup = 1

    private val images = listOf(
        R.drawable.bird, R.drawable.diamond, R.drawable.dog, R.drawable.dollar,
        R.drawable.dragon, R.drawable.finance, R.drawable.fish, R.drawable.king,
        R.drawable.logocgg, R.drawable.mango
    )

    companion object {
        private val historique = mutableListOf<GameResult>()
        fun getHistorique() = historique.toList()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGameBinding.inflate(inflater, container, false)
        setHasOptionsMenu(true)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        updateUI()

        binding.boutonJouer.setOnClickListener { jouer() }

        // Code  avec entree
        binding.editCode.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                appliquerCodeSecret()
                true
            } else false
        }

        // code pour recharger
        binding.boutonValiderCode.setOnClickListener {
            appliquerCodeSecret()
        }
    }

    private fun appliquerCodeSecret() {
        val codeSaisi = binding.editCode.text.toString()
        if (codeSaisi == "secret123") {
            solde += 100
            binding.editCode.text.clear()
            updateUI()
            Toast.makeText(context, getString(R.string.credit_added), Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(context, getString(R.string.code_invalide), Toast.LENGTH_SHORT).show()
        }
    }

    private fun jouer() {
        if (solde < mise) return

        val tirage = List(3) { images.random() }
        binding.image1.setImageResource(tirage[0])
        binding.image2.setImageResource(tirage[1])
        binding.image3.setImageResource(tirage[2])

        val gain = calculerGain(tirage)
        solde += gain - mise

        historique.add(
            GameResult(
                coup++, mise, gain - mise,
                if (binding.checkCasseCou.isChecked) getString(R.string.mode_casse_cou) else "Normal",
                solde, tirage
            )
        )

        updateUI()

        if (gain > 0) {
            Toast.makeText(context, getString(R.string.gain, gain), Toast.LENGTH_SHORT).show()
        }
    }

    private fun calculerGain(imagesTirage: List<Int>): Int {
        return if (binding.checkCasseCou.isChecked) {
            when (imagesTirage.count { it == R.drawable.logocgg }) {
                2 -> mise * 10
                3 -> mise * 100
                else -> 0
            }
        } else {
            when {
                imagesTirage.distinct().size == 1 -> mise * 25
                imagesTirage[0] == imagesTirage[1] ||
                        imagesTirage[1] == imagesTirage[2] ||
                        imagesTirage[0] == imagesTirage[2] -> mise
                else -> 0
            }
        }
    }

    private fun updateUI() {
        binding.textSolde.text = getString(R.string.solde, solde)


        binding.radio1.isEnabled = solde >= 1
        binding.radio2.isEnabled = solde >= 2
        binding.radio5.isEnabled = solde >= 5


        mise = when {
            binding.radio5.isChecked && solde >= 5 -> 5
            binding.radio2.isChecked && solde >= 2 -> 2
            else -> 1
        }

        if (mise == 1) binding.radio1.isChecked = true
        if (mise == 2) binding.radio2.isChecked = true
        if (mise == 5) binding.radio5.isChecked = true

        binding.boutonJouer.isEnabled = solde >= mise
    }

    private fun resetGame() {
        solde = 100
        mise = 5
        coup = 1
        binding.radio5.isChecked = true
        binding.checkCasseCou.isChecked = false
        jouer()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
