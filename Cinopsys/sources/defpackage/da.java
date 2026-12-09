package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class da implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ da(float f, vx5 vx5Var, ym2 ym2Var, mf5 mf5Var, int i) {
        this.q = (byte) 3;
        this.t = f;
        this.u = vx5Var;
        this.v = ym2Var;
        this.w = mf5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.w;
        Object obj4 = this.v;
        Object obj5 = this.u;
        switch (b) {
            case 0:
                txi txiVar = (txi) obj4;
                kb9 kb9Var = (kb9) obj3;
                jmb jmbVar = (jmb) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                jmbVar.getClass();
                if (((j1d) obj5).q) {
                    jmbVar.a();
                    xuh.p(txiVar, jmbVar, 0L);
                    kb9Var.a(fFloatValue / this.t);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK = nal.K(1);
                qw4.p((List) obj5, (Map) obj4, this.t, (lqd) obj3, (uu5) obj, iK);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1);
                cs4.j((v2) obj5, (ea6) obj4, this.t, (ut5) obj3, (uu5) obj, iK2);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(1);
                uh7.j(this.t, (vx5) obj5, (ym2) obj4, (mf5) obj3, (uu5) obj, iK3);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK4 = nal.K(49);
                h9c.c((yj2) obj5, (ea6) obj4, this.t, (wl2) obj3, (uu5) obj, iK4);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ da(float f, kb9 kb9Var, j1d j1dVar, txi txiVar) {
        this.q = (byte) 0;
        this.u = j1dVar;
        this.v = txiVar;
        this.w = kb9Var;
        this.t = f;
    }

    public /* synthetic */ da(Object obj, Object obj2, float f, Object obj3, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = f;
        this.w = obj3;
    }
}
