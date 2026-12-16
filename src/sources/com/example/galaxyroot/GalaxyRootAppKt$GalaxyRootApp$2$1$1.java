package com.example.galaxyroot;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableIntState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: GalaxyRootApp.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes2.dex */
final class GalaxyRootAppKt$GalaxyRootApp$2$1$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableIntState $tab$delegate;

    GalaxyRootAppKt$GalaxyRootApp$2$1$1(MutableIntState mutableIntState) {
        this.$tab$delegate = mutableIntState;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        int GalaxyRootApp$lambda$6;
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-906047278, i, -1, "com.example.galaxyroot.GalaxyRootApp.<anonymous>.<anonymous>.<anonymous> (GalaxyRootApp.kt:83)");
        }
        GalaxyRootApp$lambda$6 = GalaxyRootAppKt.GalaxyRootApp$lambda$6(this.$tab$delegate);
        composer.startReplaceGroup(-547291315);
        boolean changed = composer.changed(this.$tab$delegate);
        final MutableIntState mutableIntState = this.$tab$delegate;
        Object rememberedValue = composer.rememberedValue();
        if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.example.galaxyroot.GalaxyRootAppKt$GalaxyRootApp$2$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit invoke$lambda$1$lambda$0;
                    invoke$lambda$1$lambda$0 = GalaxyRootAppKt$GalaxyRootApp$2$1$1.invoke$lambda$1$lambda$0(MutableIntState.this, ((Integer) obj).intValue());
                    return invoke$lambda$1$lambda$0;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        composer.endReplaceGroup();
        GalaxyRootAppKt.AppBottomBar(GalaxyRootApp$lambda$6, (Function1) rememberedValue, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
