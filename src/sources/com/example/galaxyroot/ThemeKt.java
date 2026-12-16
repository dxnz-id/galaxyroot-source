package com.example.galaxyroot;

import android.app.WallpaperColors;
import android.app.WallpaperManager;
import android.content.Context;
import android.graphics.Color;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.ui.graphics.ColorKt;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* compiled from: Theme.kt */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\n\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002\u001a\u0010\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\tH\u0000\u001a\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000\"\u001a\u0010\u0000\u001a\u00020\u0001X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0004\b\u0004\u0010\u0005¨\u0006\u0010"}, d2 = {"themeSeedInfo", "Lcom/example/galaxyroot/ThemeSeed;", "getThemeSeedInfo", "()Lcom/example/galaxyroot/ThemeSeed;", "setThemeSeedInfo", "(Lcom/example/galaxyroot/ThemeSeed;)V", "samsungPaletteSeed", "detectThemeSeed", "context", "Landroid/content/Context;", "themeFromSeed", "Landroidx/compose/material3/ColorScheme;", "seed", "", AppSettings.THEME_DARK, "", "app_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ThemeKt {
    private static ThemeSeed themeSeedInfo = new ThemeSeed(-15620001, "One UI green fallback");

    public static final ThemeSeed getThemeSeedInfo() {
        return themeSeedInfo;
    }

    public static final void setThemeSeedInfo(ThemeSeed themeSeed) {
        Intrinsics.checkNotNullParameter(themeSeed, "<set-?>");
        themeSeedInfo = themeSeed;
    }

    private static final ThemeSeed samsungPaletteSeed() {
        Object obj;
        int intValue;
        try {
            File file = new File("/data/overlays/wallpapertheme/last_palette.txt");
            if (!file.canRead()) {
                return null;
            }
            List readLines$default = FilesKt.readLines$default(file, null, 1, null);
            ArrayList arrayList = new ArrayList();
            Iterator it = readLines$default.iterator();
            while (it.hasNext()) {
                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) it.next()).toString());
                if (intOrNull != null) {
                    arrayList.add(intOrNull);
                }
            }
            Iterator it2 = CollectionsKt.chunked(arrayList, 13).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (((List) obj).size() == 13) {
                    break;
                }
            }
            List list = (List) obj;
            if (list == null || (intValue = ((Number) list.get(5)).intValue()) == -1 || intValue == 0) {
                return null;
            }
            return new ThemeSeed(intValue, "Samsung last_palette.txt");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final ThemeSeed detectThemeSeed(Context context) {
        Color secondaryColor;
        Color primaryColor;
        Intrinsics.checkNotNullParameter(context, "context");
        ThemeSeed samsungPaletteSeed = samsungPaletteSeed();
        if (samsungPaletteSeed != null) {
            return samsungPaletteSeed;
        }
        Object systemService = context.getSystemService("wallpaper");
        Integer num = null;
        WallpaperManager wallpaperManager = systemService instanceof WallpaperManager ? (WallpaperManager) systemService : null;
        if (wallpaperManager != null) {
            try {
                Object invoke = wallpaperManager.getClass().getMethod("semGetPrimaryWallpaperColors", Integer.TYPE).invoke(wallpaperManager, 1);
                if (invoke != null) {
                    Object invoke2 = invoke.getClass().getMethod("getSeedColors", new Class[0]).invoke(invoke, new Object[0]);
                    int[] iArr = invoke2 instanceof int[] ? (int[]) invoke2 : null;
                    Integer firstOrNull = iArr != null ? ArraysKt.firstOrNull(iArr) : null;
                    if (firstOrNull != null && firstOrNull.intValue() != 0) {
                        return new ThemeSeed(firstOrNull.intValue(), "Samsung SemWallpaperColors");
                    }
                }
            } catch (Throwable unused) {
            }
            try {
                WallpaperColors wallpaperColors = wallpaperManager.getWallpaperColors(1);
                if (wallpaperColors != null && (primaryColor = wallpaperColors.getPrimaryColor()) != null) {
                    num = Integer.valueOf(primaryColor.toArgb());
                } else if (wallpaperColors != null && (secondaryColor = wallpaperColors.getSecondaryColor()) != null) {
                    num = Integer.valueOf(secondaryColor.toArgb());
                }
                if (num != null) {
                    return new ThemeSeed(num.intValue(), "WallpaperColors");
                }
            } catch (Throwable unused2) {
            }
        }
        return new ThemeSeed(-15620001, "One UI green fallback");
    }

    public static final ColorScheme themeFromSeed(int i, boolean z) {
        long themeFromSeed$tone;
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        long j9;
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        long j16;
        long j17;
        long j18;
        long j19;
        long j20;
        float[] fArr = new float[3];
        Color.colorToHSV(i, fArr);
        float f = fArr[0];
        float coerceIn = RangesKt.coerceIn(fArr[1], 0.35f, 0.9f);
        if (z) {
            long themeFromSeed$tone2 = themeFromSeed$tone(f, 0.85f * coerceIn, 0.78f);
            long themeFromSeed$tone3 = themeFromSeed$tone(f, 0.75f * coerceIn, 0.14f);
            long themeFromSeed$tone4 = themeFromSeed$tone(f, 0.7f * coerceIn, 0.28f);
            float f2 = 0.5f * coerceIn;
            long themeFromSeed$tone5 = themeFromSeed$tone(f, f2, 0.9f);
            float f3 = 18.0f + f;
            float f4 = 0.55f * coerceIn;
            long themeFromSeed$tone6 = themeFromSeed$tone(f3, f4, 0.76f);
            long themeFromSeed$tone7 = themeFromSeed$tone(f, f4, 0.14f);
            long themeFromSeed$tone8 = themeFromSeed$tone(f3, 0.45f * coerceIn, 0.28f);
            float f5 = 0.4f * coerceIn;
            long themeFromSeed$tone9 = themeFromSeed$tone(f, f5, 0.9f);
            float f6 = f - 34.0f;
            long themeFromSeed$tone10 = themeFromSeed$tone(f6, 0.6f * coerceIn, 0.78f);
            long themeFromSeed$tone11 = themeFromSeed$tone(f, f4, 0.14f);
            long themeFromSeed$tone12 = themeFromSeed$tone(f6, f2, 0.28f);
            long themeFromSeed$tone13 = themeFromSeed$tone(f, f5, 0.9f);
            long themeFromSeed$tone14 = themeFromSeed$tone(f, 0.05f, 0.07f);
            long themeFromSeed$tone15 = themeFromSeed$tone(f, 0.05f, 0.92f);
            long themeFromSeed$tone16 = themeFromSeed$tone(f, 0.08f, 0.19f);
            long themeFromSeed$tone17 = themeFromSeed$tone(f, 0.08f, 0.82f);
            long themeFromSeed$tone18 = themeFromSeed$tone(f, 0.1f, 0.58f);
            long themeFromSeed$tone19 = themeFromSeed$tone(f, 0.07f, 0.3f);
            long themeFromSeed$tone20 = themeFromSeed$tone(f, 0.05f, 0.92f);
            long themeFromSeed$tone21 = themeFromSeed$tone(f, 0.05f, 0.1f);
            themeFromSeed$tone = themeFromSeed$tone(f, coerceIn, 0.42f);
            j17 = themeFromSeed$tone17;
            j4 = themeFromSeed$tone12;
            j3 = themeFromSeed$tone13;
            j14 = themeFromSeed$tone14;
            j2 = themeFromSeed$tone8;
            j19 = themeFromSeed$tone19;
            j5 = themeFromSeed$tone2;
            j6 = themeFromSeed$tone3;
            j7 = themeFromSeed$tone4;
            j8 = themeFromSeed$tone5;
            j9 = themeFromSeed$tone6;
            j10 = themeFromSeed$tone7;
            j11 = themeFromSeed$tone9;
            j12 = themeFromSeed$tone10;
            j13 = themeFromSeed$tone11;
            j15 = themeFromSeed$tone15;
            j16 = themeFromSeed$tone16;
            j18 = themeFromSeed$tone18;
            j = themeFromSeed$tone20;
            j20 = themeFromSeed$tone21;
        } else {
            long themeFromSeed$tone22 = themeFromSeed$tone(f, coerceIn, RangesKt.coerceIn(fArr[2], 0.45f, 0.75f));
            long m3866getBlack0d7_KjU = fArr[2] > 0.68f ? androidx.compose.ui.graphics.Color.INSTANCE.m3866getBlack0d7_KjU() : androidx.compose.ui.graphics.Color.INSTANCE.m3877getWhite0d7_KjU();
            long themeFromSeed$tone23 = themeFromSeed$tone(f, 0.55f * coerceIn, 0.9f);
            long themeFromSeed$tone24 = themeFromSeed$tone(f, coerceIn * 0.8f, 0.18f);
            float f7 = 18.0f + f;
            long themeFromSeed$tone25 = themeFromSeed$tone(f7, 0.6f * coerceIn, 0.42f);
            long m3877getWhite0d7_KjU = androidx.compose.ui.graphics.Color.INSTANCE.m3877getWhite0d7_KjU();
            float f8 = 0.5f * coerceIn;
            long themeFromSeed$tone26 = themeFromSeed$tone(f7, f8, 0.9f);
            float f9 = 0.65f * coerceIn;
            long themeFromSeed$tone27 = themeFromSeed$tone(f, f9, 0.18f);
            float f10 = f - 34.0f;
            long themeFromSeed$tone28 = themeFromSeed$tone(f10, f9, 0.45f);
            long m3877getWhite0d7_KjU2 = androidx.compose.ui.graphics.Color.INSTANCE.m3877getWhite0d7_KjU();
            long themeFromSeed$tone29 = themeFromSeed$tone(f10, f8, 0.9f);
            long themeFromSeed$tone30 = themeFromSeed$tone(f, f9, 0.18f);
            long themeFromSeed$tone31 = themeFromSeed$tone(f, 0.04f, 0.985f);
            long themeFromSeed$tone32 = themeFromSeed$tone(f, 0.1f, 0.1f);
            long themeFromSeed$tone33 = themeFromSeed$tone(f, 0.08f, 0.92f);
            long themeFromSeed$tone34 = themeFromSeed$tone(f, 0.12f, 0.3f);
            long themeFromSeed$tone35 = themeFromSeed$tone(f, 0.12f, 0.52f);
            long themeFromSeed$tone36 = themeFromSeed$tone(f, 0.08f, 0.8f);
            long themeFromSeed$tone37 = themeFromSeed$tone(f, 0.08f, 0.2f);
            long themeFromSeed$tone38 = themeFromSeed$tone(f, 0.05f, 0.95f);
            themeFromSeed$tone = themeFromSeed$tone(f, coerceIn * 0.85f, 0.75f);
            j = themeFromSeed$tone37;
            j2 = themeFromSeed$tone26;
            j3 = themeFromSeed$tone30;
            j4 = themeFromSeed$tone29;
            j5 = themeFromSeed$tone22;
            j6 = m3866getBlack0d7_KjU;
            j7 = themeFromSeed$tone23;
            j8 = themeFromSeed$tone24;
            j9 = themeFromSeed$tone25;
            j10 = m3877getWhite0d7_KjU;
            j11 = themeFromSeed$tone27;
            j12 = themeFromSeed$tone28;
            j13 = m3877getWhite0d7_KjU2;
            j14 = themeFromSeed$tone31;
            j15 = themeFromSeed$tone32;
            j16 = themeFromSeed$tone33;
            j17 = themeFromSeed$tone34;
            j18 = themeFromSeed$tone35;
            j19 = themeFromSeed$tone36;
            j20 = themeFromSeed$tone38;
        }
        if (z) {
            return ColorSchemeKt.m1611darkColorSchemeCXl9yA$default(j5, j6, j7, j8, themeFromSeed$tone, j9, j10, j2, j11, j12, j13, j4, j3, j14, j15, j14, j15, j16, j17, 0L, j, j20, 0L, 0L, 0L, 0L, j18, j19, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -204996608, 15, null);
        }
        return ColorSchemeKt.m1615lightColorSchemeCXl9yA$default(j5, j6, j7, j8, themeFromSeed$tone, j9, j10, j2, j11, j12, j13, j4, j3, j14, j15, j14, j15, j16, j17, 0L, j, j20, 0L, 0L, 0L, 0L, j18, j19, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -204996608, 15, null);
    }

    private static final long themeFromSeed$tone(float f, float f2, float f3) {
        return ColorKt.Color(Color.HSVToColor(new float[]{((f % 360.0f) + 360.0f) % 360.0f, RangesKt.coerceIn(f2, 0.0f, 1.0f), RangesKt.coerceIn(f3, 0.0f, 1.0f)}));
    }
}
