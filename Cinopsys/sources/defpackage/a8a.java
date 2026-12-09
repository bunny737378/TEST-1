package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class a8a implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ a8a(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        et5 et5Var;
        byte b = this.q;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        Object obj3 = this.w;
        Object obj4 = this.v;
        Object obj5 = this.u;
        boolean z = false;
        Object obj6 = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Number) obj2).intValue();
                e4a e4aVar = (e4a) obj4;
                l8a l8aVar = (l8a) obj5;
                yk0 yk0Var = (yk0) obj6;
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    yk0 yk0Var2 = (yk0) obj6;
                    qfg qfgVar = (qfg) ((b8a) e4aVar.getValue()).d.get(yk0Var.a);
                    wv0 wv0Var = ((b8a) e4aVar.getValue()).a;
                    long jLongValue = ((Number) ((e4a) obj3).getValue()).longValue();
                    boolean zI = uu5Var.i(yk0Var) | uu5Var.i(l8aVar);
                    Object objT = uu5Var.T();
                    if (zI || objT == jy1Var) {
                        objT = new z7a(yk0Var, l8aVar);
                        uu5Var.t0(objT);
                    }
                    et5 et5Var2 = (et5) objT;
                    boolean zI2 = uu5Var.i(l8aVar) | uu5Var.i(yk0Var);
                    Object objT2 = uu5Var.T();
                    if (zI2 || objT2 == jy1Var) {
                        objT2 = new z7a(l8aVar, yk0Var, (byte) 2);
                        uu5Var.t0(objT2);
                    }
                    et5 et5Var3 = (et5) objT2;
                    boolean zI3 = uu5Var.i(l8aVar) | uu5Var.i(yk0Var);
                    Object objT3 = uu5Var.T();
                    if (zI3 || objT3 == jy1Var) {
                        objT3 = new z7a(l8aVar, yk0Var, (byte) 3);
                        uu5Var.t0(objT3);
                    }
                    et5 et5Var4 = (et5) objT3;
                    boolean zI4 = uu5Var.i(l8aVar) | uu5Var.i(yk0Var);
                    Object objT4 = uu5Var.T();
                    if (zI4 || objT4 == jy1Var) {
                        objT4 = new z7a(l8aVar, yk0Var, (byte) 4);
                        uu5Var.t0(objT4);
                    }
                    et5 et5Var5 = (et5) objT4;
                    boolean zI5 = uu5Var.i(l8aVar) | uu5Var.i(yk0Var);
                    Object objT5 = uu5Var.T();
                    if (zI5 || objT5 == jy1Var) {
                        objT5 = new z7a(l8aVar, yk0Var, (byte) 5);
                        uu5Var.t0(objT5);
                    }
                    et5 et5Var6 = (et5) objT5;
                    boolean zI6 = uu5Var.i(l8aVar) | uu5Var.i(yk0Var);
                    Object objT6 = uu5Var.T();
                    if (zI6 || objT6 == jy1Var) {
                        objT6 = new z7a(l8aVar, yk0Var, (byte) 6);
                        uu5Var.t0(objT6);
                    }
                    xg7.H(yk0Var2, qfgVar, wv0Var, jLongValue, et5Var2, et5Var3, et5Var4, et5Var5, et5Var6, (et5) objT6, null, uu5Var, 0);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    ArrayList arrayList = ((i66) obj6).b;
                    Context context = (Context) obj5;
                    gt5 gt5Var = (gt5) obj4;
                    adh adhVar = (adh) obj3;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj7 = arrayList.get(i);
                        i++;
                        e85 e85Var = (e85) obj7;
                        d85 d85VarI = bs.i(e85Var.a);
                        jw6 jw6Var = (jw6) d85VarI.u;
                        String strD0 = ual.d0(d85VarI.q, uu5Var2);
                        String strD1 = ual.d0(d85VarI.t, uu5Var2);
                        et5 et5VarB = bs.B(e85Var.c, context, gt5Var);
                        if (et5VarB == null) {
                            uu5Var2.i0(-1974714538);
                            uu5Var2.r(z);
                            et5Var = null;
                        } else {
                            uu5Var2.i0(-1974714537);
                            boolean zI7 = uu5Var2.i(adhVar) | uu5Var2.i(e85Var) | uu5Var2.g(et5VarB);
                            Object objT7 = uu5Var2.T();
                            if (zI7 || objT7 == jy1Var) {
                                objT7 = new ah0(adhVar, e85Var, et5VarB, (byte) 26);
                                uu5Var2.t0(objT7);
                            }
                            et5Var = (et5) objT7;
                            z = false;
                            uu5Var2.r(false);
                        }
                        s6e.a(jw6Var, strD0, strD1, et5Var, 0L, false, false, false, uu5Var2, 0, 240);
                    }
                }
                break;
        }
        return woiVar;
    }
}
