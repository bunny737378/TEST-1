package defpackage;

import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public final class x7 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public x7(uwk uwkVar, int i, r63 r63Var, Runnable runnable) {
        this.a = i;
        this.b = r63Var;
        this.c = runnable;
        this.d = uwkVar;
    }

    public final void a(Throwable th) {
        boolean z = th instanceof TimeoutException;
        uwk uwkVar = (uwk) this.d;
        if (z) {
            uwkVar.R(102, 28, dxk.u);
            nuk.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            uwkVar.R(95, 28, dxk.u);
            nuk.i("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.c).run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public x7(int i, Integer num, String str, String str2) {
        this.b = str;
        this.c = str2;
        this.d = num;
        this.a = i;
    }
}
