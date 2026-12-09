package defpackage;

import android.util.Log;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x23 implements ka3, nre, mx1 {
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object t;

    public /* synthetic */ x23(Object obj, Object obj2) {
        this.q = obj;
        this.t = obj2;
    }

    @Override // defpackage.nre
    public final boolean a() {
        bqb bqbVar = (bqb) this.q;
        fu0 fu0Var = (fu0) this.t;
        boolean z = bqbVar.q;
        if (z) {
            return z;
        }
        bqbVar.i();
        long jA = fu0.a(bqbVar.o, fu0Var.a);
        fu0Var.a = jA;
        boolean z2 = !bqbVar.h(bqbVar.n, jA + fu0Var.b);
        bqbVar.q = z2;
        return z2;
    }

    @Override // defpackage.mx1
    public final Object b(lx1 lx1Var) {
        Executor executor = (Executor) this.q;
        et5 et5Var = (et5) this.t;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        cf cfVar = new cf(atomicBoolean, (byte) 12);
        qad qadVar = lx1Var.c;
        if (qadVar != null) {
            qadVar.a(cfVar, w74.q);
        }
        executor.execute(new ey(atomicBoolean, lx1Var, et5Var, (byte) 7));
        return woi.a;
    }

    public final d85 c(okb okbVar) {
        z4h z4hVar = (z4h) this.q;
        a40 a40Var = (a40) this.t;
        u4h u4hVar = (u4h) z4hVar.a.getValue();
        if (u4hVar == null) {
            return new d85(0, 0, new neg((byte) 19));
        }
        a40 a40VarC = z4h.c(a40Var, u4hVar);
        if (a40VarC == null) {
            return new d85(0, 0, new neg((byte) 20));
        }
        w47 w47VarB0 = jn4.b0(u4hVar.l(a40VarC.b, a40VarC.c).h());
        return new d85(w47VarB0.e(), w47VarB0.b(), new qie(w47VarB0, (byte) 10));
    }

    public final void d(ih1 ih1Var, bh1 bh1Var) {
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.q;
        gc gcVar = (gc) this.t;
        ih1Var.getClass();
        if (!atomicBoolean.getAndSet(true)) {
            zg1.e(gcVar, ih1Var, bh1Var, null, 12);
            return;
        }
        qe8 qe8Var = qe8.GOOGLE_ERROR;
        ei1 ei1Var = new ei1(qe8Var, ih1Var, (byte) 3);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                }
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) ei1Var.b());
                break;
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                }
                break;
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                }
                break;
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                }
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) ei1Var.b());
                break;
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                }
                break;
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                }
                break;
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                }
                break;
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                }
                break;
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                }
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) ei1Var.b());
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ei1Var.b());
                }
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) ei1Var.b());
                break;
            default:
                qp3.c();
                break;
        }
    }

    @Override // defpackage.ka3
    public final Object h(nfl nflVar) {
        return ((z23) this.q).b(nflVar, 0L, (HashMap) this.t);
    }
}
