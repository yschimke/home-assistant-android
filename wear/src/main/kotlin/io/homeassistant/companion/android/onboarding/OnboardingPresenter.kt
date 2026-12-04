package io.homeassistant.companion.android.onboarding

import android.content.Context
import com.google.android.gms.wearable.DataClient
import com.google.android.gms.wearable.DataMap

interface OnboardingPresenter : DataClient.OnDataChangedListener {

    fun onInstanceClickedWithoutApp(context: Context, url: String)

    fun onFinish()

    /**
     * Reads the instance the phone shared in [map], or returns `null` when it holds no valid URL
     * (for example the item of a deleted instance).
     */
    fun getInstance(map: DataMap): HomeAssistantInstance?
}
