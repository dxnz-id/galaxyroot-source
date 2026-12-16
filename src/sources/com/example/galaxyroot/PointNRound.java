package com.example.galaxyroot;

import androidx.graphics.shapes.CornerRounding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: M3LoadingIndicator.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/example/galaxyroot/PointNRound;", "", "x", "", "y", "rounding", "Landroidx/graphics/shapes/CornerRounding;", "<init>", "(FFLandroidx/graphics/shapes/CornerRounding;)V", "getX", "()F", "getY", "getRounding", "()Landroidx/graphics/shapes/CornerRounding;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes2.dex */
final class PointNRound {
    private final CornerRounding rounding;
    private final float x;
    private final float y;

    public PointNRound(float f, float f2, CornerRounding rounding) {
        Intrinsics.checkNotNullParameter(rounding, "rounding");
        this.x = f;
        this.y = f2;
        this.rounding = rounding;
    }

    public final CornerRounding getRounding() {
        return this.rounding;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }
}
