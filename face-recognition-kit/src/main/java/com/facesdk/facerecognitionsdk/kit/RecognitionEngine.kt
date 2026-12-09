package com.facesdk.facerecognitionsdk.kit

import android.content.Context
import android.graphics.Bitmap
import com.facesdk.facerecognitionsdk.FaceEngine as SdkEngine
import com.facesdk.facerecognitionsdk.kit.toDetectedFace

/** Real engine backed by the Face Recognition SDK AAR. */
class RecognitionEngine : IdentityEngine {
    override val available: Boolean = true
    override val sdkVersion: String = "Face Recognition SDK"

    override fun machineCode(context: Context): String =
        SdkEngine.getDeviceId(context)

    override fun activate(context: Context, license: String): Int =
        SdkEngine.setLicense(context, license)

    override fun isActivated(): Boolean = SdkEngine.isLicensed()

    override fun licenseStatusJson(): String? {
        val license = SdkEngine.license()
        return "{\"licensed\":${license.licensed},\"level\":${license.level}," +
            "\"levelName\":\"${license.levelName}\",\"recognition\":${license.recognition}," +
            "\"liveness\":${license.liveness},\"label\":\"${license.label}\"}"
    }

    override fun init(context: Context): Int = SdkEngine.initialize(context)

    override fun <T> use(bitmap: Bitmap, block: (Frame) -> T): T {
        val image = SdkEngine.Image.from(bitmap)
        if (image == null) return block(EmptyFrame)
        return try {
            block(SdkFrame(image))
        } finally {
            image.close()
        }
    }

    override fun similarity(a: ByteArray, b: ByteArray): Float =
        SdkEngine.compareEmbeddings(a, b)
}

private class SdkFrame(private val image: SdkEngine.Image) : Frame {
    override fun detect(liveness: Boolean, pose: Boolean, eyes: Boolean): List<DetectedFace> {
        val options = SdkEngine.DetectOptions()
        options.pose = pose
        options.eyes = eyes
        options.liveness = liveness
        return image.detect(options).map { it.toDetected() }
    }

    override fun detectAttributes(): List<DetectedFace> {
        val options = SdkEngine.DetectOptions()
        options.liveness = true
        options.quality = true
        options.pose = true
        options.ageGender = true
        options.eyes = true
        options.expression = true
        options.points = true
        return image.detect(options).map { it.toDetected() }
    }

    override fun template(face: DetectedFace): ByteArray? {
        val source = face.source ?: return null
        return image.template(source)
    }
}

private object EmptyFrame : Frame {
    override fun detect(liveness: Boolean, pose: Boolean, eyes: Boolean): List<DetectedFace> = emptyList()
    override fun detectAttributes(): List<DetectedFace> = emptyList()
    override fun template(face: DetectedFace): ByteArray? = null
}

private fun SdkEngine.Face.toDetected(): DetectedFace = toDetectedFace()

object EngineFactory {
    fun create(): IdentityEngine = RecognitionEngine()
}
