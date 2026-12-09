package defpackage;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.Closeable;

/* JADX INFO: loaded from: classes2.dex */
public final class ex1 {
    public final hna a;

    public /* synthetic */ ex1(hna hnaVar) {
        this.a = hnaVar;
    }

    public static final /* synthetic */ ex1 a(hna hnaVar) {
        return new ex1(hnaVar);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [ut5] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [ut5] */
    public static Object c(hna hnaVar, daa daaVar, ut5 ut5Var, ja3 ja3Var) {
        dx1 dx1Var;
        ?? r10;
        ?? r8;
        Closeable closeable;
        Throwable th;
        Closeable closeable2;
        if (ja3Var instanceof dx1) {
            dx1Var = (dx1) ja3Var;
            int i = dx1Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                dx1Var.y = i - Integer.MIN_VALUE;
            } else {
                dx1Var = new dx1(ja3Var);
            }
        } else {
            dx1Var = new dx1(ja3Var);
        }
        Object objZ = dx1Var.x;
        int i2 = dx1Var.y;
        byte b = 2;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objZ);
            dx1Var.v = (ojg) ut5Var;
            dx1Var.w = hnaVar;
            dx1Var.y = 1;
            objZ = hoe.Z(daaVar, dx1Var);
            r10 = ut5Var;
            if (objZ != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                closeable2 = (Closeable) dx1Var.w;
                try {
                    d26.N(objZ);
                    nal.g(closeable2, null);
                    return objZ;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        nal.g(closeable2, th);
                        throw th3;
                    }
                }
            }
            ut5 ut5Var2 = (ut5) dx1Var.v;
            d26.N(objZ);
            r8 = ut5Var2;
            closeable = (Closeable) objZ;
            try {
                maa maaVarY = hoe.Y((obd) closeable);
                dx1Var.v = null;
                dx1Var.w = closeable;
                dx1Var.y = 3;
                objZ = r8.p(maaVarY, dx1Var);
                if (objZ != jc3Var) {
                    closeable2 = closeable;
                    nal.g(closeable2, null);
                    return objZ;
                }
                return jc3Var;
            } catch (Throwable th4) {
                th = th4;
                closeable2 = closeable;
                throw th;
            }
        }
        hnaVar = (hna) dx1Var.w;
        ut5 ut5Var3 = (ut5) dx1Var.v;
        d26.N(objZ);
        r10 = ut5Var3;
        bad badVar = (bad) objZ;
        hnaVar.getClass();
        badVar.getClass();
        uyc uycVar = new uyc(hnaVar, badVar, false);
        dx1Var.v = (ojg) r10;
        dx1Var.w = null;
        dx1Var.y = 2;
        fy1 fy1Var = new fy1(1, ayc.J(dx1Var));
        fy1Var.w();
        fy1Var.y(new uw(uycVar, b));
        FirebasePerfOkHttpClient.enqueue(uycVar, new ztk((Object) fy1Var, (byte) 11));
        objZ = fy1Var.t();
        if (objZ != jc3Var) {
            r8 = r10;
            closeable = (Closeable) objZ;
            maa maaVarY2 = hoe.Y((obd) closeable);
            dx1Var.v = null;
            dx1Var.w = closeable;
            dx1Var.y = 3;
            objZ = r8.p(maaVarY2, dx1Var);
            if (objZ != jc3Var) {
                closeable2 = closeable;
                nal.g(closeable2, null);
                return objZ;
            }
        }
        return jc3Var;
    }

    public final Object b(daa daaVar, ut5 ut5Var, ja3 ja3Var) {
        return c(this.a, daaVar, ut5Var, ja3Var);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ex1) {
            return this.a == ((ex1) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CallFactoryNetworkClient(callFactory=" + this.a + ")";
    }
}
