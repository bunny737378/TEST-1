package defpackage;

import android.util.Log;
import java.net.URL;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pi6 implements ut5 {
    public final /* synthetic */ byte q = 2;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ int v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ pi6(n6a n6aVar, boolean z, et5 et5Var, et5 et5Var2, int i) {
        this.w = n6aVar;
        this.t = z;
        this.u = et5Var;
        this.x = et5Var2;
        this.v = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Throwable {
        switch (this.q) {
            case 0:
                ((Integer) obj2).getClass();
                sj6.s((List) this.w, this.v, (gt5) this.x, this.t, (et5) this.u, (uu5) obj, nal.K(1));
                return woi.a;
            case 1:
                n6a n6aVar = (n6a) this.w;
                boolean z = this.t;
                et5 et5Var = (et5) this.u;
                et5 et5Var2 = (et5) this.x;
                int i = this.v;
                ((Integer) obj2).getClass();
                tl8.c(n6aVar, z, et5Var, et5Var2, (uu5) obj, nal.K(i | 1));
                return woi.a;
            default:
                g4d g4dVar = (g4d) this.w;
                int i2 = this.v;
                boolean z2 = this.t;
                String str = (String) this.x;
                qcb qcbVar = (qcb) this.u;
                ujc ujcVar = (ujc) obj;
                ow5 ow5Var = (ow5) obj2;
                ujcVar.getClass();
                ow5Var.getClass();
                boolean z3 = qcbVar != null;
                if (ow5Var != ow5.SHOULD_RETRY || z3) {
                    if (g4dVar.k(i2)) {
                        ayc.w(ujcVar);
                    }
                } else if (g4dVar.n.get() == i2) {
                    se8 se8Var = se8.VERBOSE;
                    if (m23.a.compareTo(se8Var) <= 0) {
                        Log.v("[Purchases] - " + se8Var.name(), "Main remote config request failed with no cached config; trying the fallback endpoint.");
                    }
                    vv0 vv0Var = g4dVar.a;
                    xk xkVar = new xk((Object) g4dVar, i2, (byte) 6);
                    ra raVar = new ra((Object) g4dVar, i2, (byte) 7);
                    str.getClass();
                    URL url = (URL) ql2.M0(vv0Var.a.n);
                    if (url == null) {
                        ujc ujcVar2 = new ujc(wjc.UnknownError, "No fallback base URL configured for remote config.");
                        ayc.w(ujcVar2);
                        raVar.j(ujcVar2);
                    } else {
                        nq4 nq4Var = new nq4(str);
                        v11 v11Var = new v11(bn1.N(nq4Var.f((3 & 1) == 0)), z2);
                        vv0 vv0Var2 = vv0Var;
                        pv0 pv0Var = new pv0(vv0Var2, url, nq4Var, v11Var, (byte) 1);
                        synchronized (vv0Var2) {
                            try {
                                lz3.Companion.getClass();
                                try {
                                    vv0Var2.a(vv0Var2.p, pv0Var, vv0Var2.f, v11Var, new k3b(xkVar, raVar), z2 ? lz3.DEFAULT : lz3.NONE);
                                } catch (Throwable th) {
                                    th = th;
                                    vv0Var2 = vv0Var2;
                                    Throwable th2 = th;
                                    throw th2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                    }
                }
                return woi.a;
        }
    }

    public /* synthetic */ pi6(g4d g4dVar, int i, boolean z, String str, qcb qcbVar) {
        this.w = g4dVar;
        this.v = i;
        this.t = z;
        this.x = str;
        this.u = qcbVar;
    }

    public /* synthetic */ pi6(List list, int i, gt5 gt5Var, boolean z, et5 et5Var, int i2) {
        this.w = list;
        this.v = i;
        this.x = gt5Var;
        this.t = z;
        this.u = et5Var;
    }
}
