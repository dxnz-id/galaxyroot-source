package com.example.galaxyroot;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.core.view.ViewCompat;
import java.io.File;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* compiled from: RunLog.kt */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002\u001a\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\nH\u0002\u001a\u0012\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\nH\u0002\u001a\b\u0010\r\u001a\u00020\bH\u0000\u001a\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0000\u001a\b\u0010\u0011\u001a\u00020\bH\u0000\u001a\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000\u001a\u0018\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010H\u0000\"\u0012\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"downloadLog", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "downloadLogUri", "Landroid/net/Uri;", "downloadLogStream", "Ljava/io/OutputStream;", "deleteOldDownloadLogs", "", "ctx", "Landroid/content/Context;", "downloadLogTarget", "openDownloadLogStream", "closeDownloadLog", "appendDownloadLog", "line", "", "clearDownloadLog", "logRunHeader", "prettifyLogLine", "exploitation", "app_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class RunLogKt {
    private static final StringBuilder downloadLog = new StringBuilder();
    private static OutputStream downloadLogStream;
    private static Uri downloadLogUri;

    private static final synchronized void deleteOldDownloadLogs(Context context) {
        synchronized (RunLogKt.class) {
            try {
                ContentResolver contentResolver = context.getContentResolver();
                Uri contentUri = MediaStore.Downloads.getContentUri("external_primary");
                Intrinsics.checkNotNullExpressionValue(contentUri, "getContentUri(...)");
                Cursor query = contentResolver.query(contentUri, new String[]{"_id"}, "_display_name LIKE ?", new String[]{"GalaxyRoot-last%"}, null);
                if (query != null) {
                    Cursor cursor = query;
                    try {
                        Cursor cursor2 = cursor;
                        while (cursor2.moveToNext()) {
                            Uri withAppendedId = ContentUris.withAppendedId(contentUri, cursor2.getLong(0));
                            Intrinsics.checkNotNullExpressionValue(withAppendedId, "withAppendedId(...)");
                            try {
                                contentResolver.delete(withAppendedId, null, null);
                            } catch (Throwable unused) {
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(cursor, null);
                    } finally {
                    }
                }
            } catch (Throwable unused2) {
            }
        }
    }

    private static final synchronized Uri downloadLogTarget(Context context) {
        synchronized (RunLogKt.class) {
            Uri uri = downloadLogUri;
            if (uri != null) {
                return uri;
            }
            Uri uri2 = null;
            try {
                ContentResolver contentResolver = context.getContentResolver();
                Uri contentUri = MediaStore.Downloads.getContentUri("external_primary");
                Intrinsics.checkNotNullExpressionValue(contentUri, "getContentUri(...)");
                ContentValues contentValues = new ContentValues();
                contentValues.put("_display_name", "GalaxyRoot-last.log");
                contentValues.put("mime_type", "text/plain");
                contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS);
                Uri insert = contentResolver.insert(contentUri, contentValues);
                if (insert != null) {
                    downloadLogUri = insert;
                    uri2 = insert;
                }
            } catch (Throwable unused) {
            }
            return uri2;
        }
    }

    private static final synchronized OutputStream openDownloadLogStream(Context context) {
        Uri downloadLogTarget;
        synchronized (RunLogKt.class) {
            OutputStream outputStream = downloadLogStream;
            if (outputStream != null) {
                return outputStream;
            }
            OutputStream outputStream2 = null;
            try {
                downloadLogTarget = downloadLogTarget(context);
            } catch (Throwable unused) {
            }
            if (downloadLogTarget == null) {
                return null;
            }
            OutputStream openOutputStream = context.getContentResolver().openOutputStream(downloadLogTarget, "rwt");
            if (openOutputStream != null) {
                downloadLogStream = openOutputStream;
                outputStream2 = openOutputStream;
            }
            return outputStream2;
        }
    }

    public static final synchronized void closeDownloadLog() {
        synchronized (RunLogKt.class) {
            try {
                OutputStream outputStream = downloadLogStream;
                if (outputStream != null) {
                    outputStream.close();
                }
            } catch (Throwable unused) {
            }
            downloadLogStream = null;
            downloadLogUri = null;
        }
    }

    public static final synchronized void appendDownloadLog(Context ctx, String line) {
        OutputStream openDownloadLogStream;
        synchronized (RunLogKt.class) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(line, "line");
            String str = line + "\n";
            downloadLog.append(str);
            try {
                openDownloadLogStream = openDownloadLogStream(ctx);
            } catch (Throwable unused) {
            }
            if (openDownloadLogStream == null) {
                return;
            }
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            openDownloadLogStream.write(bytes);
            openDownloadLogStream.flush();
        }
    }

    public static final synchronized void clearDownloadLog() {
        synchronized (RunLogKt.class) {
            downloadLog.setLength(0);
        }
    }

    public static final void logRunHeader(Context ctx) {
        String str;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        closeDownloadLog();
        clearDownloadLog();
        downloadLogUri = null;
        deleteOldDownloadLogs(ctx);
        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date());
        try {
            str = ctx.getPackageManager().getPackageInfo(ctx.getPackageName(), 0).versionName;
        } catch (Throwable unused) {
            str = "?";
        }
        appendDownloadLog(ctx, "=== GalaxyRoot " + str + " " + format + " ===");
        appendDownloadLog(ctx, "device=" + Build.MANUFACTURER + " " + Build.MODEL + " android=" + Build.VERSION.RELEASE + " sdk=" + Build.VERSION.SDK_INT + " kernel=" + System.getProperty("os.version"));
        String packageName = ctx.getPackageName();
        int i = ctx.getApplicationInfo().targetSdkVersion;
        File filesDir = ctx.createDeviceProtectedStorageContext().getFilesDir();
        appendDownloadLog(ctx, "package=" + packageName + " targetSdk=" + i + " dataDir=" + (filesDir != null ? filesDir.getParentFile() : null));
        String format2 = String.format("themeSeed=#%06X source=%s", Arrays.copyOf(new Object[]{Integer.valueOf(ThemeKt.getThemeSeedInfo().getColor() & ViewCompat.MEASURED_SIZE_MASK), ThemeKt.getThemeSeedInfo().getSource()}, 2));
        Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
        appendDownloadLog(ctx, format2);
    }

    public static final String prettifyLogLine(String line, String exploitation) {
        Intrinsics.checkNotNullParameter(line, "line");
        Intrinsics.checkNotNullParameter(exploitation, "exploitation");
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(line, "dfroot.ko", "root.ko", false, 4, (Object) null), "Начало атаки", exploitation, false, 4, (Object) null), "Выполнение атаки", exploitation, false, 4, (Object) null);
    }
}
