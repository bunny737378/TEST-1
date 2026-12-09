package defpackage;

import android.util.Log;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pp5 implements vt5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ pp5(fsc fscVar, String str, Map map, m1d m1dVar, y82 y82Var, int i) {
        this.u = fscVar;
        this.v = str;
        this.w = map;
        this.x = m1dVar;
        this.t = i;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        String strL;
        String str;
        byte b = this.q;
        int i = this.t;
        Object obj4 = this.v;
        woi woiVar = woi.a;
        Object obj5 = this.x;
        Object obj6 = this.w;
        Object obj7 = this.u;
        switch (b) {
            case 0:
                ued uedVar = (ued) obj7;
                u58 u58Var = (u58) obj4;
                cz2 cz2Var = (cz2) obj6;
                List list = (List) obj5;
                int iIntValue = ((Integer) obj).intValue();
                uu5 uu5Var = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= uu5Var.e(iIntValue) ? 4 : 2;
                }
                if (uu5Var.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    gfd gfdVarB = hfd.b(uedVar, uu5Var);
                    k2g.i(null, new gfd(u58Var.c, gfdVarB.b, gfdVarB.c, gfdVarB.d, gfdVarB.e, gfdVarB.f, gfdVarB.g, gfdVarB.h), ul8.N(1766993238, new qp5(i, cz2Var, list, iIntValue), uu5Var), uu5Var, 384, 1);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                fce fceVar = (fce) obj7;
                qfe qfeVar = (qfe) obj6;
                e4a e4aVar = (e4a) obj5;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var2.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    h7e.o(fceVar, this.v, (gce) e4aVar.getValue(), qfeVar, uu5Var2, 8 | (((i >> 3) & 8) << 3));
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            default:
                fsc fscVar = (fsc) obj7;
                String str2 = (String) obj4;
                Map map = (Map) obj6;
                m1d m1dVar = (m1d) obj5;
                ujc ujcVar = (ujc) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                List list2 = (List) obj3;
                ujcVar.getClass();
                list2.getClass();
                if (zBooleanValue) {
                    fscVar.k(str2, map, list2);
                }
                qe8 qe8Var = qe8.RC_ERROR;
                ah0 ah0Var = new ah0(qe8Var, str2, ujcVar, (byte) 25);
                switch (ye8.a[qe8Var.ordinal()]) {
                    case 1:
                        se8 se8Var = se8.DEBUG;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            strL = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                            str = (String) ah0Var.b();
                            break;
                        }
                        m1dVar.q++;
                        return woiVar;
                    case 2:
                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                        m1dVar.q++;
                        return woiVar;
                    case 3:
                        se8 se8Var2 = se8.WARN;
                        if (m23.a.compareTo(se8Var2) <= 0) {
                            Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                        }
                        m1dVar.q++;
                        return woiVar;
                    case 4:
                        se8 se8Var3 = se8.INFO;
                        if (m23.a.compareTo(se8Var3) <= 0) {
                            Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                        }
                        m1dVar.q++;
                        return woiVar;
                    case 5:
                        se8 se8Var4 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var4) <= 0) {
                            strL = bjb.l(se8Var4, new StringBuilder("[Purchases] - "));
                            str = (String) ah0Var.b();
                            break;
                        }
                        m1dVar.q++;
                        return woiVar;
                    case 6:
                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                        m1dVar.q++;
                        return woiVar;
                    case 7:
                        se8 se8Var5 = se8.INFO;
                        if (m23.a.compareTo(se8Var5) <= 0) {
                            Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                        }
                        m1dVar.q++;
                        return woiVar;
                    case 8:
                        se8 se8Var6 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var6) <= 0) {
                            strL = bjb.l(se8Var6, new StringBuilder("[Purchases] - "));
                            str = (String) ah0Var.b();
                            break;
                        }
                        m1dVar.q++;
                        return woiVar;
                    case 9:
                        se8 se8Var7 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var7) <= 0) {
                            strL = bjb.l(se8Var7, new StringBuilder("[Purchases] - "));
                            str = (String) ah0Var.b();
                            break;
                        }
                        m1dVar.q++;
                        return woiVar;
                    case 10:
                        se8 se8Var8 = se8.WARN;
                        if (m23.a.compareTo(se8Var8) <= 0) {
                            Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                        }
                        m1dVar.q++;
                        return woiVar;
                    case 11:
                        se8 se8Var9 = se8.WARN;
                        if (m23.a.compareTo(se8Var9) <= 0) {
                            Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                        }
                        m1dVar.q++;
                        return woiVar;
                    case 12:
                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                        m1dVar.q++;
                        return woiVar;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        se8 se8Var10 = se8.WARN;
                        if (m23.a.compareTo(se8Var10) <= 0) {
                            Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                        }
                        m1dVar.q++;
                        return woiVar;
                    case 14:
                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                        m1dVar.q++;
                        return woiVar;
                    default:
                        qp3.c();
                        return null;
                }
                Log.d(strL, str);
                m1dVar.q++;
                return woiVar;
        }
    }

    public /* synthetic */ pp5(ued uedVar, u58 u58Var, int i, cz2 cz2Var, List list) {
        this.u = uedVar;
        this.v = u58Var;
        this.t = i;
        this.w = cz2Var;
        this.x = list;
    }

    public /* synthetic */ pp5(fce fceVar, Object obj, qfe qfeVar, int i, e4a e4aVar) {
        this.u = fceVar;
        this.v = obj;
        this.w = qfeVar;
        this.t = i;
        this.x = e4aVar;
    }
}
