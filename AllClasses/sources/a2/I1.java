package a2;

import S.C0461b0;
import android.content.Context;
import android.content.SharedPreferences;
import d.C0966h;
import java.util.List;

/* loaded from: classes.dex */
public final class I1 implements B5.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f7799a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f7800b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f7801c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q5.c f7802d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f7803e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f7804f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ List f7805l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ S.X f7806m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ S.X f7807n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0966h f7808o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C0966h f7809p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C0966h f7810q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C0461b0 f7811r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ S.X f7812s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ S.X f7813t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ S.X f7814u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ S.X f7815v;

    public I1(String r32, boolean r42, List r52, Q5.c r6, Context r7, SharedPreferences r8, List r9, S.X r10, S.X r11, C0966h r12, C0966h r13, C0966h r14, C0461b0 r15, S.X r16, S.X r17, S.X r18, S.X r19) {
        this.f7799a = r32;
        this.f7800b = r42;
        this.f7801c = r52;
        this.f7802d = r6;
        this.f7803e = r7;
        this.f7804f = r8;
        this.f7805l = r9;
        this.f7806m = r10;
        this.f7807n = r11;
        this.f7808o = r12;
        this.f7809p = r13;
        this.f7810q = r14;
        this.f7811r = r15;
        this.f7812s = r16;
        this.f7813t = r17;
        this.f7814u = r18;
        this.f7815v = r19;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v37 ??, still in use, count: 1, list:
          (r2v37 ?? I:java.lang.Object) from 0x012d: INVOKE (r15v1 ?? I:S.p), (r2v37 ?? I:java.lang.Object) VIRTUAL call: S.p.c0(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:302)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    @Override // B5.f
    public final java.lang.Object invoke(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v37 ??, still in use, count: 1, list:
          (r2v37 ?? I:java.lang.Object) from 0x012d: INVOKE (r15v1 ?? I:S.p), (r2v37 ?? I:java.lang.Object) VIRTUAL call: S.p.c0(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:302)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:73)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r33v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:405)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */
}
