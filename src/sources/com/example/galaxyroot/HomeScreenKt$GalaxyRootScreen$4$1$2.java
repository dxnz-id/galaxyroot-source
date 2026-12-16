package com.example.galaxyroot;

import android.content.Context;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: HomeScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes2.dex */
final class HomeScreenKt$GalaxyRootScreen$4$1$2 implements Function3<AnimatedVisibilityScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Integer> $attempts$delegate;
    final /* synthetic */ State<Float> $buttonScale$delegate;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $installingKsu$delegate;
    final /* synthetic */ MutableInteractionSource $interactionSource;
    final /* synthetic */ MutableState<Boolean> $isActivated$delegate;
    final /* synthetic */ MutableState<Boolean> $isRunning$delegate;
    final /* synthetic */ MutableState<String> $ksuMessage$delegate;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ Function0<Unit> $startExploitation;
    final /* synthetic */ State<Color> $statusColor$delegate;
    final /* synthetic */ State<Color> $statusContentColor$delegate;
    final /* synthetic */ MutableState<String> $statusText$delegate;

    HomeScreenKt$GalaxyRootScreen$4$1$2(State<Float> state, Function0<Unit> function0, MutableInteractionSource mutableInteractionSource, CoroutineScope coroutineScope, Context context, State<Color> state2, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, State<Color> state3, MutableState<String> mutableState3, MutableState<Integer> mutableState4, MutableState<Boolean> mutableState5, MutableState<String> mutableState6) {
        this.$buttonScale$delegate = state;
        this.$startExploitation = function0;
        this.$interactionSource = mutableInteractionSource;
        this.$scope = coroutineScope;
        this.$context = context;
        this.$statusColor$delegate = state2;
        this.$isActivated$delegate = mutableState;
        this.$isRunning$delegate = mutableState2;
        this.$statusContentColor$delegate = state3;
        this.$statusText$delegate = mutableState3;
        this.$attempts$delegate = mutableState4;
        this.$installingKsu$delegate = mutableState5;
        this.$ksuMessage$delegate = mutableState6;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer, Integer num) {
        invoke(animatedVisibilityScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(androidx.compose.animation.AnimatedVisibilityScope r41, androidx.compose.runtime.Composer r42, int r43) {
        /*
            Method dump skipped, instructions count: 841
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.galaxyroot.HomeScreenKt$GalaxyRootScreen$4$1$2.invoke(androidx.compose.animation.AnimatedVisibilityScope, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$1$lambda$0(State state, GraphicsLayerScope graphicsLayer) {
        float GalaxyRootScreen$lambda$32;
        float GalaxyRootScreen$lambda$322;
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        GalaxyRootScreen$lambda$32 = HomeScreenKt.GalaxyRootScreen$lambda$32(state);
        graphicsLayer.setScaleX(GalaxyRootScreen$lambda$32);
        GalaxyRootScreen$lambda$322 = HomeScreenKt.GalaxyRootScreen$lambda$32(state);
        graphicsLayer.setScaleY(GalaxyRootScreen$lambda$322);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3$lambda$2(CoroutineScope coroutineScope, MutableState mutableState, Context context, MutableState mutableState2) {
        boolean GalaxyRootScreen$lambda$25;
        GalaxyRootScreen$lambda$25 = HomeScreenKt.GalaxyRootScreen$lambda$25(mutableState);
        if (!GalaxyRootScreen$lambda$25) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new HomeScreenKt$GalaxyRootScreen$4$1$2$1$5$1$1(context, mutableState, mutableState2, null), 3, null);
        }
        return Unit.INSTANCE;
    }
}
