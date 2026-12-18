package com.example.ir

import android.content.Context
import android.hardware.ConsumerIrManager
import com.example.model.AcCodeSet
import com.example.model.AcState
import com.example.model.IrTransmissionResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class IrController(context: Context) {

    private val irManager: ConsumerIrManager? =
        context.applicationContext.getSystemService(Context.CONSUMER_IR_SERVICE) as? ConsumerIrManager

    val hasIrBlaster: Boolean
        get() = try {
            irManager?.hasIrEmitter() == true
        } catch (_: Throwable) {
            false
        }

    fun getSupportedFrequencySummary(): String {
        val manager = irManager ?: return "No IR hardware detected"
        if (!hasIrBlaster) return "No IR hardware detected"
        return try {
            val ranges = manager.carrierFrequencies
            if (ranges.isNullOrEmpty()) {
                "38 kHz Standard"
            } else {
                ranges.joinToString(", ") { "${it.minFrequency / 1000}–${it.maxFrequency / 1000} kHz" }
            }
        } catch (_: Throwable) {
            "38 kHz Standard"
        }
    }

    suspend fun transmitState(
        codeSet: AcCodeSet,
        state: AcState,
        actionLabel: String,
        isPowerToggleEvent: Boolean = false
    ): IrTransmissionResult = withContext(Dispatchers.IO) {
        val encoded = IrProtocolEncoder.encode(
            codeSet = codeSet,
            state = state,
            isPowerToggleEvent = isPowerToggleEvent
        )
        val manager = irManager
        if (manager == null || !hasIrBlaster) {
            return@withContext IrTransmissionResult(
                success = true,
                hasHardwareBlaster = false,
                carrierHz = encoded.carrierHz,
                pulseCount = encoded.patternUs.size,
                durationMs = encoded.totalDurationMs,
                protocolLabel = encoded.protocolLabel,
                frameHexPreview = encoded.frameHexPreview,
                actionLabel = actionLabel
            )
        }

        val chosenCarrier = resolveSupportedCarrier(manager, encoded.carrierHz)
        return@withContext try {
            manager.transmit(chosenCarrier, encoded.patternUs)
            IrTransmissionResult(
                success = true,
                hasHardwareBlaster = true,
                carrierHz = chosenCarrier,
                pulseCount = encoded.patternUs.size,
                durationMs = encoded.totalDurationMs,
                protocolLabel = encoded.protocolLabel,
                frameHexPreview = encoded.frameHexPreview,
                actionLabel = actionLabel
            )
        } catch (t: Throwable) {
            IrTransmissionResult(
                success = false,
                hasHardwareBlaster = true,
                carrierHz = chosenCarrier,
                pulseCount = encoded.patternUs.size,
                durationMs = encoded.totalDurationMs,
                protocolLabel = encoded.protocolLabel,
                frameHexPreview = encoded.frameHexPreview,
                actionLabel = actionLabel,
                errorMessage = t.localizedMessage ?: "Failed to transmit IR frame"
            )
        }
    }

    private fun resolveSupportedCarrier(manager: ConsumerIrManager, desiredHz: Int): Int {
        return try {
            val ranges = manager.carrierFrequencies ?: return desiredHz
            if (ranges.any { desiredHz in it.minFrequency..it.maxFrequency }) {
                desiredHz
            } else {
                val nearest = ranges.minByOrNull { range ->
                    when {
                        desiredHz < range.minFrequency -> range.minFrequency - desiredHz
                        desiredHz > range.maxFrequency -> desiredHz - range.maxFrequency
                        else -> 0
                    }
                } ?: return desiredHz
                desiredHz.coerceIn(nearest.minFrequency, nearest.maxFrequency)
            }
        } catch (_: Throwable) {
            desiredHz
        }
    }
}
