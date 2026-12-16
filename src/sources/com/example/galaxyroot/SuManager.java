package com.example.galaxyroot;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExploitRunner.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/example/galaxyroot/SuManager;", "", "pkg", "", "label", "versionName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPkg", "()Ljava/lang/String;", "getLabel", "getVersionName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes2.dex */
final /* data */ class SuManager {
    private final String label;
    private final String pkg;
    private final String versionName;

    public static /* synthetic */ SuManager copy$default(SuManager suManager, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = suManager.pkg;
        }
        if ((i & 2) != 0) {
            str2 = suManager.label;
        }
        if ((i & 4) != 0) {
            str3 = suManager.versionName;
        }
        return suManager.copy(str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPkg() {
        return this.pkg;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component3, reason: from getter */
    public final String getVersionName() {
        return this.versionName;
    }

    public final SuManager copy(String pkg, String label, String versionName) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        return new SuManager(pkg, label, versionName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SuManager)) {
            return false;
        }
        SuManager suManager = (SuManager) other;
        return Intrinsics.areEqual(this.pkg, suManager.pkg) && Intrinsics.areEqual(this.label, suManager.label) && Intrinsics.areEqual(this.versionName, suManager.versionName);
    }

    public int hashCode() {
        return (((this.pkg.hashCode() * 31) + this.label.hashCode()) * 31) + this.versionName.hashCode();
    }

    public String toString() {
        return "SuManager(pkg=" + this.pkg + ", label=" + this.label + ", versionName=" + this.versionName + ")";
    }

    public SuManager(String pkg, String label, String versionName) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        this.pkg = pkg;
        this.label = label;
        this.versionName = versionName;
    }

    public final String getPkg() {
        return this.pkg;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getVersionName() {
        return this.versionName;
    }
}
