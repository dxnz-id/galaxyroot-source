package com.example.galaxyroot;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.graphics.shapes.Morph;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: M3LoadingIndicator.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.example.galaxyroot.M3LoadingIndicatorKt$M3LoadingIndicator$1$1", f = "M3LoadingIndicator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
final class M3LoadingIndicatorKt$M3LoadingIndicator$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Animatable<Float, AnimationVector1D> $globalRotation;
    final /* synthetic */ MutableIntState $morphIndex$delegate;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $morphProgress;
    final /* synthetic */ List<Morph> $morphs;
    final /* synthetic */ MutableFloatState $rotationTarget$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    M3LoadingIndicatorKt$M3LoadingIndicator$1$1(Animatable<Float, AnimationVector1D> animatable, List<Morph> list, MutableIntState mutableIntState, MutableFloatState mutableFloatState, Animatable<Float, AnimationVector1D> animatable2, Continuation<? super M3LoadingIndicatorKt$M3LoadingIndicator$1$1> continuation) {
        super(2, continuation);
        this.$morphProgress = animatable;
        this.$morphs = list;
        this.$morphIndex$delegate = mutableIntState;
        this.$rotationTarget$delegate = mutableFloatState;
        this.$globalRotation = animatable2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        M3LoadingIndicatorKt$M3LoadingIndicator$1$1 m3LoadingIndicatorKt$M3LoadingIndicator$1$1 = new M3LoadingIndicatorKt$M3LoadingIndicator$1$1(this.$morphProgress, this.$morphs, this.$morphIndex$delegate, this.$rotationTarget$delegate, this.$globalRotation, continuation);
        m3LoadingIndicatorKt$M3LoadingIndicator$1$1.L$0 = obj;
        return m3LoadingIndicatorKt$M3LoadingIndicator$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((M3LoadingIndicatorKt$M3LoadingIndicator$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: M3LoadingIndicator.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.example.galaxyroot.M3LoadingIndicatorKt$M3LoadingIndicator$1$1$1", f = "M3LoadingIndicator.kt", i = {0, 0, 0, 1, 1}, l = {294, 295}, m = "invokeSuspend", n = {"$this$launch", "morphSpec", "step", "$this$launch", "morphSpec"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    /* renamed from: com.example.galaxyroot.M3LoadingIndicatorKt$M3LoadingIndicator$1$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableIntState $morphIndex$delegate;
        final /* synthetic */ Animatable<Float, AnimationVector1D> $morphProgress;
        final /* synthetic */ List<Morph> $morphs;
        final /* synthetic */ MutableFloatState $rotationTarget$delegate;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Animatable<Float, AnimationVector1D> animatable, List<Morph> list, MutableIntState mutableIntState, MutableFloatState mutableFloatState, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$morphProgress = animatable;
            this.$morphs = list;
            this.$morphIndex$delegate = mutableIntState;
            this.$rotationTarget$delegate = mutableFloatState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$morphProgress, this.$morphs, this.$morphIndex$delegate, this.$rotationTarget$delegate, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0090 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0091  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0091 -> B:6:0x004b). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r13.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L34
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r1 = r13.L$1
                androidx.compose.animation.core.SpringSpec r1 = (androidx.compose.animation.core.SpringSpec) r1
                java.lang.Object r4 = r13.L$0
                kotlinx.coroutines.CoroutineScope r4 = (kotlinx.coroutines.CoroutineScope) r4
                kotlin.ResultKt.throwOnFailure(r14)
                r14 = r4
                goto L4b
            L1b:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L23:
                java.lang.Object r1 = r13.L$2
                kotlinx.coroutines.Deferred r1 = (kotlinx.coroutines.Deferred) r1
                java.lang.Object r4 = r13.L$1
                androidx.compose.animation.core.SpringSpec r4 = (androidx.compose.animation.core.SpringSpec) r4
                java.lang.Object r5 = r13.L$0
                kotlinx.coroutines.CoroutineScope r5 = (kotlinx.coroutines.CoroutineScope) r5
                kotlin.ResultKt.throwOnFailure(r14)
                r14 = r5
                goto L7e
            L34:
                kotlin.ResultKt.throwOnFailure(r14)
                java.lang.Object r14 = r13.L$0
                kotlinx.coroutines.CoroutineScope r14 = (kotlinx.coroutines.CoroutineScope) r14
                r1 = 1036831949(0x3dcccccd, float:0.1)
                java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
                r4 = 1058642330(0x3f19999a, float:0.6)
                r5 = 1128792064(0x43480000, float:200.0)
                androidx.compose.animation.core.SpringSpec r1 = androidx.compose.animation.core.AnimationSpecKt.spring(r4, r5, r1)
            L4b:
                com.example.galaxyroot.M3LoadingIndicatorKt$M3LoadingIndicator$1$1$1$step$1 r11 = new com.example.galaxyroot.M3LoadingIndicatorKt$M3LoadingIndicator$1$1$1$step$1
                androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r5 = r13.$morphProgress
                java.util.List<androidx.graphics.shapes.Morph> r7 = r13.$morphs
                androidx.compose.runtime.MutableIntState r8 = r13.$morphIndex$delegate
                androidx.compose.runtime.MutableFloatState r9 = r13.$rotationTarget$delegate
                r10 = 0
                r4 = r11
                r6 = r1
                r4.<init>(r5, r6, r7, r8, r9, r10)
                r7 = r11
                kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
                r8 = 3
                r9 = 0
                r5 = 0
                r6 = 0
                r4 = r14
                kotlinx.coroutines.Deferred r4 = kotlinx.coroutines.BuildersKt.async$default(r4, r5, r6, r7, r8, r9)
                r5 = r13
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                r13.L$0 = r14
                r13.L$1 = r1
                r13.L$2 = r4
                r13.label = r3
                r6 = 650(0x28a, double:3.21E-321)
                java.lang.Object r5 = kotlinx.coroutines.DelayKt.delay(r6, r5)
                if (r5 != r0) goto L7b
                return r0
            L7b:
                r12 = r4
                r4 = r1
                r1 = r12
            L7e:
                r5 = r13
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                r13.L$0 = r14
                r13.L$1 = r4
                r6 = 0
                r13.L$2 = r6
                r13.label = r2
                java.lang.Object r1 = r1.await(r5)
                if (r1 != r0) goto L91
                return r0
            L91:
                r1 = r4
                goto L4b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.galaxyroot.M3LoadingIndicatorKt$M3LoadingIndicator$1$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.$morphProgress, this.$morphs, this.$morphIndex$delegate, this.$rotationTarget$delegate, null), 3, null);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.$globalRotation, null), 3, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /* compiled from: M3LoadingIndicator.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.example.galaxyroot.M3LoadingIndicatorKt$M3LoadingIndicator$1$1$2", f = "M3LoadingIndicator.kt", i = {}, l = {299}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.example.galaxyroot.M3LoadingIndicatorKt$M3LoadingIndicator$1$1$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Animatable<Float, AnimationVector1D> $globalRotation;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Animatable<Float, AnimationVector1D> animatable, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$globalRotation = animatable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$globalRotation, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (Animatable.animateTo$default(this.$globalRotation, Boxing.boxFloat(360.0f), AnimationSpecKt.m139infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(4666, 0, EasingKt.getLinearEasing(), 2, null), RepeatMode.Restart, 0L, 4, null), null, null, this, 12, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }
}
