package com.example.galaxyroot;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationEndReason;
import androidx.compose.animation.core.AnimationResult;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.SpringSpec;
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
import kotlinx.coroutines.CoroutineScope;

/* compiled from: M3LoadingIndicator.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.example.galaxyroot.M3LoadingIndicatorKt$M3LoadingIndicator$1$1$1$step$1", f = "M3LoadingIndicator.kt", i = {}, l = {286, 289}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
final class M3LoadingIndicatorKt$M3LoadingIndicator$1$1$1$step$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableIntState $morphIndex$delegate;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $morphProgress;
    final /* synthetic */ SpringSpec<Float> $morphSpec;
    final /* synthetic */ List<Morph> $morphs;
    final /* synthetic */ MutableFloatState $rotationTarget$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    M3LoadingIndicatorKt$M3LoadingIndicator$1$1$1$step$1(Animatable<Float, AnimationVector1D> animatable, SpringSpec<Float> springSpec, List<Morph> list, MutableIntState mutableIntState, MutableFloatState mutableFloatState, Continuation<? super M3LoadingIndicatorKt$M3LoadingIndicator$1$1$1$step$1> continuation) {
        super(2, continuation);
        this.$morphProgress = animatable;
        this.$morphSpec = springSpec;
        this.$morphs = list;
        this.$morphIndex$delegate = mutableIntState;
        this.$rotationTarget$delegate = mutableFloatState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new M3LoadingIndicatorKt$M3LoadingIndicator$1$1$1$step$1(this.$morphProgress, this.$morphSpec, this.$morphs, this.$morphIndex$delegate, this.$rotationTarget$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((M3LoadingIndicatorKt$M3LoadingIndicator$1$1$1$step$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int M3LoadingIndicator_wBJOh4Y$lambda$16;
        float M3LoadingIndicator_wBJOh4Y$lambda$13;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = Animatable.animateTo$default(this.$morphProgress, Boxing.boxFloat(1.0f), this.$morphSpec, null, null, this, 12, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                MutableFloatState mutableFloatState = this.$rotationTarget$delegate;
                M3LoadingIndicator_wBJOh4Y$lambda$13 = M3LoadingIndicatorKt.M3LoadingIndicator_wBJOh4Y$lambda$13(mutableFloatState);
                mutableFloatState.setFloatValue((M3LoadingIndicator_wBJOh4Y$lambda$13 + 90.0f) % 360.0f);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((AnimationResult) obj).getEndReason() == AnimationEndReason.Finished) {
            MutableIntState mutableIntState = this.$morphIndex$delegate;
            M3LoadingIndicator_wBJOh4Y$lambda$16 = M3LoadingIndicatorKt.M3LoadingIndicator_wBJOh4Y$lambda$16(mutableIntState);
            mutableIntState.setIntValue((M3LoadingIndicator_wBJOh4Y$lambda$16 + 1) % this.$morphs.size());
            this.label = 2;
            if (this.$morphProgress.snapTo(Boxing.boxFloat(0.0f), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            MutableFloatState mutableFloatState2 = this.$rotationTarget$delegate;
            M3LoadingIndicator_wBJOh4Y$lambda$13 = M3LoadingIndicatorKt.M3LoadingIndicator_wBJOh4Y$lambda$13(mutableFloatState2);
            mutableFloatState2.setFloatValue((M3LoadingIndicator_wBJOh4Y$lambda$13 + 90.0f) % 360.0f);
        }
        return Unit.INSTANCE;
    }
}
