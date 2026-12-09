package defpackage;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class or9 extends FutureTask {
    public final /* synthetic */ oj0 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public or9(oj0 oj0Var, nr9 nr9Var) {
        super(nr9Var);
        this.q = oj0Var;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        oj0 oj0Var = this.q;
        AtomicBoolean atomicBoolean = oj0Var.v;
        try {
            Object obj = get();
            if (atomicBoolean.get()) {
                return;
            }
            oj0Var.a(obj);
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (atomicBoolean.get()) {
                return;
            }
            oj0Var.a(null);
        } catch (ExecutionException e2) {
            fn2.h("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            fn2.h("An error occurred while executing doInBackground()", th);
        }
    }
}
