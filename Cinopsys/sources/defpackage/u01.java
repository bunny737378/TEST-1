package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.util.Log;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u01 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ u01(xqe xqeVar, id5 id5Var, id5 id5Var2, id5 id5Var3) {
        this.q = (byte) 2;
        this.u = xqeVar;
        this.v = id5Var;
        this.t = id5Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.et5
    public final Object b() {
        g73 g73Var;
        b1d b1dVar;
        boolean zW1;
        Object value;
        byte b = this.q;
        byte b2 = 0;
        String str = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        woi woiVar = woi.a;
        Object obj = this.t;
        Object obj2 = this.v;
        Object obj3 = this.u;
        switch (b) {
            case 0:
                hoe.i((x01) obj2, (e4a) obj, ((hw0) obj3).a);
                return woiVar;
            case 1:
                lqh lqhVar = (lqh) obj3;
                hc3 hc3Var = (hc3) obj2;
                e4a e4aVar = (e4a) obj;
                if (lqhVar.b()) {
                    i53.A(hc3Var, null, null, new tf1(lqhVar, objArr == true ? 1 : 0, b2), 3);
                    e4aVar.setValue(Boolean.FALSE);
                }
                return woiVar;
            case 2:
                xqe xqeVar = (xqe) obj3;
                xqeVar.f = (id5) obj2;
                xqeVar.g = (id5) obj;
                return woiVar;
            case 3:
                hc3 hc3Var2 = (hc3) obj2;
                xqe xqeVar2 = (xqe) obj;
                if (((Boolean) ((xqe) obj3).c.j(yqe.t)).booleanValue()) {
                    i53.A(hc3Var2, null, null, new sa0(xqeVar2, objArr2 == true ? 1 : 0, (byte) 5), 3);
                }
                return Boolean.TRUE;
            case 4:
                mo1 mo1Var = (mo1) obj3;
                b1d b1dVarT1 = mo1.t1(mo1Var, (gca) obj2, (e5) obj);
                if (b1dVarT1 == null) {
                    return null;
                }
                g73 g73Var2 = mo1Var.G;
                if (a57.b(g73Var2.N, -1L)) {
                    m17.c("Expected BringIntoViewRequester to not be used before parents are placed.");
                }
                return b1dVarT1.m(g73Var2.y1(b1dVarT1, g73Var2.v1(), 0L) ^ (-9223372034707292160L));
            case 5:
                ((e4a) obj).setValue(Boolean.TRUE);
                i53.A((hc3) obj3, null, null, new sa0((xqe) obj2, objArr3 == true ? 1 : 0, (byte) 8), 3);
                return woiVar;
            case 6:
                l76 l76Var = (l76) obj3;
                et5 et5Var = (et5) obj2;
                e4a e4aVar2 = (e4a) obj;
                if (((Boolean) e4aVar2.getValue()).booleanValue()) {
                    e4aVar2.setValue(Boolean.FALSE);
                } else {
                    l76Var.a(0);
                    et5Var.b();
                }
                return woiVar;
            case 7:
                g73 g73Var3 = (g73) obj3;
                fri friVar = (fri) obj2;
                po1 po1Var = (po1) obj;
                vgl vglVar = g73Var3.L;
                while (true) {
                    h4a h4aVar = (h4a) vglVar.t;
                    int i = h4aVar.u;
                    if (i == 0) {
                        g73Var = g73Var3;
                    } else {
                        if (i == 0) {
                            vbd.m("MutableVector is empty.");
                            return null;
                        }
                        b1d b1dVar2 = (b1d) ((c73) h4aVar.q[i - 1]).a.b();
                        if (b1dVar2 == null) {
                            g73Var = g73Var3;
                            zW1 = true;
                        } else {
                            g73Var = g73Var3;
                            zW1 = g73.w1(g73Var, b1dVar2, 0L, 0L, 3);
                        }
                        if (zW1) {
                            h4a h4aVar2 = (h4a) vglVar.t;
                            ((c73) h4aVar2.m(h4aVar2.u - 1)).b.f(woiVar);
                            g73Var3 = g73Var;
                        }
                    }
                }
                if (g73Var.M && (b1dVar = (b1d) g73Var.K.b()) != null && g73.w1(g73Var, b1dVar, 0L, 0L, 3)) {
                    g73Var.M = false;
                }
                friVar.e = g73Var.u1(po1Var, 0L);
                return woiVar;
            case 8:
                String str2 = (String) obj;
                ((l76) obj3).a(0);
                ClipboardManager clipboardManager = (ClipboardManager) ((Context) obj2).getSystemService(ClipboardManager.class);
                if (clipboardManager != null) {
                    clipboardManager.setPrimaryClip(ClipData.newPlainText(str2, str2));
                }
                return woiVar;
            case 9:
                d4b d4bVar = (d4b) obj2;
                return Long.valueOf(ul8.S((((d4b) obj).h() - d4bVar.h()) * ((double) ((Number) ((yz) obj3).d()).floatValue())) + d4bVar.h());
            case 10:
                ((gt5) obj3).j((r58) obj2);
                ((e4a) obj).setValue(Boolean.FALSE);
                return woiVar;
            case 11:
                ((gt5) obj3).j((t48) obj2);
                ((e4a) obj).setValue(Boolean.FALSE);
                return woiVar;
            case 12:
                z9h z9hVar = (z9h) obj3;
                e4a e4aVar3 = (e4a) obj;
                e4a e4aVar4 = (e4a) obj2;
                Boolean bool = Boolean.TRUE;
                if (z9hVar == z9h.t) {
                    e4aVar3.setValue(bool);
                } else {
                    e4aVar4.setValue(bool);
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                b41 b41Var = (b41) obj3;
                ni4 ni4Var = (ni4) obj2;
                if (!((uj4) ((e4a) obj).getValue()).f) {
                    String str3 = ni4Var.a;
                    b41Var.getClass();
                    n5g n5gVar = b41Var.c;
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, uj4.a((uj4) value, null, null, str3, false, null, false, false, null, 243)));
                }
                return woiVar;
            case 14:
                et5 et5Var2 = (et5) obj3;
                e4a e4aVar5 = (e4a) obj;
                e4a e4aVar6 = (e4a) obj2;
                if (((Boolean) e4aVar5.getValue()).booleanValue()) {
                    et5Var2.b();
                }
                e4aVar5.setValue(Boolean.FALSE);
                e4aVar6.setValue(null);
                return woiVar;
            case 15:
                ((gt5) obj3).j(obj2);
                ((et5) obj).b();
                return woiVar;
            case 16:
                ((gt5) obj3).j((fqc) obj2);
                ((et5) obj).b();
                return woiVar;
            case 17:
                ((gt5) obj3).j(Integer.valueOf(((zwh) obj2).b));
                ((et5) obj).b();
                return woiVar;
            case 18:
                ((e4a) obj).setValue((zwh) obj3);
                ((e4a) obj2).setValue(Boolean.TRUE);
                return woiVar;
            case 19:
                ((ut5) obj3).p((Integer) obj2, (Integer) obj);
                return woiVar;
            case 20:
                vz4 vz4Var = (vz4) obj3;
                gy0 gy0Var = (gy0) obj2;
                List list = (List) obj;
                se8 se8Var = se8.VERBOSE;
                if (m23.a.compareTo(se8Var) <= 0) {
                    Log.v("[Purchases] - " + se8Var.name(), "Legacy event flush: success.");
                }
                vz4.a(vz4Var, new m12(gy0Var, list, (byte) 23));
                return woiVar;
            case 21:
                ((vu6) obj2).e(edg.B0((String) ((k3b) ((List) ((e4a) obj).getValue()).get(((c4b) ((qx3) obj3).e.u).h())).q, "/w780/", "/original/", false));
                return woiVar;
            case 22:
                ConnectivityManager connectivityManager = (ConnectivityManager) obj2;
                j07 j07Var = (j07) obj;
                if (((j1d) obj3).q) {
                    df8.e().a(tbk.a, "NetworkRequestConstraintController unregister callback");
                    connectivityManager.unregisterNetworkCallback(j07Var);
                }
                return woiVar;
            case 23:
                List list2 = rsh.a;
                ez1.P((Context) obj3, "https://www.youtube.com/watch?v=".concat((String) obj2));
                ((et5) obj).b();
                return woiVar;
            case 24:
                do7 do7Var = (do7) obj2;
                mn7 mn7Var = (mn7) ((m14) obj3).getValue();
                return new nn7(do7Var, mn7Var, (rl7) obj, new px6((u47) ((qm7) do7Var.d.e).getValue(), mn7Var));
            case 25:
                e28 e28Var = (e28) obj3;
                ut5 ut5Var = (ut5) obj;
                String str4 = e28Var.b;
                boolean z = e28Var.j;
                if (((d18) obj2).e()) {
                    str = "me";
                } else if (!z) {
                    str = e28Var.k;
                }
                if (str4 != null && (str != null || z)) {
                    ut5Var.p(str4, str);
                }
                return woiVar;
            case 26:
                ut5 ut5Var2 = (ut5) obj3;
                bl6 bl6Var = (bl6) obj;
                og8 og8Var = (og8) ((o1d) obj2).q;
                y3a y3aVar = og8Var.E;
                if (y3aVar == null) {
                    long[] jArr = cod.a;
                    y3aVar = new y3a();
                    og8Var.E = y3aVar;
                }
                Object objG = y3aVar.g(bl6Var);
                if (objG == null) {
                    objG = new lg8(og8Var, bl6Var);
                    y3aVar.m(bl6Var, objG);
                }
                lg8 lg8Var = (lg8) objG;
                lg8Var.t = false;
                ut5Var2.p(lg8Var, bl6Var);
                return woiVar;
            case 27:
                return Float.valueOf(((c4b) obj3).h() == ((qx3) obj2).p() ? ((Number) ((yz) obj).d()).floatValue() : 0.0f);
            case 28:
                hi9.g((ne6) ql2.K0(((nj9) obj3).a), (a6a) obj2, ((li9) obj).c);
                return woiVar;
            default:
                qj9 qj9Var = (qj9) obj3;
                a6a a6aVar = (a6a) obj2;
                li9 li9Var = (li9) obj;
                qj9Var.getClass();
                boolean z2 = qj9Var.g;
                String str5 = qj9Var.e;
                a6aVar.getClass();
                li9Var.getClass();
                String str6 = qj9Var.e;
                boolean z3 = qj9Var.f;
                rh9.a(a6aVar, str6, z3 ? wh9.t : wh9.u, qj9Var.a, qj9Var.g, null, qj9Var.h, qj9Var.i, null, null, null, null, null, null, null, null, qj9Var.j, null, null, true, 229264);
                if (z3) {
                    li9Var.b.p(str5, Boolean.valueOf(z2));
                } else {
                    li9Var.c.p(str5, Boolean.valueOf(z2));
                }
                return woiVar;
        }
    }

    public /* synthetic */ u01(byte b, e4a e4aVar, Object obj, Object obj2) {
        this.q = b;
        this.u = obj;
        this.t = e4aVar;
        this.v = obj2;
    }

    public /* synthetic */ u01(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = obj3;
    }
}
