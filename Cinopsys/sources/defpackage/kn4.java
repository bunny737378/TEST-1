package defpackage;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class kn4 implements ix1 {
    public static final long[] w = new long[0];
    public long q;
    public final Object t;
    public final Object u;
    public final Object v;

    public kn4(i9e i9eVar, hi1 hi1Var) {
        i9eVar.getClass();
        this.t = i9eVar;
        this.u = hi1Var;
        int iF = i9eVar.f();
        if (iF <= 64) {
            this.q = iF != 64 ? (-1) << iF : 0L;
            this.v = w;
            return;
        }
        this.q = 0L;
        int i = (iF - 1) >>> 6;
        long[] jArr = new long[i];
        if ((iF & 63) != 0) {
            jArr[i - 1] = (-1) << iF;
        }
        this.v = jArr;
    }

    public final int a(vyc vycVar, long j) {
        TimeZone timeZone = ohk.a;
        ArrayList arrayList = vycVar.p;
        int i = 0;
        while (i < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                String str = "A connection to " + vycVar.c.a.h + " was leaked. Did you forget to close a response body?";
                yib yibVar = yib.a;
                yib.a.k(str, ((syc) reference).a);
                arrayList.remove(i);
                if (arrayList.isEmpty()) {
                    vycVar.q = j - this.q;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }

    @Override // defpackage.ix1
    public final void f(cx1 cx1Var, obd obdVar) {
        FirebasePerfOkHttpClient.a(obdVar, (kaa) this.u, this.q, ((qbh) this.v).b());
        ((ix1) this.t).f(cx1Var, obdVar);
    }

    @Override // defpackage.ix1
    public final void h(cx1 cx1Var, IOException iOException) {
        kaa kaaVar = (kaa) this.u;
        bad badVar = ((uyc) cx1Var).t;
        if (badVar != null) {
            br6 br6Var = badVar.a;
            if (br6Var != null) {
                kaaVar.j(br6Var.j().toString());
            }
            String str = badVar.b;
            if (str != null) {
                kaaVar.c(str);
            }
        }
        kaaVar.f(this.q);
        cg5.y((qbh) this.v, kaaVar, kaaVar);
        ((ix1) this.t).h(cx1Var, iOException);
    }

    public kn4(oyg oygVar) {
        TimeUnit.MINUTES.getClass();
        this.q = 300000000000L;
        this.t = oygVar.d();
        this.u = new hc4((Object) this, tb2.q(new StringBuilder(), ohk.b, " ConnectionPool connection closer"), (byte) 1);
        this.v = new ConcurrentLinkedQueue();
    }

    public kn4(ix1 ix1Var, qhi qhiVar, qbh qbhVar, long j) {
        this.t = ix1Var;
        this.u = new kaa(qhiVar);
        this.q = j;
        this.v = qbhVar;
    }
}
