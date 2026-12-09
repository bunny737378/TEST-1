package defpackage;

import java.net.URL;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zjc implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ zjc(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        switch (this.q) {
            case 0:
                vv0 vv0Var = (vv0) this.t;
                URL url = (URL) this.u;
                yz4 yz4Var = (yz4) obj;
                lz3 lz3Var = (lz3) obj2;
                et5 et5Var = (et5) obj3;
                ut5 ut5Var = (ut5) obj4;
                yz4Var.getClass();
                lz3Var.getClass();
                et5Var.getClass();
                ut5Var.getClass();
                url.getClass();
                hb7 hb7Var = dc7.a;
                hb7Var.getClass();
                id7 id7VarSerializer = yz4.Companion.serializer();
                id7VarSerializer.getClass();
                LinkedHashMap linkedHashMapS = lt4.s(zsk.c0(hb7Var, yz4Var, id7VarSerializer));
                if (linkedHashMapS == null) {
                    ujc ujcVar = new ujc(wjc.UnknownError, "Error encoding paywall event request");
                    ayc.w(ujcVar);
                    ut5Var.p(ujcVar, Boolean.TRUE);
                } else {
                    pv0 pv0Var = new pv0(vv0Var, url, linkedHashMapS, yz4Var, (byte) 3);
                    synchronized (vv0Var) {
                        vv0Var.b(vv0Var.l, pv0Var, vv0Var.c, yz4Var.a(), new k3b(et5Var, ut5Var), lz3Var);
                    }
                }
                return woi.a;
            default:
                sr9 sr9Var = (sr9) this.t;
                cz2 cz2Var = (cz2) this.u;
                eqe eqeVar = (eqe) obj;
                sr9 sr9Var2 = (sr9) obj2;
                uu5 uu5Var = (uu5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                if ((iIntValue & 6) == 0) {
                    i = (uu5Var.g(eqeVar) ? 4 : 2) | iIntValue;
                } else {
                    i = iIntValue;
                }
                if ((iIntValue & 48) == 0) {
                    i |= uu5Var.g(sr9Var2) ? 32 : 16;
                }
                if (uu5Var.Y(i & 1, (i & 147) != 146)) {
                    sr9 sr9VarK = sr9Var.K(sr9Var2);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarK);
                    u03.d.getClass();
                    za7 za7Var = ci7.l0;
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, wa9VarC);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.t(uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    cz2Var.g(eqeVar, uu5Var, Integer.valueOf(i & 14));
                    uu5Var.r(true);
                } else {
                    uu5Var.b0();
                }
                return woi.a;
        }
    }
}
