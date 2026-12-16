package com.example.galaxyroot;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppSettings.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0012\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0002¢\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0019J\u000e\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0019J\u000e\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010 \u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0005J\u000e\u0010!\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010\"\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0005J\u000e\u0010#\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010$\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\rJ\u000e\u0010%\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010&\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010'\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0019J\u000e\u0010(\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/example/galaxyroot/AppSettings;", "", "<init>", "()V", "PREFS", "", "KEY_AUTOSTART", "KEY_AUTORESTART", "KEY_LANGUAGE", "KEY_THEME", "KEY_ATTEMPTS", "KEY_PENDING_RUN", "MAX_ATTEMPTS", "", "LANGUAGE_SYSTEM", "THEME_SYSTEM", "THEME_LIGHT", "THEME_DARK", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "context", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", AppSettings.KEY_AUTOSTART, "", "setAutostart", "", "value", AppSettings.KEY_AUTORESTART, "setAutorestart", AppSettings.KEY_LANGUAGE, "setLanguage", AppSettings.KEY_THEME, "setTheme", "attempts", "setAttempts", "resetAttempts", "pendingRun", "setPendingRun", "wrapContext", "base", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class AppSettings {
    public static final int $stable = 0;
    public static final AppSettings INSTANCE = new AppSettings();
    private static final String KEY_ATTEMPTS = "failed_attempts";
    private static final String KEY_AUTORESTART = "autorestart";
    private static final String KEY_AUTOSTART = "autostart";
    private static final String KEY_LANGUAGE = "language";
    private static final String KEY_PENDING_RUN = "pending_run";
    private static final String KEY_THEME = "theme";
    public static final String LANGUAGE_SYSTEM = "system";
    public static final int MAX_ATTEMPTS = 2;
    private static final String PREFS = "galaxyroot_settings";
    public static final String THEME_DARK = "dark";
    public static final String THEME_LIGHT = "light";
    public static final String THEME_SYSTEM = "system";

    private AppSettings() {
    }

    private final SharedPreferences prefs(Context context) {
        return context.createDeviceProtectedStorageContext().getSharedPreferences(PREFS, 0);
    }

    public final boolean autostart(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean(KEY_AUTOSTART, false);
    }

    public final void setAutostart(Context context, boolean value) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_AUTOSTART, value).apply();
        BootReceiverKt.setBootReceiverEnabled(context, value);
    }

    public final boolean autorestart(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean(KEY_AUTORESTART, false);
    }

    public final void setAutorestart(Context context, boolean value) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_AUTORESTART, value).apply();
    }

    public final String language(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = prefs(context).getString(KEY_LANGUAGE, "system");
        return string == null ? "system" : string;
    }

    public final void setLanguage(Context context, String value) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(value, "value");
        prefs(context).edit().putString(KEY_LANGUAGE, value).apply();
    }

    public final String theme(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = prefs(context).getString(KEY_THEME, "system");
        return string == null ? "system" : string;
    }

    public final void setTheme(Context context, String value) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(value, "value");
        prefs(context).edit().putString(KEY_THEME, value).apply();
    }

    public final int attempts(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getInt(KEY_ATTEMPTS, 0);
    }

    public final void setAttempts(Context context, int value) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putInt(KEY_ATTEMPTS, value).apply();
    }

    public final void resetAttempts(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putInt(KEY_ATTEMPTS, 0).apply();
    }

    public final boolean pendingRun(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean(KEY_PENDING_RUN, false);
    }

    public final void setPendingRun(Context context, boolean value) {
        Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean(KEY_PENDING_RUN, value).apply();
    }

    public final Context wrapContext(Context base) {
        Intrinsics.checkNotNullParameter(base, "base");
        String language = language(base);
        if (Intrinsics.areEqual(language, "system")) {
            return base;
        }
        Locale locale = new Locale(language);
        Locale.setDefault(locale);
        Configuration configuration = new Configuration(base.getResources().getConfiguration());
        configuration.setLocale(locale);
        Context createConfigurationContext = base.createConfigurationContext(configuration);
        Intrinsics.checkNotNullExpressionValue(createConfigurationContext, "createConfigurationContext(...)");
        return createConfigurationContext;
    }
}
