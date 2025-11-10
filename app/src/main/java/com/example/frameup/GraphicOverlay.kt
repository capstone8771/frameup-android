package com.example.frameup

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View
import com.google.mlkit.vision.segmentation.SegmentationMask

/**
 * 💡 [최종 제품 모드] 사용자의 기획에 따라, 75% 기준으로 명확한 '빨간색 실루엣'을 그리는 코드.
 */
class GraphicOverlay(context: Context, attrs: AttributeSet?) : View(context, attrs) {

    private var maskBitmap: Bitmap? = null
    private var maskPixels: IntArray? = null
    private val bitmapPaint = Paint(Paint.FILTER_BITMAP_FLAG)
    private val destRect = RectF()

    private var mask: SegmentationMask? = null
    private var imageWidth: Int = 1
    private var imageHeight: Int = 1

    fun update(mask: SegmentationMask, imageWidth: Int, imageHeight: Int) {
        this.mask = mask
        this.imageWidth = imageWidth
        this.imageHeight = imageHeight
        postInvalidate()
    }

    fun clear() {
        mask = null
        maskBitmap = null
        maskPixels = null
        postInvalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val currentMask = mask ?: return

        // --- 찌그러짐 없는 마스크 영역 계산 (검증 완료된 부분) ---
        val viewRatio = width.toFloat() / height
        val imageRatio = imageWidth.toFloat() / imageHeight

        if (viewRatio > imageRatio) {
            val scaledWidth = imageWidth * (height.toFloat() / imageHeight)
            val offsetX = (width - scaledWidth) / 2f
            destRect.set(offsetX, 0f, width - offsetX, height.toFloat())
        } else {
            val scaledHeight = imageHeight * (width.toFloat() / imageWidth)
            val offsetY = (height - scaledHeight) / 2f
            destRect.set(0f, offsetY, width.toFloat(), height - offsetY)
        }

        // --- 사람 실루엣 비트맵 생성 ---
        if (maskBitmap == null || maskBitmap!!.width != currentMask.width || maskBitmap!!.height != currentMask.height) {
            maskBitmap = Bitmap.createBitmap(currentMask.width, currentMask.height, Bitmap.Config.ARGB_8888)
            maskPixels = IntArray(currentMask.width * currentMask.height)
        }
        val localMaskPixels = maskPixels ?: return
        val localMaskBitmap = maskBitmap ?: return

        val maskBuffer = currentMask.buffer

        // --- 💡 75% 기준으로 명확한 빨간색 실루엣 생성 ---
        val silhouetteColor = Color.argb(150, 255, 0, 0) // 약간 투명한 빨간색

        for (i in 0 until (currentMask.width * currentMask.height)) {
            val personConfidence = maskBuffer.float

            // 💡 기준선을 75%로 상향 조정하여 정확도를 높입니다.
            localMaskPixels[i] = if (personConfidence > 0.75f) silhouetteColor else Color.TRANSPARENT
        }
        maskBuffer.rewind()
        // ------------------------------------------------------------------

        localMaskBitmap.setPixels(localMaskPixels, 0, currentMask.width, 0, 0, currentMask.width, currentMask.height)

        // --- 최종 결과물을 캔버스에 그리기 ---
        canvas.drawBitmap(localMaskBitmap, null, destRect, bitmapPaint)
    }
}
