package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d11 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ long t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ d11(int i, long j, jw6 jw6Var, String str) {
        this.q = (byte) 2;
        this.u = jw6Var;
        this.t = j;
        this.v = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.v;
        Object obj4 = this.u;
        switch (b) {
            case 0:
                Map map = (Map) obj4;
                wv0 wv0Var = (wv0) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    boolean zI = e77.i(map.get(wv0Var), Boolean.TRUE);
                    long j = this.t;
                    if (!zI) {
                        uu5Var.i0(-798998494);
                        rpe.x(j, uu5Var, 0);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-799120200);
                        rs6.a(ul8.A(), null, ttf.p(pr9.q, 20.0f), j, uu5Var, 432, 0);
                        uu5Var.r(false);
                    }
                }
                break;
            case 1:
                s1b s1bVar = (s1b) obj4;
                vt5 vt5Var = (vt5) obj3;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    fcb.m(this.t, ((pl8) uu5Var2.k(sl8.a)).b.m, ul8.N(417635459, new c6((Object) s1bVar, (Object) vt5Var, (byte) 15), uu5Var2), uu5Var2, 384);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                zr4.f((jw6) obj4, this.t, (String) obj3, (uu5) obj, nal.K(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                ck7.c(this.t, (tm) obj4, (cz2) obj3, (uu5) obj, nal.K(385));
                break;
            default:
                wxf wxfVar = (wxf) obj4;
                String str = (String) obj3;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.b0();
                } else {
                    jq1 jq1VarK = qr1.k(this.t, 0L, uu5Var3, 13);
                    boolean zG = uu5Var3.g(wxfVar);
                    Object objT = uu5Var3.T();
                    if (zG || objT == a13.a) {
                        objT = new yxf(wxfVar, (byte) 1);
                        uu5Var3.t0(objT);
                    }
                    rpe.y((et5) objT, null, false, null, jq1VarK, null, ul8.N(521110564, new df2(str, (byte) 16), uu5Var3), uu5Var3, 805306368, 494);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ d11(long j, tm tmVar, cz2 cz2Var, int i) {
        this.q = (byte) 3;
        this.t = j;
        this.u = tmVar;
        this.v = cz2Var;
    }

    public /* synthetic */ d11(long j, Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = j;
        this.u = obj;
        this.v = obj2;
    }

    public /* synthetic */ d11(Map map, wv0 wv0Var, long j) {
        this.q = (byte) 0;
        this.u = map;
        this.v = wv0Var;
        this.t = j;
    }
}
