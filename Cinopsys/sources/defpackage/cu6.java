package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cu6 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ int u;
    public final /* synthetic */ gt5 v;

    public /* synthetic */ cu6(List list, int i, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = list;
        this.u = i;
        this.v = gt5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        final gt5 gt5Var = this.v;
        final int i = this.u;
        final List list = this.t;
        mn7 mn7Var = (mn7) obj;
        switch (b) {
            case 0:
                mn7Var.getClass();
                mn7.v0(mn7Var, list.size(), null, new cz2(-69382230, true, new wt5() { // from class: eu6
                    @Override // defpackage.wt5
                    public final Object n(Object obj2, Object obj3, Object obj4, Object obj5) {
                        int iIntValue = ((Integer) obj3).intValue();
                        uu5 uu5Var = (uu5) obj4;
                        int iIntValue2 = ((Integer) obj5).intValue();
                        ((rl7) obj2).getClass();
                        if ((iIntValue2 & 48) == 0) {
                            iIntValue2 |= uu5Var.e(iIntValue) ? 32 : 16;
                        }
                        if (uu5Var.Y(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                            String str = (String) ((k3b) list.get(iIntValue)).q;
                            boolean z = iIntValue == i;
                            hv6 hv6Var = new hv6((Context) uu5Var.k(st.b));
                            hv6Var.c = str;
                            kv6 kv6VarA = hv6Var.a();
                            sr9 sr9VarD = pr9.q;
                            sr9 sr9VarG = dtk.g(ttf.p(sr9VarD, 48.0f), khd.b(4.0f));
                            if (z) {
                                sr9VarD = ual.d(sr9VarD, 2.0f, -4294967296L, khd.b(4.0f));
                            }
                            sr9 sr9VarK = h8e.k(sr9VarG.K(sr9VarD), z ? 1.0f : 0.5f);
                            gt5 gt5Var2 = gt5Var;
                            boolean zG = uu5Var.g(gt5Var2) | ((iIntValue2 & 112) == 32);
                            Object objT = uu5Var.T();
                            if (zG || objT == a13.a) {
                                objT = new pf(gt5Var2, iIntValue, (byte) 6);
                                uu5Var.t0(objT);
                            }
                            qgl.a(kv6VarA, null, ayc.q(sr9VarK, false, null, null, (et5) objT, 15), s73.a, uu5Var, 1572912, 1976);
                        } else {
                            uu5Var.b0();
                        }
                        return woi.a;
                    }
                }), 6);
                break;
            default:
                mn7Var.getClass();
                mn7Var.u0(list.size(), new pyd(new pid((byte) 29), list, (byte) 0), new sac(list, (byte) 27), new cz2(802480018, true, new c75(list, i, gt5Var)));
                break;
        }
        return woiVar;
    }
}
