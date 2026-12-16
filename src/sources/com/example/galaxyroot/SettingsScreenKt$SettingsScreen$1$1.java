package com.example.galaxyroot;

import android.content.Context;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: SettingsScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes2.dex */
final class SettingsScreenKt$SettingsScreen$1$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $autorestart$delegate;
    final /* synthetic */ MutableState<Boolean> $autostart$delegate;
    final /* synthetic */ Context $context;

    SettingsScreenKt$SettingsScreen$1$1(Context context, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2) {
        this.$context = context;
        this.$autostart$delegate = mutableState;
        this.$autorestart$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        boolean SettingsScreen$lambda$1;
        boolean SettingsScreen$lambda$4;
        if ((i & 3) != 2 || !composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1415255690, i, -1, "com.example.galaxyroot.SettingsScreen.<anonymous>.<anonymous> (SettingsScreen.kt:59)");
            }
            String stringResource = StringResources_androidKt.stringResource(R.string.settings_autostart, composer, 0);
            SettingsScreen$lambda$1 = SettingsScreenKt.SettingsScreen$lambda$1(this.$autostart$delegate);
            composer.startReplaceGroup(254039272);
            boolean changedInstance = composer.changedInstance(this.$context);
            final Context context = this.$context;
            final MutableState<Boolean> mutableState = this.$autostart$delegate;
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.example.galaxyroot.SettingsScreenKt$SettingsScreen$1$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit invoke$lambda$1$lambda$0;
                        invoke$lambda$1$lambda$0 = SettingsScreenKt$SettingsScreen$1$1.invoke$lambda$1$lambda$0(context, mutableState, ((Boolean) obj).booleanValue());
                        return invoke$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            composer.endReplaceGroup();
            SettingsScreenKt.SwitchRow(stringResource, SettingsScreen$lambda$1, (Function1) rememberedValue, composer, 0);
            DividerKt.m1752HorizontalDivider9IZ8Weo(PaddingKt.m683paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6300constructorimpl(4), 1, null), 0.0f, Color.m3839copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOutlineVariant(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), composer, 6, 2);
            String stringResource2 = StringResources_androidKt.stringResource(R.string.settings_autorestart, composer, 0);
            SettingsScreen$lambda$4 = SettingsScreenKt.SettingsScreen$lambda$4(this.$autorestart$delegate);
            composer.startReplaceGroup(254054796);
            boolean changedInstance2 = composer.changedInstance(this.$context);
            final Context context2 = this.$context;
            final MutableState<Boolean> mutableState2 = this.$autorestart$delegate;
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.example.galaxyroot.SettingsScreenKt$SettingsScreen$1$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit invoke$lambda$3$lambda$2;
                        invoke$lambda$3$lambda$2 = SettingsScreenKt$SettingsScreen$1$1.invoke$lambda$3$lambda$2(context2, mutableState2, ((Boolean) obj).booleanValue());
                        return invoke$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            composer.endReplaceGroup();
            SettingsScreenKt.SwitchRow(stringResource2, SettingsScreen$lambda$4, (Function1) rememberedValue2, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Context context, MutableState mutableState, boolean z) {
        SettingsScreenKt.SettingsScreen$lambda$2(mutableState, z);
        AppSettings.INSTANCE.setAutostart(context, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(Context context, MutableState mutableState, boolean z) {
        SettingsScreenKt.SettingsScreen$lambda$5(mutableState, z);
        AppSettings.INSTANCE.setAutorestart(context, z);
        return Unit.INSTANCE;
    }
}
