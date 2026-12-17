package com.mapbox.maps;

import L5.AbstractC0321z;
import L5.C0309n;
import L5.D;
import L5.F;
import L5.P;
import android.content.Context;
import android.util.TypedValue;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.Cancelable;
import com.mapbox.common.logger.LogPriority;
import java.lang.ref.WeakReference;
import o5.C1514n;
import s5.AbstractC1693g;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1783c;
import u5.AbstractC1789i;
import u5.InterfaceC1785e;

/* loaded from: classes.dex */
public final class UtilsKt {

    @InterfaceC1785e(c = "com.mapbox.maps.UtilsKt", f = "Utils.kt", l = {63}, m = "safeSystemCall")
    /* renamed from: com.mapbox.maps.UtilsKt$safeSystemCall$1, reason: invalid class name */
    public static final class AnonymousClass1<T> extends AbstractC1783c {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(InterfaceC1690d r12) {
            super(r12);
        }

        @Override // u5.AbstractC1781a
        public final Object invokeSuspend(Object r8) {
            this.result = r8;
            this.label |= Integer.MIN_VALUE;
            return UtilsKt.safeSystemCall(0, null, null, null, null, this);
        }
    }

    @InterfaceC1785e(c = "com.mapbox.maps.UtilsKt$safeSystemCall$2", f = "Utils.kt", l = {64}, m = "invokeSuspend")
    /* renamed from: com.mapbox.maps.UtilsKt$safeSystemCall$2, reason: invalid class name */
    public static final class AnonymousClass2 extends AbstractC1789i implements B5.e {
        final /* synthetic */ AbstractC0321z $dispatcher;
        final /* synthetic */ B5.c $operation;
        int label;

        @InterfaceC1785e(c = "com.mapbox.maps.UtilsKt$safeSystemCall$2$1", f = "Utils.kt", l = {65}, m = "invokeSuspend")
        /* renamed from: com.mapbox.maps.UtilsKt$safeSystemCall$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends AbstractC1789i implements B5.e {
            final /* synthetic */ B5.c $operation;
            int label;

            public AnonymousClass1(B5.c r12, InterfaceC1690d r22) {
                this.$operation = r12;
                super(2, r22);
            }

            @Override // u5.AbstractC1781a
            public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
                return new AnonymousClass1(this.$operation, r32);
            }

            public final Object invoke(D r12, InterfaceC1690d r22) {
                return ((AnonymousClass1) create(r12, r22)).invokeSuspend(C1514n.f14137a);
            }

            @Override // u5.AbstractC1781a
            public final Object invokeSuspend(Object r42) {
                EnumC1740a r02 = EnumC1740a.f15587a;
                int r12 = this.label;
                if (r12 == 0) goto L8;
                if (r12 != 1) goto L7;
                K2.h.R(r42);
            L11:
                return r42;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L8:
                K2.h.R(r42);
                B5.c r43 = this.$operation;
                this.label = 1;
                r42 = r43.invoke(this);
                if (r42 != r02) goto L11;
                return r02;
            }

            @Override // B5.e
            public /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
                return invoke((D) r12, (InterfaceC1690d) r22);
            }
        }

        public AnonymousClass2(AbstractC0321z r12, B5.c r22, InterfaceC1690d r32) {
            this.$dispatcher = r12;
            this.$operation = r22;
            super(2, r32);
        }

        @Override // u5.AbstractC1781a
        public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
            return new AnonymousClass2(this.$dispatcher, this.$operation, r42);
        }

        public final Object invoke(D r12, InterfaceC1690d r22) {
            return ((AnonymousClass2) create(r12, r22)).invokeSuspend(C1514n.f14137a);
        }

        @Override // u5.AbstractC1781a
        public final Object invokeSuspend(Object r6) {
            EnumC1740a r02 = EnumC1740a.f15587a;
            int r12 = this.label;
            if (r12 == 0) goto L8;
            if (r12 != 1) goto L7;
            K2.h.R(r6);
        L11:
            return r6;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            K2.h.R(r6);
            AbstractC0321z r62 = this.$dispatcher;
            AnonymousClass1 r13 = new AnonymousClass1(this.$operation, null);
            this.label = 1;
            r6 = F.G(r62, r13, this);
            if (r6 != r02) goto L11;
            return r02;
        }

        @Override // B5.e
        public /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
            return invoke((D) r12, (InterfaceC1690d) r22);
        }
    }

    @InterfaceC1785e(c = "com.mapbox.maps.UtilsKt", f = "Utils.kt", l = {98, LogPriority.NONE}, m = "safeSystemCallWithCallback")
    /* renamed from: com.mapbox.maps.UtilsKt$safeSystemCallWithCallback$1, reason: invalid class name and case insensitive filesystem */
    public static final class C09491<T> extends AbstractC1783c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C09491(InterfaceC1690d r12) {
            super(r12);
        }

        @Override // u5.AbstractC1781a
        public final Object invokeSuspend(Object r10) {
            this.result = r10;
            this.label |= Integer.MIN_VALUE;
            return UtilsKt.safeSystemCallWithCallback(0, null, null, null, null, null, null, this);
        }
    }

    @InterfaceC1785e(c = "com.mapbox.maps.UtilsKt$safeSystemCallWithCallback$2", f = "Utils.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.mapbox.maps.UtilsKt$safeSystemCallWithCallback$2, reason: invalid class name and case insensitive filesystem */
    public static final class C09502 extends AbstractC1789i implements B5.e {
        final /* synthetic */ B5.c $onResult;
        final /* synthetic */ T $result;
        int label;

        public C09502(B5.c r12, T r22, InterfaceC1690d r32) {
            this.$onResult = r12;
            this.$result = r22;
            super(2, r32);
        }

        @Override // u5.AbstractC1781a
        public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
            return new C09502(this.$onResult, this.$result, r42);
        }

        public final Object invoke(D r12, InterfaceC1690d r22) {
            return ((C09502) create(r12, r22)).invokeSuspend(C1514n.f14137a);
        }

        @Override // u5.AbstractC1781a
        public final Object invokeSuspend(Object r22) {
            EnumC1740a r02 = EnumC1740a.f15587a;
            if (this.label != 0) goto L7;
            K2.h.R(r22);
            this.$onResult.invoke(this.$result);
            return C1514n.f14137a;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Override // B5.e
        public /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
            return invoke((D) r12, (InterfaceC1690d) r22);
        }
    }

    public static final <T, R> R call(WeakReference<T> r12, B5.c r22) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        kotlin.jvm.internal.l.g(r22, "method");
        T r13 = r12.get();
        if (r13 == null) goto L7;
        return (R) r22.invoke(r13);
    L7:
        throw new IllegalStateException();
    }

    public static final <T> Object safeSystemCall(long r52, T r7, String r8, AbstractC0321z r9, B5.c r10, InterfaceC1690d r11) {
        if ((r11 instanceof AnonymousClass1) == false) goto L7;
        AnonymousClass1 r12 = (AnonymousClass1) r11;
        int r22 = r12.label;
        if ((r22 & Integer.MIN_VALUE) == 0) goto L7;
        r12.label = r22 - Integer.MIN_VALUE;
    L8:
        Object r112 = r12.result;
        EnumC1740a r23 = EnumC1740a.f15587a;
        int r32 = r12.label;
        if (r32 == 0) goto L18;
        if (r32 != 1) goto L17;
        r52 = r12.J$0;
        r8 = (String) r12.L$1;
        r7 = (T) r12.L$0;
        K2.h.R(r112);     // Catch: Exception -> L14
    L22:
        if (r112 != null) goto L30;
        MapboxLogger.logW(r8, "System call timed out after " + r52 + "ms, using fallback");     // Catch: Exception -> L14
        return r7;
    L30:
        return r112;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        K2.h.R(r112);
        AnonymousClass2 r113 = new AnonymousClass2(r9, r10, null);     // Catch: Exception -> L14
        r12.L$0 = r7;     // Catch: Exception -> L14
        r12.L$1 = r8;     // Catch: Exception -> L14
        r12.J$0 = r52;     // Catch: Exception -> L14
        r12.label = 1;     // Catch: Exception -> L14
        r112 = F.I(r52, r113, r12);     // Catch: Exception -> L14
        if (r112 != r23) goto L22;
        return r23;
    L14:
        e = move-exception;
        MapboxLogger.logE(r8, "System call failed: " + e.getMessage() + ", using fallback");
        return r7;
    L7:
        r12 = new AnonymousClass1(r11);
        goto L8
    }

    public static Object safeSystemCall$default(long r7, Object r9, String r10, AbstractC0321z r11, B5.c r12, InterfaceC1690d r13, int r14, Object r15) {
        if ((r14 & 1) == 0) goto L5;
        r7 = 5000;
    L5:
        long r02 = r7;
        if ((r14 & 4) == 0) goto L8;
        r10 = "SystemCall";
    L8:
        String r32 = r10;
        if ((r14 & 8) == 0) goto L12;
        r11 = P.f3565a;
    L12:
        return safeSystemCall(r02, r9, r32, r11, r12, r13);
    }

    public static final <T> Object safeSystemCallWithCallback(long r12, T r14, String r15, AbstractC0321z r16, AbstractC0321z r17, B5.c r18, B5.c r19, InterfaceC1690d r20) {
        if ((r20 instanceof C09491) == false) goto L7;
        C09491 r13 = (C09491) r20;
        int r22 = r13.label;
        if ((r22 & Integer.MIN_VALUE) == 0) goto L7;
        r13.label = r22 - Integer.MIN_VALUE;
    L8:
        Object r02 = r13.result;
        EnumC1740a r9 = EnumC1740a.f15587a;
        int r23 = r13.label;
        if (r23 == 0) goto L16;
        if (r23 == 1) goto L15;
        if (r23 != 2) goto L14;
        K2.h.R(r02);
    L23:
        return C1514n.f14137a;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        B5.c r24 = (B5.c) r13.L$1;
        AbstractC0321z r32 = (AbstractC0321z) r13.L$0;
        K2.h.R(r02);
        B5.c r11 = r24;
        Object r25 = r02;
        AbstractC0321z r03 = r32;
    L19:
        C09502 r33 = new C09502(r11, r25, null);
        r13.L$0 = null;
        r13.L$1 = null;
        r13.label = 2;
        if (F.G(r03, r33, r13) != r9) goto L23;
        return r9;
    L16:
        K2.h.R(r02);
        r03 = r17;
        r13.L$0 = r03;
        r11 = r19;
        r13.L$1 = r11;
        r13.label = 1;
        r25 = safeSystemCall(r12, r14, r15, r16, r18, r13);
        if (r25 != r9) goto L19;
        return r9;
    L7:
        r13 = new C09491(r20);
        goto L8
    }

    public static Object safeSystemCallWithCallback$default(long r11, Object r13, String r14, AbstractC0321z r15, AbstractC0321z r16, B5.c r17, B5.c r18, InterfaceC1690d r19, int r20, Object r21) {
        if ((r20 & 1) == 0) goto L5;
        long r22 = 5000;
    L7:
        if ((r20 & 4) == 0) goto L9;
        String r52 = "SystemCall";
    L11:
        if ((r20 & 8) == 0) goto L13;
        AbstractC0321z r6 = P.f3565a;
    L15:
        if ((r20 & 16) == 0) goto L17;
        S5.e r02 = P.f3565a;
        AbstractC0321z r7 = Q5.m.f5990a;
    L19:
        return safeSystemCallWithCallback(r22, r13, r52, r6, r7, r17, r18, r19);
    L17:
        r7 = r16;
        goto L19
    L13:
        r6 = r15;
        goto L15
    L9:
        r52 = r14;
        goto L11
    L5:
        r22 = r11;
        goto L7
    }

    public static final <E, V, T extends Expected<E, V>> Object suspendMapboxCancellableCoroutine(B5.c r22, InterfaceC1690d r32) {
        C0309n r02 = new C0309n(1, AbstractC1693g.H(r32));
        r02.s();
        r02.u(new UtilsKt$suspendMapboxCancellableCoroutine$2$1((Cancelable) r22.invoke(r02)));
        Object r23 = r02.r();
        EnumC1740a r33 = EnumC1740a.f15587a;
        return r23;
    }

    public static final <T extends Number> T toDP(T r12, Context r22) {
        kotlin.jvm.internal.l.g(r12, "<this>");
        kotlin.jvm.internal.l.g(r22, "context");
        return Float.valueOf(TypedValue.applyDimension(1, r12.floatValue(), r22.getResources().getDisplayMetrics()));
    }
}
