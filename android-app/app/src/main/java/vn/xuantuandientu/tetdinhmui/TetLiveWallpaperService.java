package vn.xuantuandientu.tetdinhmui;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.service.wallpaper.WallpaperService;
import android.view.SurfaceHolder;

public final class TetLiveWallpaperService extends WallpaperService {
    @Override
    public Engine onCreateEngine() {
        return new TetEngine();
    }

    private final class TetEngine extends Engine {
        private final Handler handler = new Handler(Looper.getMainLooper());
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Runnable drawTask = new Runnable() {
            @Override
            public void run() {
                drawFrame();
                if (isVisible()) handler.postDelayed(this, 1000L);
            }
        };
        private boolean visible;
        private int width;
        private int height;

        @Override
        public void onSurfaceChanged(SurfaceHolder holder, int format, int width, int height) {
            super.onSurfaceChanged(holder, format, width, height);
            this.width = width;
            this.height = height;
            drawFrame();
        }

        @Override
        public void onVisibilityChanged(boolean visible) {
            this.visible = visible;
            handler.removeCallbacks(drawTask);
            if (visible) drawTask.run();
        }

        @Override
        public void onDestroy() {
            visible = false;
            handler.removeCallbacks(drawTask);
            super.onDestroy();
        }

        private void drawFrame() {
            SurfaceHolder holder = getSurfaceHolder();
            if (!visible || width <= 0 || height <= 0 || !holder.getSurface().isValid()) return;
            Canvas canvas = holder.lockCanvas();
            if (canvas == null) return;
            try {
                drawArtwork(canvas);
            } finally {
                holder.unlockCanvasAndPost(canvas);
            }
        }

        private void drawArtwork(Canvas canvas) {
            canvas.drawColor(Color.rgb(35, 0, 2));
            int save = canvas.save();
            float scale = Math.min(width / 1080f, height / 2160f);
            canvas.scale(scale, scale);
            canvas.translate((width / scale - 1080) / 2f, (height / scale - 2160) / 2f);

            paint.setShader(new LinearGradient(0, 0, 1080, 2160,
                    new int[]{Color.rgb(157, 20, 31), Color.rgb(91, 5, 7), Color.rgb(42, 0, 2)},
                    null, Shader.TileMode.CLAMP));
            canvas.drawRect(0, 0, 1080, 2160, paint);
            paint.setShader(null);

            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(3);
            paint.setColor(Color.argb(120, 246, 203, 85));
            canvas.drawRoundRect(42, 42, 1038, 2118, 36, 36, paint);
            paint.setStyle(Paint.Style.FILL);

            drawLantern(canvas, 145, 210, .72f);
            drawLantern(canvas, 935, 250, .62f);
            drawBlossom(canvas, 125, 570, 22, Color.rgb(255, 208, 92));
            drawBlossom(canvas, 950, 680, 19, Color.rgb(255, 178, 193));
            drawBlossom(canvas, 135, 1740, 17, Color.rgb(255, 178, 193));
            drawBlossom(canvas, 940, 1890, 22, Color.rgb(255, 208, 92));

            drawText(canvas, "XUÂN AN KHANG • VẠN SỰ NHƯ Ý", 540, 730,
                    30, Color.rgb(249, 218, 145), Typeface.create("sans-serif-medium", Typeface.NORMAL));
            drawText(canvas, "Tết Đinh Mùi", 540, 830, 76, Color.rgb(255, 230, 161),
                    Typeface.create("serif", Typeface.BOLD));
            drawText(canvas, "2027  •  MÙNG 1 TẾT 06.02.2027", 540, 890,
                    25, Color.rgb(248, 218, 148), Typeface.create("sans-serif", Typeface.NORMAL));

            TetCountdown.Parts parts = TetCountdown.now();
            if (parts.newYear) {
                drawText(canvas, "Chúc Mừng Năm Mới!", 540, 1180, 48,
                        Color.rgb(255, 226, 147), Typeface.create("serif", Typeface.BOLD));
            } else {
                String[] values = {
                        String.format(java.util.Locale.ROOT, "%02d", parts.days),
                        String.format(java.util.Locale.ROOT, "%02d", parts.hours),
                        String.format(java.util.Locale.ROOT, "%02d", parts.minutes),
                        String.format(java.util.Locale.ROOT, "%02d", parts.seconds)
                };
                String[] labels = {"NGÀY", "GIỜ", "PHÚT", "GIÂY"};
                float boxWidth = 222;
                float gap = 24;
                float start = (1080 - (boxWidth * 4 + gap * 3)) / 2;
                for (int i = 0; i < values.length; i++) {
                    float left = start + i * (boxWidth + gap);
                    paint.setColor(Color.argb(185, 54, 3, 4));
                    canvas.drawRoundRect(left, 1035, left + boxWidth, 1275, 24, 24, paint);
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(2);
                    paint.setColor(Color.argb(180, 246, 203, 85));
                    canvas.drawRoundRect(left, 1035, left + boxWidth, 1275, 24, 24, paint);
                    paint.setStyle(Paint.Style.FILL);
                    drawText(canvas, values[i], left + boxWidth / 2, 1145, 55,
                            Color.rgb(255, 228, 154), Typeface.create("sans-serif", Typeface.BOLD));
                    drawText(canvas, labels[i], left + boxWidth / 2, 1215, 19,
                            Color.rgb(246, 221, 161), Typeface.create("sans-serif-medium", Typeface.NORMAL));
                }
            }

            drawText(canvas, "Bình an • Hạnh phúc • Vạn sự như ý", 540, 1380, 27,
                    Color.rgb(249, 228, 192), Typeface.create("serif", Typeface.ITALIC));
            drawText(canvas, "MÚI GIỜ VIỆT NAM  •  GMT+7", 540, 2020, 19,
                    Color.argb(190, 255, 225, 155), Typeface.create("sans-serif-medium", Typeface.NORMAL));
            canvas.restoreToCount(save);
        }

        private void drawText(Canvas canvas, String text, float x, float y, float size, int color, Typeface typeface) {
            paint.setStyle(Paint.Style.FILL);
            paint.setShader(null);
            paint.setColor(color);
            paint.setTextSize(size);
            paint.setTypeface(typeface);
            paint.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(text, x, y, paint);
        }

        private void drawLantern(Canvas canvas, float x, float y, float scale) {
            int save = canvas.save();
            canvas.translate(x, y);
            canvas.scale(scale, scale);
            paint.setColor(Color.rgb(245, 197, 66));
            paint.setStrokeWidth(4);
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawLine(0, -125, 0, -78, paint);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawRoundRect(-24, -82, 24, -66, 8, 8, paint);
            paint.setColor(Color.rgb(193, 24, 34));
            canvas.drawOval(-58, -66, 58, 78, paint);
            paint.setColor(Color.rgb(245, 197, 66));
            paint.setStyle(Paint.Style.STROKE);
            canvas.drawOval(-58, -66, 58, 78, paint);
            canvas.drawOval(-27, -66, 27, 78, paint);
            paint.setStyle(Paint.Style.FILL);
            canvas.drawRoundRect(-29, 74, 29, 91, 6, 6, paint);
            paint.setStrokeWidth(3);
            for (int i = -2; i <= 2; i++) {
                canvas.drawLine(i * 11, 91, i * 13, 132 + Math.abs(i) * 3, paint);
            }
            canvas.restoreToCount(save);
        }

        private void drawBlossom(Canvas canvas, float x, float y, float radius, int color) {
            int save = canvas.save();
            canvas.translate(x, y);
            paint.setColor(color);
            for (int i = 0; i < 5; i++) {
                canvas.rotate(72);
                canvas.drawOval(-radius * .28f, -radius, radius * .28f, radius * .05f, paint);
            }
            paint.setColor(Color.rgb(255, 231, 166));
            canvas.drawCircle(0, 0, radius * .18f, paint);
            canvas.restoreToCount(save);
        }
    }
}
