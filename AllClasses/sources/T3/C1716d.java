package t3;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ExecutionException;
import y3.C1972k;

/* renamed from: t3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1716d implements InterfaceC1720h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15540a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f15541b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f15542c;

    public /* synthetic */ C1716d(TaskCompletionSource r12, TaskCompletionSource r22, int r32) {
        this.f15540a = r32;
        this.f15541b = r12;
        this.f15542c = r22;
    }

    @Override // t3.InterfaceC1720h
    public final void a(Object r8, C1727o r9) {
        switch(this.f15540a) {
            case 0: goto L20;
            default: goto L4;
        };
    L4:
        TaskCompletionSource r22 = this.f15542c;
        C1734v r82 = (C1734v) r8;
        TaskCompletionSource r32 = this.f15541b;
        if (r9 == null) goto L48;
        r32.setException(r9);
        return;
    L48:
        ((C1717e) Tasks.await(r22.getTask())).a();     // Catch: InterruptedException -> L10 ExecutionException -> L12
        if (r82.f15582d.f15586b == false) goto L14;
        r32.setException(new C1727o("Failed to get documents from server. (However, these documents may exist in the local cache. Run again without setting source to SERVER to retrieve the cached documents.)", EnumC1726n.f15565p));     // Catch: InterruptedException -> L10 ExecutionException -> L12
    L47:
        return;
    L14:
        r32.setResult(r82);     // Catch: InterruptedException -> L10 ExecutionException -> L12
    L10:
        e = move-exception;
        Thread.currentThread().interrupt();
        AssertionError r02 = new AssertionError("INTERNAL ASSERTION FAILED: ".concat("Failed to register a listener for a query result"));
        r02.initCause(e);
        throw r02;
    L12:
        e = move-exception;
        AssertionError r03 = new AssertionError("INTERNAL ASSERTION FAILED: ".concat("Failed to register a listener for a query result"));
        r03.initCause(e);
        throw r03;
    L20:
        TaskCompletionSource r23 = this.f15542c;
        C1719g r83 = (C1719g) r8;
        TaskCompletionSource r33 = this.f15541b;
        if (r9 == null) goto L51;
        r33.setException(r9);
        return;
    L51:
        ((C1717e) Tasks.await(r23.getTask())).a();     // Catch: InterruptedException -> L32 ExecutionException -> L34
        C1972k r92 = r83.f15551c;     // Catch: InterruptedException -> L32 ExecutionException -> L34
        boolean r24 = false;
        if (r92 == null) goto L27;
        boolean r52 = true;
    L28:
        boolean r6 = r83.f15552d.f15586b;
        if (r52 == true) goto L36;
        if (r6 == false) goto L36;
        r33.setException(new C1727o("Failed to get document because the client is offline.", EnumC1726n.f15565p));     // Catch: InterruptedException -> L32 ExecutionException -> L34
    L50:
        return;
    L36:
        if (r92 == null) goto L38;
        r24 = true;
    L38:
        if (r24 == false) goto L41;
        if (r6 == false) goto L41;
        r33.setException(new C1727o("Failed to get document from server. (However, this document does exist in the local cache. Run again without setting source to SERVER to retrieve the cached document.)", EnumC1726n.f15565p));     // Catch: InterruptedException -> L32 ExecutionException -> L34
    L41:
        r33.setResult(r83);     // Catch: InterruptedException -> L32 ExecutionException -> L34
        goto L50
    L27:
        r52 = false;
    L32:
        e = move-exception;
        Thread.currentThread().interrupt();
        AssertionError r04 = new AssertionError("INTERNAL ASSERTION FAILED: ".concat("Failed to register a listener for a single document"));
        r04.initCause(e);
        throw r04;
    L34:
        e = move-exception;
        AssertionError r05 = new AssertionError("INTERNAL ASSERTION FAILED: ".concat("Failed to register a listener for a single document"));
        r05.initCause(e);
        throw r05;
    }
}
