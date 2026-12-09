package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hi1 extends fu5 implements ut5 {
    public final /* synthetic */ byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hi1(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.z = b;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        boolean zA;
        byte b = this.z;
        boolean z = false;
        z = false;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        Object obj3 = this.t;
        switch (b) {
            case 0:
                gt5 gt5Var = (gt5) obj2;
                gt5Var.getClass();
                ((ki1) obj3).v((Long) obj, gt5Var);
                return woiVar;
            case 1:
                gt5 gt5Var2 = (gt5) obj2;
                gt5Var2.getClass();
                ((ki1) obj3).v((Long) obj, gt5Var2);
                return woiVar;
            case 2:
                gt5 gt5Var3 = (gt5) obj2;
                gt5Var3.getClass();
                ((ki1) obj3).v((Long) obj, gt5Var3);
                return woiVar;
            case 3:
                gk5 gk5Var = (gk5) obj;
                gk5 gk5Var2 = (gk5) obj2;
                rk5 rk5Var = (rk5) obj3;
                if (rk5Var.F && (zA = gk5Var2.a()) != gk5Var.a()) {
                    gt5 gt5Var4 = rk5Var.J;
                    if (gt5Var4 != null) {
                        gt5Var4.j(Boolean.valueOf(zA));
                    }
                    if (zA) {
                        i53.A(rk5Var.h1(), null, lc3.v, new k6((Object) rk5Var, ja3Var, (byte) 24), 1);
                        o1d o1dVar = new o1d();
                        ual.T(rk5Var, new ik5(o1dVar, rk5Var, (byte) 2));
                        um7 um7Var = (um7) o1dVar.q;
                        if (um7Var != null) {
                            um7Var.a();
                        } else {
                            um7Var = null;
                        }
                        rk5Var.L = um7Var;
                    } else {
                        um7 um7Var2 = rk5Var.L;
                        if (um7Var2 != null) {
                            um7Var2.b();
                        }
                        rk5Var.L = null;
                    }
                    leg.v0(rk5Var);
                    c3a c3aVar = rk5Var.I;
                    if (c3aVar != null) {
                        mj5 mj5Var = rk5Var.K;
                        if (zA) {
                            if (mj5Var != null) {
                                rk5Var.w1(c3aVar, new nj5(mj5Var));
                                rk5Var.K = null;
                            }
                            mj5 mj5Var2 = new mj5();
                            rk5Var.w1(c3aVar, mj5Var2);
                            rk5Var.K = mj5Var2;
                        } else if (mj5Var != null) {
                            rk5Var.w1(c3aVar, new nj5(mj5Var));
                            rk5Var.K = null;
                        }
                    }
                }
                return woiVar;
            case 4:
                i9e i9eVar = (i9e) obj;
                int iIntValue = ((Number) obj2).intValue();
                i9eVar.getClass();
                ya7 ya7Var = (ya7) obj3;
                ya7Var.getClass();
                if (!i9eVar.k(iIntValue) && i9eVar.j(iIntValue).c()) {
                    z = true;
                }
                ya7Var.b = z;
                return Boolean.valueOf(z);
            case 5:
                gt5 gt5Var5 = (gt5) obj;
                ja3 ja3Var2 = (ja3) obj2;
                tgd tgdVar = (tgd) obj3;
                if (ja3Var2.s().R(ky1.u) == null) {
                    return gt5Var5.j(ja3Var2);
                }
                vt vtVar = new vt(gt5Var5, ja3Var, (byte) 23);
                nfi nfiVar = (nfi) ja3Var2.s().R(nfi.t);
                ac3 ac3Var = nfiVar != null ? nfiVar.q : null;
                if (ac3Var != null) {
                    return i53.T(ac3Var, vtVar, ja3Var2);
                }
                fy1 fy1Var = new fy1(1, ayc.J(ja3Var2));
                fy1Var.w();
                try {
                    Executor executor = tgdVar.b;
                    if (executor != null) {
                        executor.execute(new u7h(fy1Var, tgdVar, vtVar, z ? (byte) 1 : (byte) 0));
                        return fy1Var.t();
                    }
                    e77.X("internalTransactionLimitedExecutor");
                    throw null;
                } catch (RejectedExecutionException e) {
                    fy1Var.a(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e));
                }
                break;
            default:
                return ((kph) obj3).a((String) obj, (ja3) obj2);
        }
    }
}
