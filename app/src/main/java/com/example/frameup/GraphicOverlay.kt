package com.example.frameup

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.BlurMaskFilter
import android.graphics.PorterDuff
import android.graphics.PorterDuffXfermode
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View
import com.google.mlkit.vision.segmentation.SegmentationMask

/**
 * 💡 [진짜 최종 해결책] 외곽선 굵기 및 렌더링 범위 문제를 모두 해결한 최종 코드.
 */
class GraphicOverlay(context: Context, attrs: AttributeSet?) : View(context, attrs) {

    private var templateBitmap: Bitmap? = null
    private val bitmapPaint = Paint(Paint.FILTER_BITMAP_FLAG)

    // --- 렌더링을 위한 Paint 객체들 ---
    private val blurPaint = Paint().apply {
        maskFilter = BlurMaskFilter(35f, BlurMaskFilter.Blur.NORMAL) // 굵기를 위한 기본 반경
        color = Color.YELLOW
    }
    private val clearPaint = Paint().apply {
        xfermode = PorterDuffXfermode(PorterDuff.Mode.CLEAR)
    }

    init {
        setLayerType(View.LAYER_TYPE_SOFTWARE, null)
    }

    fun createTemplate(mask: SegmentationMask, imageWidth: Int, imageHeight: Int) {
        // 1차 실루엣 마스크 생성
        val maskBitmap = Bitmap.createBitmap(mask.width, mask.height, Bitmap.Config.ALPHA_8)
        val maskPixels = IntArray(mask.width * mask.height)
        val maskBuffer = mask.buffer
        for (i in 0 until (mask.width * mask.height)) {
            val personConfidence = maskBuffer.float
            maskPixels[i] = if (personConfidence > 0.8f) Color.WHITE else Color.TRANSPARENT
        }
        maskBuffer.rewind()
        maskBitmap.setPixels(maskPixels, 0, mask.width, 0, 0, mask.width, mask.height)

        // 💡 1. 렌더링 범위를 '화면 꽉 채우기'(CENTER_CROP) 방식으로 수정
        val destRect = calculateDestRect(maskBitmap.width, maskBitmap.height)

        // --- "덧바르고, 파내기" 로직 ---
        val unFlippedBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val tempCanvas = Canvas(unFlippedBitmap)

        // 💡 2. '그리기' 작업을 5번 반복하여 외곽선을 훨씬 더 굵게 만듭니다.
        for (i in 0..4) {
            tempCanvas.drawBitmap(maskBitmap, null, destRect, blurPaint)
        }

        tempCanvas.drawBitmap(maskBitmap, null, destRect, clearPaint)

        val flipMatrix = Matrix().apply { setScale(-1f, 1f, width / 2f, height / 2f) }
        val flippedBitmap = Bitmap.createBitmap(unFlippedBitmap, 0, 0, width, height, flipMatrix, true)
        
        this.templateBitmap = flippedBitmap
        postInvalidate()
    }
    
    private fun calculateDestRect(bitmapWidth: Int, bitmapHeight: Int): RectF {
        val viewWidth = width.toFloat()
        val viewHeight = height.toFloat()
        val bitmapRatio = bitmapWidth.toFloat() / bitmapHeight
        val viewRatio = viewWidth / viewHeight

        val scale: Float
        val dx: Float
        val dy: Float

        if (bitmapRatio > viewRatio) {
            // 비트맵이 뷰보다 넓은 경우 (세로에 맞춤, 좌우가 잘림)
            scale = viewHeight / bitmapHeight
            dx = (viewWidth - bitmapWidth * scale) / 2f
            dy = 0f
        } else {
            // 비트맵이 뷰보다 높은 경우 (가로에 맞춤, 상하가 잘림)
            scale = viewWidth / bitmapWidth
            dx = 0f
            dy = (viewHeight - bitmapHeight * scale) / 2f
        }
        return RectF(dx, dy, viewWidth - dx, viewHeight - dy)
    }

    fun clearTemplate() {
        templateBitmap = null
        postInvalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        templateBitmap?.let {
            canvas.drawBitmap(it, 0f, 0f, bitmapPaint)
        }
    }
}