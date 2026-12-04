package io.homeassistant.companion.android.onboarding

import android.content.Context
import com.google.android.gms.wearable.DataMap
import io.mockk.mockk
import java.net.URL
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class OnboardingPresenterImplTest {

    private val presenter = OnboardingPresenterImpl(
        context = mockk<Context>(moreInterfaces = arrayOf(OnboardingView::class)),
        serverRegistrationRepository = mockk(),
    )

    @Test
    fun `Given a data map with an instance when getting the instance then it is returned`() {
        val map = DataMap().apply {
            putString("name", "homeassistant.local")
            putString("url", "http://homeassistant.local:8123")
        }

        val instance = presenter.getInstance(map)

        assertEquals(
            HomeAssistantInstance("homeassistant.local", URL("http://homeassistant.local:8123"), ""),
            instance,
        )
    }

    @Test
    fun `Given a data map without url when getting the instance then null is returned`() {
        assertNull(presenter.getInstance(DataMap()))
    }

    @Test
    fun `Given a data map with an invalid url when getting the instance then null is returned`() {
        val map = DataMap().apply { putString("url", "not a url") }

        assertNull(presenter.getInstance(map))
    }
}
