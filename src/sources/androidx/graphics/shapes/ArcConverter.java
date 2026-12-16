package androidx.graphics.shapes;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: SvgPathParser.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0002\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/graphics/shapes/ArcConverter;", "", "<init>", "()V", "Companion", "graphics-shapes"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes2.dex */
final class ArcConverter {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: SvgPathParser.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JT\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010JV\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\bH\u0002¨\u0006\u001b"}, d2 = {"Landroidx/graphics/shapes/ArcConverter$Companion;", "", "<init>", "()V", "arcToCubics", "", "Landroidx/graphics/shapes/Cubic;", "x0", "", "y0", "x1", "y1", "a", "b", "theta", "isMoreThanHalf", "", "isPositiveArc", "arcToBezier", "cx", "cy", "rx", "ry", "e1x", "e1y", "start", "sweep", "graphics-shapes"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<Cubic> arcToCubics(float x0, float y0, float x1, float y1, float a, float b, float theta, boolean isMoreThanHalf, boolean isPositiveArc) {
            double d;
            double d2;
            double d3 = (theta / 180) * 3.141592653589793d;
            double cos = Math.cos(d3);
            double sin = Math.sin(d3);
            double d4 = y0;
            double d5 = a;
            double d6 = ((x0 * cos) + (d4 * sin)) / d5;
            double d7 = ((-x0) * sin) + (d4 * cos);
            double d8 = b;
            double d9 = d7 / d8;
            double d10 = y1;
            double d11 = ((x1 * cos) + (d10 * sin)) / d5;
            double d12 = (((-x1) * sin) + (d10 * cos)) / d8;
            double d13 = d6 - d11;
            double d14 = d9 - d12;
            double d15 = 2;
            double d16 = (d6 + d11) / d15;
            double d17 = (d9 + d12) / d15;
            double d18 = (d13 * d13) + (d14 * d14);
            if (d18 == 0.0d) {
                return CollectionsKt.emptyList();
            }
            double d19 = (1.0d / d18) - 0.25d;
            if (d19 < 0.0d) {
                float sqrt = (float) (Math.sqrt(d18) / 1.99999d);
                return arcToCubics(x0, y0, x1, y1, a * sqrt, b * sqrt, theta, isMoreThanHalf, isPositiveArc);
            }
            double sqrt2 = Math.sqrt(d19);
            double d20 = d13 * sqrt2;
            double d21 = sqrt2 * d14;
            if (isMoreThanHalf == isPositiveArc) {
                d = d16 - d21;
                d2 = d17 + d20;
            } else {
                d = d16 + d21;
                d2 = d17 - d20;
            }
            double atan2 = Math.atan2(d9 - d2, d6 - d);
            double atan22 = Math.atan2(d12 - d2, d11 - d) - atan2;
            if (isPositiveArc != (atan22 >= 0.0d)) {
                atan22 = atan22 > 0.0d ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
            }
            double d22 = d * d5;
            double d23 = d2 * d8;
            return arcToBezier((float) ((d22 * cos) - (d23 * sin)), (float) ((d22 * sin) + (d23 * cos)), a, b, x0, y0, (float) d3, (float) atan2, (float) atan22);
        }

        private final List<Cubic> arcToBezier(float cx, float cy, float rx, float ry, float e1x, float e1y, float theta, float start, float sweep) {
            ArrayList arrayList = new ArrayList();
            float f = 4;
            int ceil = (int) Math.ceil(Math.abs((sweep * f) / 3.141592653589793d));
            double d = theta;
            float cos = (float) Math.cos(d);
            float sin = (float) Math.sin(d);
            float f2 = start;
            double d2 = f2;
            float cos2 = (float) Math.cos(d2);
            float sin2 = (float) Math.sin(d2);
            float f3 = -rx;
            float f4 = f3 * cos;
            float f5 = ry * sin;
            float f6 = (f4 * sin2) - (f5 * cos2);
            float f7 = f3 * sin;
            float f8 = ry * cos;
            float f9 = (sin2 * f7) + (cos2 * f8);
            float f10 = sweep / ceil;
            int i = 0;
            float f11 = e1x;
            float f12 = e1y;
            while (i < ceil) {
                int i2 = ceil;
                float f13 = f2 + f10;
                int i3 = i;
                float f14 = f11;
                double d3 = f13;
                ArrayList arrayList2 = arrayList;
                float f15 = f;
                float sin3 = (float) Math.sin(d3);
                float cos3 = (float) Math.cos(d3);
                float f16 = (cx + ((rx * cos) * cos3)) - (f5 * sin3);
                float f17 = cy + (rx * sin * cos3) + (f8 * sin3);
                float f18 = (f4 * sin3) - (f5 * cos3);
                float f19 = (sin3 * f7) + (cos3 * f8);
                float f20 = f13 - f2;
                float f21 = sin;
                float tan = (float) Math.tan(f20 / 2);
                float sin4 = (((float) Math.sin(f20)) * (((float) Math.sqrt(f15 + ((r4 * tan) * tan))) - 1)) / 3;
                arrayList2.add(CubicKt.Cubic(f14, f12, f14 + (f6 * sin4), f12 + (f9 * sin4), f16 - (sin4 * f18), f17 - (sin4 * f19), f16, f17));
                f2 = f13;
                sin = f21;
                f9 = f19;
                arrayList = arrayList2;
                f11 = f16;
                f12 = f17;
                f6 = f18;
                cos = cos;
                ceil = i2;
                i = i3 + 1;
                f = f15;
            }
            return arrayList;
        }
    }
}
