package com.example.frameup

import android.util.Log
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.segmentation.Segmentation
import com.google.mlkit.vision.segmentation.Segmenter
import com.google.mlkit.vision.segmentation.selfie.SelfieSegmenterOptions

/**
 * 실시간 카메라 프레임에서 인물 영역을 분리하고 GraphicOverlay에 그려주는 클래스.
 */
class SelfieSegmentationAnalyzer(private val graphicOverlay: GraphicOverlay) : ImageAnalysis.Analyzer {

    private val options = SelfieSegmenterOptions.Builder()
        .setDetectorMode(SelfieSegmenterOptions.STREAM_MODE)
        .build()
    private val segmenter: Segmenter = Segmentation.getClient(options)

    @androidx.annotation.OptIn(androidx.camera.core.ExperimentalGetImage::class)
    override fun analyze(imageProxy: ImageProxy) {
        val mediaImage = imageProxy.image
        if (mediaImage != null) {
            val image = InputImage.fromMediaImage(mediaImage, imageProxy.imageInfo.rotationDegrees)

            segmenter.process(image)
                .addOnSuccessListener { segmentationMask ->
                    // 💡 찌그러짐 방지를 위해 이미지의 회전된 크기를 GraphicOverlay에 전달합니다.
                    val rotatedWidth = if (imageProxy.imageInfo.rotationDegrees == 90 || imageProxy.imageInfo.rotationDegrees == 270) imageProxy.height else imageProxy.width
                    val rotatedHeight = if (imageProxy.imageInfo.rotationDegrees == 90 || imageProxy.imageInfo.rotationDegrees == 270) imageProxy.width else imageProxy.height
                    graphicOverlay.update(segmentationMask, rotatedWidth, rotatedHeight)
                }
                .addOnFailureListener { e ->
                    Log.e("SelfieSegmentation", "Segmentation failed", e)
                    graphicOverlay.clear()
                }
                .addOnCompleteListener {
                    imageProxy.close()
                }
        } else {
            imageProxy.close()
        }
    }
}
