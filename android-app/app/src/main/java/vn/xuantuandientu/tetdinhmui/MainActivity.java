package vn.xuantuandientu.tetdinhmui;

import android.app.Activity;
import android.app.WallpaperManager;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public final class MainActivity extends Activity {
    private static final int GOLD = Color.rgb(246, 203, 85);
    private static final int CREAM = Color.rgb(255, 246, 220);
    private static final int MUTED = Color.rgb(238, 207, 151);
    private final Handler handler = new Handler(Looper.getMainLooper());
    private TextView countdown;
    private final Runnable ticker = new Runnable() {
        @Override
        public void run() {
            updateCountdown();
            handler.postDelayed(this, 1000L);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.rgb(92, 6, 6));
        getWindow().setNavigationBarColor(Color.rgb(45, 0, 0));
        setContentView(createContent());
    }

    @Override
    protected void onResume() {
        super.onResume();
        handler.removeCallbacks(ticker);
        ticker.run();
    }

    @Override
    protected void onPause() {
        handler.removeCallbacks(ticker);
        super.onPause();
    }

    private View createContent() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackground(new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{Color.rgb(154, 17, 30), Color.rgb(89, 4, 4), Color.rgb(45, 0, 0)}));

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setGravity(Gravity.CENTER_HORIZONTAL);
        page.setPadding(dp(20), dp(28), dp(20), dp(24));
        scroll.addView(page);

        TextView date = text("🌸  XUÂN AN KHANG • VẠN SỰ NHƯ Ý", 13, GOLD, true);
        date.setLetterSpacing(.08f);
        page.addView(date, matchWrap());

        TextView title = text("Tết Đinh Mùi", 34, CREAM, true);
        title.setTypeface(Typeface.create("serif", Typeface.BOLD));
        LinearLayout.LayoutParams titleParams = matchWrap();
        titleParams.topMargin = dp(10);
        page.addView(title, titleParams);

        TextView subtitle = text("2027  •  Mùng 1 Tết: 06/02/2027", 14, MUTED, false);
        LinearLayout.LayoutParams subtitleParams = matchWrap();
        subtitleParams.topMargin = dp(8);
        page.addView(subtitle, subtitleParams);

        LinearLayout timerCard = new LinearLayout(this);
        timerCard.setOrientation(LinearLayout.VERTICAL);
        timerCard.setGravity(Gravity.CENTER);
        timerCard.setPadding(dp(18), dp(22), dp(18), dp(18));
        timerCard.setBackground(cardBackground());
        LinearLayout.LayoutParams timerParams = matchWrap();
        timerParams.topMargin = dp(30);
        page.addView(timerCard, timerParams);

        countdown = text("00:00:00:00", 34, GOLD, true);
        countdown.setTypeface(Typeface.MONOSPACE, Typeface.BOLD);
        timerCard.addView(countdown, matchWrap());
        TextView units = text("NGÀY       GIỜ       PHÚT       GIÂY", 11, MUTED, true);
        LinearLayout.LayoutParams unitsParams = matchWrap();
        unitsParams.topMargin = dp(10);
        timerCard.addView(units, unitsParams);

        TextView wish = text("Chúc bạn năm mới bình an, hạnh phúc và vạn sự như ý!", 15, CREAM, false);
        wish.setPadding(dp(18), dp(20), dp(18), dp(20));
        wish.setBackground(cardBackground());
        LinearLayout.LayoutParams wishParams = matchWrap();
        wishParams.topMargin = dp(18);
        page.addView(wish, wishParams);

        Button setWallpaper = button("Đặt hình nền động Tết", true);
        LinearLayout.LayoutParams buttonParams = matchWrap();
        buttonParams.topMargin = dp(24);
        page.addView(setWallpaper, buttonParams);
        setWallpaper.setOnClickListener(view -> openWallpaperPicker());

        TextView note = text("Đếm ngược cập nhật mỗi giây trên màn hình chính.", 12, MUTED, false);
        LinearLayout.LayoutParams noteParams = matchWrap();
        noteParams.topMargin = dp(12);
        page.addView(note, noteParams);

        Button share = button("Hướng dẫn đặt hình nền", false);
        LinearLayout.LayoutParams shareParams = matchWrap();
        shareParams.topMargin = dp(10);
        page.addView(share, shareParams);
        share.setOnClickListener(view -> showWallpaperHelp());

        TextView footer = text("Múi giờ Việt Nam (GMT+7)", 11, MUTED, false);
        LinearLayout.LayoutParams footerParams = matchWrap();
        footerParams.topMargin = dp(28);
        page.addView(footer, footerParams);
        return scroll;
    }

    private void updateCountdown() {
        if (countdown == null) return;
        TetCountdown.Parts parts = TetCountdown.now();
        countdown.setText(parts.newYear ? "Chúc Mừng Năm Mới!" : parts.formatted());
        countdown.setTextSize(parts.newYear ? 25 : 34);
    }

    private void openWallpaperPicker() {
        Intent intent = new Intent(WallpaperManager.ACTION_CHANGE_LIVE_WALLPAPER);
        intent.putExtra(WallpaperManager.EXTRA_LIVE_WALLPAPER_COMPONENT,
                new ComponentName(this, TetLiveWallpaperService.class));
        try {
            startActivity(intent);
        } catch (android.content.ActivityNotFoundException exception) {
            Toast.makeText(this, "Thiết bị không hỗ trợ hình nền động.", Toast.LENGTH_LONG).show();
        }
    }

    private void showWallpaperHelp() {
        new android.app.AlertDialog.Builder(this)
                .setTitle("Đặt hình nền Tết")
                .setMessage("Chọn “Đặt hình nền động Tết”, xem trước rồi nhấn “Đặt hình nền”. Android sẽ cho chọn Màn hình chính hoặc cả Màn hình khóa.")
                .setPositiveButton("Đã hiểu", null)
                .show();
    }

    private TextView text(String value, float size, int color, boolean bold) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);
        view.setGravity(Gravity.CENTER);
        if (bold) view.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return view;
    }

    private Button button(String label, boolean primary) {
        Button button = new Button(this);
        button.setText(label);
        button.setTextSize(15);
        button.setAllCaps(false);
        button.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        button.setTextColor(primary ? Color.rgb(72, 4, 4) : CREAM);
        button.setBackground(primary ? goldBackground() : cardBackground());
        button.setPadding(dp(14), dp(8), dp(14), dp(8));
        return button;
    }

    private GradientDrawable goldBackground() {
        GradientDrawable drawable = new GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{Color.rgb(255, 222, 117), Color.rgb(218, 151, 25)});
        drawable.setCornerRadius(dp(16));
        return drawable;
    }

    private GradientDrawable cardBackground() {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(Color.argb(190, 66, 4, 4));
        drawable.setCornerRadius(dp(18));
        drawable.setStroke(dp(1), Color.argb(130, 246, 203, 85));
        return drawable;
    }

    private LinearLayout.LayoutParams matchWrap() {
        return new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
