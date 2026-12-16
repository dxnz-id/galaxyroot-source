package com.example.galaxyroot;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: HomeScreen.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.example.galaxyroot.HomeScreenKt", f = "HomeScreen.kt", i = {0, 1}, l = {167, 168}, m = "GalaxyRootScreen$handleFailure", n = {"context", "context"}, s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
final class HomeScreenKt$GalaxyRootScreen$handleFailure$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    HomeScreenKt$GalaxyRootScreen$handleFailure$1(Continuation<? super HomeScreenKt$GalaxyRootScreen$handleFailure$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object GalaxyRootScreen$handleFailure;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        GalaxyRootScreen$handleFailure = HomeScreenKt.GalaxyRootScreen$handleFailure(null, null, null, null, null, 0, null, this);
        return GalaxyRootScreen$handleFailure;
    }
}
