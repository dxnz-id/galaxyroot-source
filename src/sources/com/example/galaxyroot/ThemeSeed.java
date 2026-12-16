package com.example.galaxyroot;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Theme.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/example/galaxyroot/ThemeSeed;", "", "color", "", "source", "", "<init>", "(ILjava/lang/String;)V", "getColor", "()I", "getSource", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class ThemeSeed {
    public static final int $stable = 0;
    private final int color;
    private final String source;

    public static /* synthetic */ ThemeSeed copy$default(ThemeSeed themeSeed, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = themeSeed.color;
        }
        if ((i2 & 2) != 0) {
            str = themeSeed.source;
        }
        return themeSeed.copy(i, str);
    }

    /* renamed from: component1, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    public final ThemeSeed copy(int color, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new ThemeSeed(color, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThemeSeed)) {
            return false;
        }
        ThemeSeed themeSeed = (ThemeSeed) other;
        return this.color == themeSeed.color && Intrinsics.areEqual(this.source, themeSeed.source);
    }

    public int hashCode() {
        return (Integer.hashCode(this.color) * 31) + this.source.hashCode();
    }

    public String toString() {
        return "ThemeSeed(color=" + this.color + ", source=" + this.source + ")";
    }

    public ThemeSeed(int i, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.color = i;
        this.source = source;
    }

    public final int getColor() {
        return this.color;
    }

    public final String getSource() {
        return this.source;
    }
}
