package com.example.galaxyroot;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.res.StringResources_androidKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SettingsScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes2.dex */
final class SettingsScreenKt$SettingsScreen$1$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Function1<String, Unit> $onThemeChange;
    final /* synthetic */ String $themeMode;

    /* JADX WARN: Multi-variable type inference failed */
    SettingsScreenKt$SettingsScreen$1$3(String str, Function1<? super String, Unit> function1) {
        this.$themeMode = str;
        this.$onThemeChange = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer composer, int i) {
        if ((i & 3) != 2 || !composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(485917870, i, -1, "com.example.galaxyroot.SettingsScreen.<anonymous>.<anonymous> (SettingsScreen.kt:97)");
            }
            List<Pair> listOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("system", Integer.valueOf(R.string.theme_system)), TuplesKt.to(AppSettings.THEME_LIGHT, Integer.valueOf(R.string.theme_light)), TuplesKt.to(AppSettings.THEME_DARK, Integer.valueOf(R.string.theme_dark))});
            String str = this.$themeMode;
            final Function1<String, Unit> function1 = this.$onThemeChange;
            for (Pair pair : listOf) {
                final String str2 = (String) pair.component1();
                String stringResource = StringResources_androidKt.stringResource(((Number) pair.component2()).intValue(), composer, 0);
                boolean areEqual = Intrinsics.areEqual(str, str2);
                composer.startReplaceGroup(506768367);
                boolean changed = composer.changed(function1) | composer.changed(str2);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.example.galaxyroot.SettingsScreenKt$SettingsScreen$1$3$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit invoke$lambda$2$lambda$1$lambda$0;
                            invoke$lambda$2$lambda$1$lambda$0 = SettingsScreenKt$SettingsScreen$1$3.invoke$lambda$2$lambda$1$lambda$0(Function1.this, str2);
                            return invoke$lambda$2$lambda$1$lambda$0;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                composer.endReplaceGroup();
                SettingsScreenKt.OptionRow(stringResource, areEqual, (Function0) rememberedValue, composer, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }
}
