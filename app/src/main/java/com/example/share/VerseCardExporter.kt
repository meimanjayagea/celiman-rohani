package com.example.share

import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Rect
import android.graphics.Shader
import android.graphics.Typeface
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import androidx.annotation.DrawableRes
import androidx.core.content.FileProvider
import androidx.core.content.res.ResourcesCompat
import com.example.R
import java.io.File
import java.io.FileOutputStream

enum class ShareCardStyle(
    val id: String,
    val labelRes: Int,
    @param:DrawableRes val drawableRes: Int?,
    val isDarkText: Boolean,
    val scrimColor: Int
) {
    NEON(
        id = "neon",
        labelRes = R.string.share_bg_neon,
        drawableRes = null,
        isDarkText = false,
        scrimColor = 0x00000000
    ),
    NIGHT(
        id = "night",
        labelRes = R.string.share_bg_night,
        drawableRes = R.drawable.img_share_night_1798199953497,
        isDarkText = false,
        scrimColor = 0x55060C18
    ),
    DAWN(
        id = "dawn",
        labelRes = R.string.share_bg_dawn,
        drawableRes = R.drawable.img_share_dawn_1798199952208,
        isDarkText = true,
        scrimColor = 0x33FFFBF3
    ),
    OLIVE(
        id = "olive",
        labelRes = R.string.share_bg_olive,
        drawableRes = R.drawable.img_share_olive_1798199954138,
        isDarkText = true,
        scrimColor = 0x22FFFFFF
    ),
    PARCHMENT(
        id = "parchment",
        labelRes = R.string.share_bg_parchment,
        drawableRes = null,
        isDarkText = true,
        scrimColor = 0x00000000
    )
}

object VerseCardExporter {

    fun sharePlainText(context: Context, verseText: String, reference: String, versionCode: String) {
        val payload = "\"$verseText\"\n— $reference ($versionCode)\n\nDibagikan melalui Sabda"
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, payload)
        }
        context.startActivity(Intent.createChooser(intent, context.getString(R.string.action_share_text)))
    }

    fun renderAndShareCard(
        context: Context,
        verseText: String,
        reference: String,
        versionCode: String,
        style: ShareCardStyle
    ): Boolean {
        return runCatching {
            val bitmap = renderCardBitmap(context, verseText, reference, versionCode, style)
            val folder = File(context.cacheDir, "verse_cards").apply { mkdirs() }
            val file = File(folder, "sabda_ayat_${System.currentTimeMillis()}.png")
            FileOutputStream(file).use { out ->
                bitmap.compress(Bitmap.CompressFormat.PNG, 96, out)
            }
            bitmap.recycle()

            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                file
            )
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "image/png"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(Intent.EXTRA_TEXT, "\"$verseText\" — $reference ($versionCode)")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            context.startActivity(
                Intent.createChooser(shareIntent, context.getString(R.string.action_share_card))
            )
            true
        }.getOrDefault(false)
    }

    private fun renderCardBitmap(
        context: Context,
        verseText: String,
        reference: String,
        versionCode: String,
        style: ShareCardStyle
    ): Bitmap {
        val width = 1080
        val height = 1440
        val bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)

        // Draw background
        if (style.drawableRes != null) {
            val raw = BitmapFactory.decodeResource(context.resources, style.drawableRes)
            if (raw != null) {
                val srcRatio = raw.width.toFloat() / raw.height.toFloat()
                val dstRatio = width.toFloat() / height.toFloat()
                val srcRect = if (srcRatio > dstRatio) {
                    val cropW = (raw.height * dstRatio).toInt()
                    val x = (raw.width - cropW) / 2
                    Rect(x, 0, x + cropW, raw.height)
                } else {
                    val cropH = (raw.width / dstRatio).toInt()
                    val y = (raw.height - cropH) / 2
                    Rect(0, y, raw.width, y + cropH)
                }
                canvas.drawBitmap(raw, srcRect, Rect(0, 0, width, height), null)
                raw.recycle()
            }
            val scrimPaint = Paint().apply { color = style.scrimColor }
            canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), scrimPaint)
        } else if (style == ShareCardStyle.NEON) {
            val gradient = LinearGradient(
                0f, 0f, width.toFloat(), height.toFloat(),
                intArrayOf(
                    Color.parseColor("#04070E"),
                    Color.parseColor("#0A1730"),
                    Color.parseColor("#0B2A4A")
                ),
                null,
                Shader.TileMode.CLAMP
            )
            val bgPaint = Paint().apply { shader = gradient }
            canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), bgPaint)

            val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#00D4FF")
                alpha = 185
                strokeWidth = 4f
                this.style = Paint.Style.STROKE
            }
            canvas.drawRect(72f, 72f, width - 72f, height - 72f, borderPaint)
        } else {
            val gradient = LinearGradient(
                0f, 0f, width.toFloat(), height.toFloat(),
                intArrayOf(
                    Color.parseColor("#FBF7EE"),
                    Color.parseColor("#EFE5D2"),
                    Color.parseColor("#E6D7BC")
                ),
                null,
                Shader.TileMode.CLAMP
            )
            val bgPaint = Paint().apply { shader = gradient }
            canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), bgPaint)

            val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#9E7234")
                alpha = 90
                strokeWidth = 3f
                this.style = Paint.Style.STROKE
            }
            canvas.drawRect(76f, 76f, width - 76f, height - 76f, borderPaint)
        }

        val textColor = if (style.isDarkText) Color.parseColor("#1E2822") else Color.parseColor("#ECF4FF")
        val accentColor = when {
            style == ShareCardStyle.NEON -> Color.parseColor("#00D4FF")
            style.isDarkText -> Color.parseColor("#006BD6")
            else -> Color.parseColor("#7CE8FF")
        }
        val mutedColor = if (style.isDarkText) Color.parseColor("#4B5E7A") else Color.parseColor("#9CB8DE")

        val loraTypeface: Typeface =
            ResourcesCompat.getFont(context, R.font.lora) ?: Typeface.SERIF
        val sansTypeface: Typeface =
            ResourcesCompat.getFont(context, R.font.plus_jakarta_sans) ?: Typeface.SANS_SERIF

        // Quotation ornament
        val quotePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = accentColor
            textSize = 110f
            typeface = loraTypeface
            textAlign = Paint.Align.CENTER
        }

        // Dynamic text size so short and long verses both look balanced
        val verseTextSize = when {
            verseText.length > 260 -> 40f
            verseText.length > 170 -> 46f
            verseText.length > 110 -> 52f
            else -> 58f
        }

        val bodyPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
            color = textColor
            textSize = verseTextSize
            typeface = loraTypeface
        }

        val contentWidth = width - 220
        val staticLayout = StaticLayout.Builder
            .obtain(verseText, 0, verseText.length, bodyPaint, contentWidth)
            .setAlignment(Layout.Alignment.ALIGN_CENTER)
            .setLineSpacing(14f, 1.18f)
            .build()

        val totalBlockHeight = 96f + staticLayout.height + 72f + 46f
        val startY = ((height - totalBlockHeight) / 2f).coerceAtLeast(180f)

        canvas.drawText("“", width / 2f, startY + 72f, quotePaint)

        canvas.save()
        canvas.translate(110f, startY + 96f)
        staticLayout.draw(canvas)
        canvas.restore()

        // Short divider line
        val dividerY = startY + 96f + staticLayout.height + 42f
        val dividerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = accentColor
            strokeWidth = 3f
        }
        canvas.drawLine(width / 2f - 48f, dividerY, width / 2f + 48f, dividerY, dividerPaint)

        // Reference + version
        val refPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = mutedColor
            textSize = 34f
            typeface = Typeface.create(sansTypeface, Typeface.BOLD)
            letterSpacing = 0.08f
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText("$reference  •  $versionCode".uppercase(), width / 2f, dividerY + 64f, refPaint)

        // Subtle brand footer
        val footerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = accentColor
            textSize = 26f
            typeface = sansTypeface
            letterSpacing = 0.16f
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText("SABDA • ALKITAB DIGITAL", width / 2f, height - 122f, footerPaint)

        return bitmap
    }
}
