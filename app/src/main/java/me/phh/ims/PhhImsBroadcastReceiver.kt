//SPDX-License-Identifier: GPL-2.0
package me.phh.ims

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.telephony.Rlog
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class PhhImsBroadcastReceiver : BroadcastReceiver() {
    companion object {
        private const val TAG = "PHH ImsBroadcastReceiver"
    }

    val ALARM_PERIODIC_REGISTER = "me.phh.ims.ALARM_PERIODIC_REGISTER"

    override fun onReceive(ctxt: Context, intent: Intent) {
        Rlog.d(TAG, "Alarm fired with ${intent.action}")

        if (intent.action != ALARM_PERIODIC_REGISTER) {
            return
        }

        val imsService = PhhImsService.Companion.instance
        if (imsService == null) {
            Rlog.w(TAG, "Periodic REGISTER alarm fired without active ImsService")
            return
        }

        // Re-arm alarm.
        imsService.armPeriodicRegisterAlarm()

        // Done before onReceive returns: afterwards the CPU may go back to sleep. Handlers that are not
        // registered are left out, their reconnect is already under way and they may have no socket.
        val sipHandlers = imsService.getActiveSipHandlers().filter { it.beginPeriodicRegister() }

        CoroutineScope(Dispatchers.IO).launch {
            if (sipHandlers.isEmpty()) {
                Rlog.d(TAG, "Periodic REGISTER skipped: no registered SipHandler")
                return@launch
            }

            sipHandlers.forEach { sipHandler ->
                try {
                    sipHandler.register()
                } catch (e: Exception) {
                    Rlog.w(TAG, "Periodic REGISTER failed; requesting controlled reconnect", e)
                    sipHandler.recoverAfterPeriodicRegisterFailure(e)
                }
            }
        }
    }
}
