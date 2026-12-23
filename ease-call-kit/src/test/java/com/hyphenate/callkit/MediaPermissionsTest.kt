package com.hyphenate.callkit

import android.Manifest.permission.CAMERA
import android.Manifest.permission.RECORD_AUDIO
import com.hyphenate.callkit.bean.CallType
import com.hyphenate.callkit.utils.PermissionHelper
import org.junit.Assert.assertEquals
import org.junit.Test

class MediaPermissionsTest {
    @Test
    fun voiceCallOnlyRequiresMicrophoneForMedia() {
        val permissions = PermissionHelper.mediaPermissions(CallType.SINGLE_VOICE_CALL)
        assertEquals(setOf(RECORD_AUDIO), permissions.toSet())
    }

    @Test
    fun videoAndGroupCallsRequireMicrophoneAndCamera() {
        for (type in listOf(CallType.SINGLE_VIDEO_CALL, CallType.GROUP_CALL)) {
            assertEquals(setOf(RECORD_AUDIO, CAMERA), PermissionHelper.mediaPermissions(type).toSet())
        }
    }
}
