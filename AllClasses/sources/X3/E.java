package x3;

import C.C0102d;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    public final Object f16866a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f16867b;

    public E(C0102d r12, C.r r22, C.H r32) {
        this.f16866a = r12;
        this.f16867b = r22;
    }

    public void a() {
        C1939D r02 = new C1939D(this, 0);
        Cursor r12 = ((SQLiteDatabase) this.f16866a).rawQuery("SELECT target_id, target_proto FROM targets", null);
    L19:
        if (r12.moveToNext() == false) goto L9;
        r02.accept(r12);     // Catch: Throwable -> L7
        goto L19
    L9:
        r12.close();
        return;
    L7:
        th = move-exception;
        if (r12 != null) goto L17;
    L16:
        throw th;
    L17:
        r12.close();     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        th.addSuppressed(th);
        goto L16
    }

    public void b(String[] r7, Runnable r8) {
        String r02 = S0.r.u(new StringBuilder("["), TextUtils.join(", ", r7), "]");
        int r22 = 0;
        boolean r32 = false;
    L4:
        if (r22 >= r7.length) goto L16;
        String r42 = r7[r22];
        boolean r52 = e(r42);
        if (r22 != 0) goto L8;
        r32 = r52;
    L15:
        r22 = r22 + 1;
        goto L4
    L8:
        if (r52 == r32) goto L15;
        String r82 = f5.f.s("Expected all of ", r02, " to either exist or not, but ");
        if (r32 == false) goto L12;
        String r72 = r82 + r7[0] + " exists and " + r42 + " does not";
    L14:
        throw new IllegalStateException(r72);
    L12:
        r72 = r82 + r7[0] + " does not exist and " + r42 + " does";
        goto L14
    L16:
        if (r32 == true) goto L18;
        r8.run();
        return;
    L18:
        I2.b.z(1, "SQLiteSchema", f5.f.s("Skipping migration because all of ", r02, " already exist"), new Object[0]);
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, boolean], vars: [r10v0 ??, r10v3 ??, r10v5 ??, r10v4 ??, r10v7 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.rerun(InitCodeVariables.java:36)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.trySplitConstInsns(FixTypesVisitor.java:457)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
        */
    public void c(int r26) {
        /*  JADX ERROR: Simple mode code generation failed
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0006: CONST (r6v0 ?? I:??[int, float, short, byte, char]) = (6 int) A[DECLARE_VAR] (LINE:7) in method: x3.E.c(int):void, file: classes.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:355)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:323)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:286)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.ArgType.getPrimitiveType()" because "type" is null
            	at jadx.core.codegen.ClassGen.useType(ClassGen.java:554)
            	at jadx.core.codegen.InsnGen.useType(InsnGen.java:269)
            	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:166)
            	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:159)
            	at jadx.core.codegen.InsnGen.assignVar(InsnGen.java:152)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:299)
            	... 11 more
            */
        /*
            Method dump skipped, instructions count: 954
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.E.c(int):void");
    }

    public boolean d(String r6, String r7) {
        ArrayList r12 = new ArrayList();
        Cursor r22 = null;
        r22 = ((SQLiteDatabase) this.f16866a).rawQuery("PRAGMA table_info(" + r6 + ")", null);     // Catch: Throwable -> L8
        int r62 = r22.getColumnIndex("name");     // Catch: Throwable -> L8
    L4:
        if (r22.moveToNext() == false) goto L10;
        r12.add(r22.getString(r62));     // Catch: Throwable -> L8
        goto L4
    L10:
        r22.close();
        if (r12.indexOf(r7) == (-1)) goto L13;
        return true;
    L13:
        return false;
    L8:
        th = move-exception;
        if (r22 == null) goto L17;
        r22.close();
    L17:
        throw th;
    }

    public boolean e(String r52) {
        Cursor r53 = ((SQLiteDatabase) this.f16866a).rawQueryWithFactory(new x(new Object[]{r52}), "SELECT 1=1 FROM sqlite_master WHERE tbl_name = ?", null, null);
        boolean r12 = !r53.moveToFirst();
        r53.close();
        return !r12;
    L6:
        th = move-exception;
        if (r53 != null) goto L15;
    L12:
        throw th;
    L15:
        r53.close();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        th.addSuppressed(th);
        goto L12
    }

    public E(SQLiteDatabase r12, C2.f r22) {
        this.f16866a = r12;
        this.f16867b = r22;
    }
}
