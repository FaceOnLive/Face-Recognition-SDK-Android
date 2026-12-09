package com.facesdk.facerecognitionsdk.kit

import android.graphics.Bitmap
import com.facesdk.facerecognitionsdk.FaceEngine as SdkEngine

/**
 * One-shot detection and template extraction on a still bitmap.
 *
 * The engine is not concurrent, so every call here takes the same lock as [FaceEngine] and
 * [FaceGallery]. Call these from a background thread — [FaceEngine.worker] is one.
 *
 * ```java
 * FaceEngine.getWorker().execute(() -> {
 *     List<DetectedFace> faces = FaceDetector.detect(photo, FaceDetectionParam.allAttributes());
 *     byte[] template = faces.isEmpty() ? null : FaceDetector.template(photo, faces.get(0));
 * });
 * ```
 */
object FaceDetector {

    /** Every face in [bitmap], with the attributes [param] asks for. Empty when the engine is not ready. */
    @JvmStatic
    @JvmOverloads
    fun detect(bitmap: Bitmap, param: FaceDetectionParam = FaceDetectionParam()): List<DetectedFace> {
        if (!FaceEngine.isReady()) return emptyList()
        return synchronized(FaceEngine.lock) {
            val image = SdkEngine.Image.from(bitmap) ?: return@synchronized emptyList()
            try {
                image.detect(param.options()).map { it.toDetectedFace() }
            } catch (_: Throwable) {
                emptyList()
            } finally {
                image.close()
            }
        }
    }

    /** The 1040-byte template for [face], or null when the engine could not read it. */
    @JvmStatic
    fun template(bitmap: Bitmap, face: DetectedFace): ByteArray? {
        val source = face.source ?: return null
        if (!FaceEngine.isReady()) return null
        return synchronized(FaceEngine.lock) {
            try {
                SdkEngine.extractEmbedding(bitmap, source)
            } catch (_: Throwable) {
                null
            }
        }
    }

    /** Similarity of two templates, 0..1. */
    @JvmStatic
    fun similarity(a: ByteArray, b: ByteArray): Float =
        synchronized(FaceEngine.lock) { SdkEngine.compareEmbeddings(a, b) }
}
