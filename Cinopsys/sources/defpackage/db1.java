package defpackage;

import android.net.ConnectivityManager;
import android.view.accessibility.AccessibilityManager;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class db1 implements jd4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ db1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.jd4
    public final void a() throws Exception {
        t95 t95Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                nb1 nb1Var = (nb1) obj2;
                if (nb1Var.k == ((kb9) obj)) {
                    nb1Var.k = null;
                }
                break;
            case 1:
                em1 em1Var = (em1) obj2;
                if (em1Var != null) {
                    em1Var.b.remove((nf2) obj);
                }
                break;
            case 2:
                ahk ahkVar = (ahk) obj2;
                ahkVar.getClass();
                ahkVar.q.remove((y17) obj);
                break;
            case 3:
                ahk ahkVar2 = (ahk) obj;
                ((ns7) obj2).h().f(ahkVar2);
                jq7 jq7Var = ahkVar2.t;
                w1 w1Var = jq7Var.t;
                caa caaVar = (caa) w1Var.v;
                if (caaVar != null) {
                    ((ConnectivityManager) w1Var.u).unregisterNetworkCallback(caaVar);
                }
                w1Var.v = null;
                ((ArrayList) w1Var.t).clear();
                f9j f9jVar = jq7Var.q;
                jq7Var.removeView(f9jVar);
                f9jVar.removeAllViews();
                f9jVar.destroy();
                break;
            case 4:
                AccessibilityManager accessibilityManager = (AccessibilityManager) obj2;
                if (accessibilityManager != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener((oi9) obj);
                }
                break;
            case 5:
                ((ns7) obj2).h().f((h5) obj);
                break;
            case 6:
                ((xu0) obj2).b((k03) obj);
                break;
            case 7:
                ((ns7) obj2).h().f((h5) obj);
                break;
            case 8:
                qnc qncVar = (qnc) obj2;
                snc sncVar = (snc) ((e4a) obj).getValue();
                qncVar.getClass();
                sncVar.getClass();
                String str = sncVar.a;
                if (qncVar.y.remove(sncVar.l() + "_" + sncVar.c())) {
                    rnc rncVar = (rnc) qncVar.v.q.getValue();
                    if (((jsh) (sncVar.F() ? rncVar.d : rncVar.e).get(str)) == jsh.t) {
                        nj3 nj3VarT = (!vbb.U0(qncVar, sncVar) || (sncVar.F() ? rncVar.w : rncVar.x).contains(str)) ? null : fcb.T(sncVar);
                        m7j m7jVar = qncVar.u;
                        k7j k7jVar = new k7j(sncVar.c, nj3VarT);
                        n5g n5gVar = m7jVar.a;
                        n5gVar.getClass();
                        n5gVar.n(null, k7jVar);
                    }
                }
                break;
            case 9:
                ((ns7) obj2).h().f((h5) obj);
                break;
            case 10:
                ((ut5) obj2).p((j56) obj, Boolean.FALSE);
                break;
            case 11:
                ((ns7) obj2).h().f((h5) obj);
                break;
            case 12:
                if (((ph1) ((e4a) obj).getValue()) instanceof nh1) {
                    hdd hddVar = ((ohg) obj2).b;
                    hddVar.g.n(null, ((add) hddVar.i.getValue()).f ? hddVar.d() : mh1.a);
                }
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                e4a e4aVar = (e4a) obj2;
                oqb oqbVar = (oqb) e4aVar.getValue();
                if (oqbVar != null) {
                    nqb nqbVar = new nqb(oqbVar);
                    c3a c3aVar = (c3a) obj;
                    if (c3aVar != null) {
                        c3aVar.c(nqbVar);
                    }
                    e4aVar.setValue(null);
                }
                break;
            case 14:
                ((z4h) obj2).c.remove((gt5) obj);
                break;
            case 15:
                qgi qgiVar = (qgi) obj2;
                qgiVar.getClass();
                igi igiVarD = ((jgi) obj).d();
                if (igiVarD != null) {
                    qgiVar.i.remove(igiVarD.q);
                }
                break;
            default:
                if (!((boolean[]) obj2)[0] && (t95Var = (t95) obj) != null) {
                    t95Var.d++;
                    break;
                }
                break;
        }
    }
}
