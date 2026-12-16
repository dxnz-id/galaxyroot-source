package com.example.galaxyroot;

import androidx.collection.FloatFloatPair;
import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.core.app.NotificationCompat;
import androidx.graphics.shapes.CornerRounding;
import androidx.graphics.shapes.Cubic;
import androidx.graphics.shapes.Morph;
import androidx.graphics.shapes.PointTransformer;
import androidx.graphics.shapes.RoundedPolygon;
import androidx.graphics.shapes.RoundedPolygonKt;
import androidx.graphics.shapes.ShapesKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* compiled from: M3LoadingIndicator.kt */
@Metadata(d1 = {"\u0000f\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0002\u001a@\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0005H\u0002\u001a(\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0002\u001a\u0014\u0010\u0019\u001a\u00020\u0012*\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0005H\u0002\u001a\u001c\u0010\u001b\u001a\u00020\u0012*\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005H\u0002\u001a\u001c\u00100\u001a\u000201*\u00020'2\u0006\u00102\u001a\u00020\u00052\u0006\u00103\u001a\u000201H\u0002\u001aI\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00182\b\b\u0002\u00107\u001a\u00020\u00182\b\b\u0002\u00108\u001a\u00020\u00182\b\b\u0002\u00109\u001a\u00020:2\b\b\u0002\u0010;\u001a\u00020<2\b\b\u0002\u0010=\u001a\u00020<H\u0001¢\u0006\u0004\b>\u0010?\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u001e\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u001f\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010 \u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010!\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\"\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010#\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010$\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00120\u0014X\u0082\u0004¢\u0006\u0002\n\u0000\"!\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b(\u0010)\"\u001b\u0010,\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010+\u001a\u0004\b-\u0010.¨\u0006@²\u0006\n\u0010A\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010B\u001a\u00020\u0003X\u008a\u008e\u0002"}, d2 = {"MorphIntervalMillis", "", "GlobalRotationDurationMillis", "", "RotationPerShapeDegrees", "", "ActiveIndicatorScale", "cornerRound15", "Landroidx/graphics/shapes/CornerRounding;", "cornerRound50", "angleDegrees", "x", "y", "rotatePoint", "Lkotlin/Pair;", "centerX", "centerY", "customPolygon", "Landroidx/graphics/shapes/RoundedPolygon;", "points", "", "Lcom/example/galaxyroot/PointNRound;", "reps", "mirroring", "", "rotateBy", "degrees", "scaleBy", "sx", "sy", "softBurst", "cookie9", "pentagon", "pill", "sunny", "cookie4", "oval", "loadingPolygons", "loadingMorphs", "Landroidx/graphics/shapes/Morph;", "getLoadingMorphs", "()Ljava/util/List;", "loadingMorphs$delegate", "Lkotlin/Lazy;", "loadingScaleFactor", "getLoadingScaleFactor", "()F", "loadingScaleFactor$delegate", "writeTo", "Landroidx/compose/ui/graphics/Path;", NotificationCompat.CATEGORY_PROGRESS, "path", "M3LoadingIndicator", "", "active", "completed", "contained", "modifier", "Landroidx/compose/ui/Modifier;", "indicatorColor", "Landroidx/compose/ui/graphics/Color;", "containerColor", "M3LoadingIndicator-wBJOh4Y", "(ZZZLandroidx/compose/ui/Modifier;JJLandroidx/compose/runtime/Composer;II)V", "app_release", "rotationTarget", "morphIndex"}, k = 2, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class M3LoadingIndicatorKt {
    private static final float ActiveIndicatorScale = 0.7916667f;
    private static final int GlobalRotationDurationMillis = 4666;
    private static final long MorphIntervalMillis = 650;
    private static final float RotationPerShapeDegrees = 90.0f;
    private static final RoundedPolygon cookie4;
    private static final RoundedPolygon cookie9;
    private static final CornerRounding cornerRound15;
    private static final CornerRounding cornerRound50;
    private static final Lazy loadingMorphs$delegate;
    private static final List<RoundedPolygon> loadingPolygons;
    private static final Lazy loadingScaleFactor$delegate;
    private static final RoundedPolygon oval;
    private static final RoundedPolygon pentagon;
    private static final RoundedPolygon pill;
    private static final RoundedPolygon softBurst;
    private static final RoundedPolygon sunny;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M3LoadingIndicator_wBJOh4Y$lambda$26(boolean z, boolean z2, boolean z3, Modifier modifier, long j, long j2, int i, int i2, Composer composer, int i3) {
        m6661M3LoadingIndicatorwBJOh4Y(z, z2, z3, modifier, j, j2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static {
        CornerRounding cornerRounding = new CornerRounding(0.15f, 0.0f, 2, null);
        cornerRound15 = cornerRounding;
        CornerRounding cornerRounding2 = new CornerRounding(0.5f, 0.0f, 2, null);
        cornerRound50 = cornerRounding2;
        RoundedPolygon customPolygon$default = customPolygon$default(CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound(0.193f, 0.277f, new CornerRounding(0.053f, 0.0f, 2, null)), new PointNRound(0.176f, 0.055f, new CornerRounding(0.053f, 0.0f, 2, null))}), 10, false, 4, null);
        softBurst = customPolygon$default;
        RoundedPolygon rotateBy = rotateBy(ShapesKt.star$default(RoundedPolygon.INSTANCE, 9, 0.0f, 0.8f, cornerRounding2, null, null, 0.0f, 0.0f, 242, null), -90.0f);
        cookie9 = rotateBy;
        RoundedPolygon customPolygon = customPolygon(CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound(0.5f, -0.009f, new CornerRounding(0.172f, 0.0f, 2, null)), new PointNRound(1.03f, 0.365f, new CornerRounding(0.164f, 0.0f, 2, null)), new PointNRound(0.828f, 0.97f, new CornerRounding(0.169f, 0.0f, 2, null))}), 1, true);
        pentagon = customPolygon;
        RoundedPolygon customPolygon2 = customPolygon(CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound(0.961f, 0.039f, new CornerRounding(0.426f, 0.0f, 2, null)), new PointNRound(1.001f, 0.428f, CornerRounding.Unrounded), new PointNRound(1.0f, 0.609f, new CornerRounding(1.0f, 0.0f, 2, null))}), 2, true);
        pill = customPolygon2;
        RoundedPolygon star$default = ShapesKt.star$default(RoundedPolygon.INSTANCE, 8, 0.0f, 0.8f, cornerRounding, null, null, 0.0f, 0.0f, 242, null);
        sunny = star$default;
        RoundedPolygon customPolygon$default2 = customPolygon$default(CollectionsKt.listOf((Object[]) new PointNRound[]{new PointNRound(1.237f, 1.236f, new CornerRounding(0.258f, 0.0f, 2, null)), new PointNRound(0.5f, 0.918f, new CornerRounding(0.233f, 0.0f, 2, null))}), 4, false, 4, null);
        cookie4 = customPolygon$default2;
        RoundedPolygon rotateBy2 = rotateBy(scaleBy(ShapesKt.circle$default(RoundedPolygon.INSTANCE, 0, 0.0f, 0.0f, 0.0f, 15, null), 1.0f, 0.64f), -45.0f);
        oval = rotateBy2;
        loadingPolygons = CollectionsKt.listOf((Object[]) new RoundedPolygon[]{customPolygon$default.normalized(), rotateBy.normalized(), customPolygon.normalized(), customPolygon2.normalized(), star$default.normalized(), customPolygon$default2.normalized(), rotateBy2.normalized()});
        loadingMorphs$delegate = LazyKt.lazy(new Function0() { // from class: com.example.galaxyroot.M3LoadingIndicatorKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List loadingMorphs_delegate$lambda$8;
                loadingMorphs_delegate$lambda$8 = M3LoadingIndicatorKt.loadingMorphs_delegate$lambda$8();
                return loadingMorphs_delegate$lambda$8;
            }
        });
        loadingScaleFactor$delegate = LazyKt.lazy(new Function0() { // from class: com.example.galaxyroot.M3LoadingIndicatorKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float loadingScaleFactor_delegate$lambda$9;
                loadingScaleFactor_delegate$lambda$9 = M3LoadingIndicatorKt.loadingScaleFactor_delegate$lambda$9();
                return Float.valueOf(loadingScaleFactor_delegate$lambda$9);
            }
        });
    }

    private static final float angleDegrees(float f, float f2) {
        return (((float) Math.atan2(f2, f)) * 180.0f) / 3.1415927f;
    }

    static /* synthetic */ Pair rotatePoint$default(float f, float f2, float f3, float f4, float f5, int i, Object obj) {
        if ((i & 8) != 0) {
            f4 = 0.5f;
        }
        if ((i & 16) != 0) {
            f5 = 0.5f;
        }
        return rotatePoint(f, f2, f3, f4, f5);
    }

    private static final Pair<Float, Float> rotatePoint(float f, float f2, float f3, float f4, float f5) {
        float f6 = f - f4;
        float f7 = f2 - f5;
        double radians = (float) Math.toRadians(f3);
        return TuplesKt.to(Float.valueOf((f4 + (((float) Math.cos(radians)) * f6)) - (((float) Math.sin(radians)) * f7)), Float.valueOf(f5 + (f6 * ((float) Math.sin(radians))) + (f7 * ((float) Math.cos(radians)))));
    }

    static /* synthetic */ RoundedPolygon customPolygon$default(List list, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return customPolygon(list, i, z);
    }

    private static final RoundedPolygon customPolygon(List<PointNRound> list, int i, boolean z) {
        int i2;
        ArrayList arrayList;
        float floatValue;
        List list2;
        int i3 = 0;
        int i4 = 2;
        if (z) {
            List createListBuilder = CollectionsKt.createListBuilder();
            List<PointNRound> list3 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (PointNRound pointNRound : list3) {
                arrayList2.add(Float.valueOf(angleDegrees(pointNRound.getX() - 0.5f, pointNRound.getY() - 0.5f)));
            }
            ArrayList arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            for (PointNRound pointNRound2 : list3) {
                arrayList4.add(Float.valueOf((float) Math.sqrt(((pointNRound2.getX() - 0.5f) * (pointNRound2.getX() - 0.5f)) + ((pointNRound2.getY() - 0.5f) * (pointNRound2.getY() - 0.5f)))));
            }
            ArrayList arrayList5 = arrayList4;
            int i5 = i * 2;
            float f = 360.0f / i5;
            int i6 = 0;
            while (i6 < i5) {
                Iterator<Integer> it = CollectionsKt.getIndices(list).iterator();
                while (it.hasNext()) {
                    int nextInt = ((IntIterator) it).nextInt();
                    int i7 = i6 % 2;
                    if (i7 != 0) {
                        nextInt = CollectionsKt.getLastIndex(list) - nextInt;
                    }
                    if (nextInt > 0 || i7 == 0) {
                        float f2 = i6 * f;
                        if (i7 == 0) {
                            floatValue = ((Number) arrayList3.get(nextInt)).floatValue();
                        } else {
                            floatValue = (f - ((Number) arrayList3.get(nextInt)).floatValue()) + (i4 * ((Number) arrayList3.get(i3)).floatValue());
                        }
                        double radians = (float) Math.toRadians(f2 + floatValue);
                        PointNRound pointNRound3 = new PointNRound((((float) Math.cos(radians)) * ((Number) arrayList5.get(nextInt)).floatValue()) + 0.5f, (((float) Math.sin(radians)) * ((Number) arrayList5.get(nextInt)).floatValue()) + 0.5f, list.get(nextInt).getRounding());
                        list2 = createListBuilder;
                        list2.add(pointNRound3);
                    } else {
                        list2 = createListBuilder;
                    }
                    createListBuilder = list2;
                    i3 = 0;
                    i4 = 2;
                }
                i6++;
                i3 = 0;
                i4 = 2;
            }
            arrayList = CollectionsKt.build(createListBuilder);
            i2 = 0;
        } else {
            int size = list.size();
            i2 = 0;
            IntRange until = RangesKt.until(0, size * i);
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
            Iterator<Integer> it2 = until.iterator();
            while (it2.hasNext()) {
                PointNRound pointNRound4 = list.get(((IntIterator) it2).nextInt() % size);
                Pair rotatePoint$default = rotatePoint$default(pointNRound4.getX(), pointNRound4.getY(), ((r7 / size) * 360.0f) / i, 0.0f, 0.0f, 24, null);
                arrayList6.add(new PointNRound(((Number) rotatePoint$default.component1()).floatValue(), ((Number) rotatePoint$default.component2()).floatValue(), pointNRound4.getRounding()));
            }
            arrayList = arrayList6;
        }
        int size2 = arrayList.size() * 2;
        float[] fArr = new float[size2];
        for (int i8 = i2; i8 < size2; i8++) {
            fArr[i8] = i8 % 2 == 0 ? ((PointNRound) arrayList.get(i8 / 2)).getX() : ((PointNRound) arrayList.get(i8 / 2)).getY();
        }
        List list4 = arrayList;
        ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
        Iterator it3 = list4.iterator();
        while (it3.hasNext()) {
            arrayList7.add(((PointNRound) it3.next()).getRounding());
        }
        return RoundedPolygonKt.RoundedPolygon$default(fArr, null, arrayList7, 0.5f, 0.5f, 2, null);
    }

    private static final RoundedPolygon rotateBy(RoundedPolygon roundedPolygon, float f) {
        double radians = (float) Math.toRadians(f);
        final float cos = (float) Math.cos(radians);
        final float sin = (float) Math.sin(radians);
        return roundedPolygon.transformed(new PointTransformer() { // from class: com.example.galaxyroot.M3LoadingIndicatorKt$rotateBy$1
            @Override // androidx.graphics.shapes.PointTransformer
            /* renamed from: transform-XgqJiTY */
            public final long mo6613transformXgqJiTY(float f2, float f3) {
                float f4 = cos;
                float f5 = sin;
                return FloatFloatPair.m12constructorimpl((f2 * f4) - (f3 * f5), (f2 * f5) + (f3 * f4));
            }
        });
    }

    private static final RoundedPolygon scaleBy(RoundedPolygon roundedPolygon, final float f, final float f2) {
        return roundedPolygon.transformed(new PointTransformer() { // from class: com.example.galaxyroot.M3LoadingIndicatorKt$scaleBy$1
            @Override // androidx.graphics.shapes.PointTransformer
            /* renamed from: transform-XgqJiTY */
            public final long mo6613transformXgqJiTY(float f3, float f4) {
                return FloatFloatPair.m12constructorimpl(f3 * f, f4 * f2);
            }
        });
    }

    private static final List<Morph> getLoadingMorphs() {
        return (List) loadingMorphs$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List loadingMorphs_delegate$lambda$8() {
        IntRange indices = CollectionsKt.getIndices(loadingPolygons);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(indices, 10));
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            List<RoundedPolygon> list = loadingPolygons;
            arrayList.add(new Morph(list.get(nextInt), list.get((nextInt + 1) % list.size())));
        }
        return arrayList;
    }

    private static final float getLoadingScaleFactor() {
        return ((Number) loadingScaleFactor$delegate.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float loadingScaleFactor_delegate$lambda$9() {
        float f = 1.0f;
        for (RoundedPolygon roundedPolygon : loadingPolygons) {
            float[] calculateBounds$default = RoundedPolygon.calculateBounds$default(roundedPolygon, null, false, 3, null);
            float[] calculateMaxBounds$default = RoundedPolygon.calculateMaxBounds$default(roundedPolygon, null, 1, null);
            f = Math.min(f, Math.max((calculateBounds$default[2] - calculateBounds$default[0]) / (calculateMaxBounds$default[2] - calculateMaxBounds$default[0]), (calculateBounds$default[3] - calculateBounds$default[1]) / (calculateMaxBounds$default[3] - calculateMaxBounds$default[1])));
        }
        return f * ActiveIndicatorScale;
    }

    private static final Path writeTo(Morph morph, float f, Path path) {
        path.rewind();
        List<Cubic> asCubics = morph.asCubics(f);
        if (asCubics.isEmpty()) {
            return path;
        }
        path.moveTo(asCubics.get(0).getAnchor0X(), asCubics.get(0).getAnchor0Y());
        for (Cubic cubic : asCubics) {
            path.cubicTo(cubic.getControl0X(), cubic.getControl0Y(), cubic.getControl1X(), cubic.getControl1Y(), cubic.getAnchor1X(), cubic.getAnchor1Y());
        }
        path.close();
        return path;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x020d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02bf  */
    /* renamed from: M3LoadingIndicator-wBJOh4Y, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m6661M3LoadingIndicatorwBJOh4Y(final boolean r32, boolean r33, boolean r34, androidx.compose.ui.Modifier r35, long r36, long r38, androidx.compose.runtime.Composer r40, final int r41, final int r42) {
        /*
            Method dump skipped, instructions count: 925
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.galaxyroot.M3LoadingIndicatorKt.m6661M3LoadingIndicatorwBJOh4Y(boolean, boolean, boolean, androidx.compose.ui.Modifier, long, long, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float M3LoadingIndicator_wBJOh4Y$lambda$13(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int M3LoadingIndicator_wBJOh4Y$lambda$16(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M3LoadingIndicator_wBJOh4Y$lambda$22$lambda$21(String str, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M3LoadingIndicator_wBJOh4Y$lambda$25$lambda$24(boolean z, long j, boolean z2, long j2, long j3, boolean z3, List list, Animatable animatable, Path path, Animatable animatable2, MutableIntState mutableIntState, MutableFloatState mutableFloatState, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float m3667getMinDimensionimpl = Size.m3667getMinDimensionimpl(Canvas.mo4396getSizeNHjbRc());
        float f = m3667getMinDimensionimpl / 2.0f;
        if (z) {
            DrawScope.m4377drawCircleVaOC9Bg$default(Canvas, j, f, 0L, 0.0f, null, null, 0, 124, null);
        }
        if (z2) {
            if (z) {
                f *= ActiveIndicatorScale;
            }
            float f2 = f;
            DrawScope.m4377drawCircleVaOC9Bg$default(Canvas, j2, f2, 0L, 0.0f, null, null, 0, 124, null);
            float coerceAtLeast = RangesKt.coerceAtLeast(m3667getMinDimensionimpl * 0.055f, 1.5f);
            float f3 = f2 * 0.1f;
            float f4 = f2 * 0.34f;
            DrawScope.m4382drawLineNGM6Ib0$default(Canvas, j3, OffsetKt.Offset(Offset.m3599getXimpl(Canvas.mo4395getCenterF1C5BW0()) - (0.42f * f2), Offset.m3600getYimpl(Canvas.mo4395getCenterF1C5BW0()) + (0.02f * f2)), OffsetKt.Offset(Offset.m3599getXimpl(Canvas.mo4395getCenterF1C5BW0()) - f3, Offset.m3600getYimpl(Canvas.mo4395getCenterF1C5BW0()) + f4), coerceAtLeast, StrokeCap.INSTANCE.m4194getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
            DrawScope.m4382drawLineNGM6Ib0$default(Canvas, j3, OffsetKt.Offset(Offset.m3599getXimpl(Canvas.mo4395getCenterF1C5BW0()) - f3, Offset.m3600getYimpl(Canvas.mo4395getCenterF1C5BW0()) + f4), OffsetKt.Offset(Offset.m3599getXimpl(Canvas.mo4395getCenterF1C5BW0()) + (0.46f * f2), Offset.m3600getYimpl(Canvas.mo4395getCenterF1C5BW0()) - (f2 * 0.36f)), coerceAtLeast, StrokeCap.INSTANCE.m4194getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
            return Unit.INSTANCE;
        }
        if (!z3) {
            DrawScope.m4377drawCircleVaOC9Bg$default(Canvas, Color.m3839copywmQWz5c$default(j2, 0.32f, 0.0f, 0.0f, 0.0f, 14, null), 0.22f * f, 0L, 0.0f, null, null, 0, 124, null);
            return Unit.INSTANCE;
        }
        writeTo((Morph) list.get(M3LoadingIndicator_wBJOh4Y$lambda$16(mutableIntState) % list.size()), ((Number) animatable.getValue()).floatValue(), path);
        float loadingScaleFactor = m3667getMinDimensionimpl * getLoadingScaleFactor();
        float[] m4071constructorimpl$default = Matrix.m4071constructorimpl$default(null, 1, null);
        Matrix.m4085scaleimpl$default(m4071constructorimpl$default, loadingScaleFactor, loadingScaleFactor, 0.0f, 4, null);
        path.mo3734transform58bKbWc(m4071constructorimpl$default);
        path.mo3735translatek4lQ0M(Offset.m3603minusMKHz9U(Canvas.mo4395getCenterF1C5BW0(), path.getBounds().m3629getCenterF1C5BW0()));
        float floatValue = (((Number) animatable.getValue()).floatValue() * RotationPerShapeDegrees) + M3LoadingIndicator_wBJOh4Y$lambda$13(mutableFloatState) + ((Number) animatable2.getValue()).floatValue();
        long mo4395getCenterF1C5BW0 = Canvas.mo4395getCenterF1C5BW0();
        DrawContext drawContext = Canvas.getDrawContext();
        long mo4317getSizeNHjbRc = drawContext.mo4317getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo4323rotateUv8p0NA(floatValue, mo4395getCenterF1C5BW0);
            DrawScope.m4386drawPathLG529CI$default(Canvas, path, j2, 0.0f, Fill.INSTANCE, null, 0, 52, null);
            drawContext.getCanvas().restore();
            drawContext.mo4318setSizeuvyYCjk(mo4317getSizeNHjbRc);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            drawContext.getCanvas().restore();
            drawContext.mo4318setSizeuvyYCjk(mo4317getSizeNHjbRc);
            throw th;
        }
    }
}
