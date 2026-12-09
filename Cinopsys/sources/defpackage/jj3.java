package defpackage;

import android.util.Log;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jj3 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;

    public /* synthetic */ jj3(int i, sla slaVar, sla slaVar2, eji ejiVar) {
        this.q = (byte) 4;
        this.u = ejiVar;
        this.t = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        String str;
        JSONObject jSONObject;
        JSONObject jSONObjectQ;
        switch (this.q) {
            case 0:
                fj3 fj3Var = (fj3) this.u;
                int i = this.t;
                ((Integer) obj2).intValue();
                tl8.b(fj3Var, (uu5) obj, nal.K(i | 1));
                return woi.a;
            case 1:
                ok7 ok7Var = (ok7) this.u;
                int i2 = this.t;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    t67 t67VarC = ok7Var.b.v.c(i2);
                    ((lk7) t67VarC.c).d.n(qk7.a, Integer.valueOf(i2 - t67VarC.a), uu5Var, 6);
                } else {
                    uu5Var.b0();
                }
                return woi.a;
            case 2:
                String str2 = (String) this.u;
                int i3 = this.t;
                ((Integer) obj2).intValue();
                hd9.e(nal.K(i3 | 1), (uu5) obj, str2);
                return woi.a;
            case 3:
                v5a v5aVar = (v5a) this.u;
                int i4 = this.t;
                ((Integer) obj2).getClass();
                v5aVar.a(nal.K(i4 | 1), (uu5) obj);
                return woi.a;
            case 4:
                eji ejiVar = (eji) this.u;
                int i5 = this.t;
                ujc ujcVar = (ujc) obj;
                nw5 nw5Var = (nw5) obj2;
                ujcVar.getClass();
                nw5Var.getClass();
                int i6 = ula.a[nw5Var.ordinal()];
                JSONObject jSONObjectQ2 = null;
                if (i6 == 1) {
                    pla plaVar = (pla) ejiVar.b;
                    synchronized (plaVar) {
                        str = plaVar.i;
                    }
                    if (str == null || (jSONObjectQ = ck7.q(str)) == null) {
                        Long lO = plaVar.a.o();
                        if (lO != null) {
                            long jLongValue = lO.longValue();
                            String strK = plaVar.b.k(plaVar.b(), jLongValue);
                            jSONObjectQ2 = strK != null ? ck7.q(strK) : null;
                            if (jSONObjectQ2 == null) {
                                synchronized (plaVar) {
                                    Long lO2 = plaVar.a.o();
                                    if (lO2 != null && lO2.longValue() == jLongValue) {
                                        plaVar.a.e();
                                    }
                                }
                            }
                        }
                        jSONObject = jSONObjectQ2;
                    } else {
                        jSONObject = jSONObjectQ;
                    }
                    if (jSONObject == null) {
                        ejiVar.e(ujcVar, null);
                    } else {
                        se8 se8Var = se8.WARN;
                        if (m23.a.compareTo(se8Var) <= 0) {
                            Log.w("[Purchases] - " + se8Var.name(), "Error fetching offerings. Using disk cache.");
                        }
                        ejiVar.b(jSONObject, null, null, i5, null, null);
                    }
                    break;
                } else {
                    if (i6 != 2) {
                        qp3.c();
                        return null;
                    }
                    ejiVar.e(ujcVar, null);
                }
                return woi.a;
            default:
                h2b h2bVar = (h2b) this.u;
                int i7 = this.t;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    t67 t67VarC2 = h2bVar.b.u.c(i7);
                    ((c2b) t67VarC2.c).b.n(l2b.a, Integer.valueOf(i7 - t67VarC2.a), uu5Var2, 0);
                } else {
                    uu5Var2.b0();
                }
                return woi.a;
        }
    }

    public /* synthetic */ jj3(Object obj, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.t = i;
    }
}
