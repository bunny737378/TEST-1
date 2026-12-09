package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bh2 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ int u;
    public final /* synthetic */ byte v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bh2(cy4 cy4Var, et5 et5Var, et5 et5Var2, boolean z, sr9 sr9Var, jw6 jw6Var, int i, int i2) {
        this.q = (byte) 1;
        this.w = cy4Var;
        this.x = et5Var;
        this.y = et5Var2;
        this.t = z;
        this.z = sr9Var;
        this.A = jw6Var;
        this.u = i;
        this.v = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        Object obj3 = this.x;
        woi woiVar = woi.a;
        int i = this.u;
        Object obj4 = this.A;
        Object obj5 = this.z;
        Object obj6 = this.y;
        Object obj7 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                ch2.i((rke) obj7, (d17) obj3, (lie) obj6, (hf5) obj5, (ded) obj4, this.t, (uu5) obj, iK, this.v);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                dr4.d((cy4) obj7, (et5) obj3, (et5) obj6, this.t, (sr9) obj5, (jw6) obj4, (uu5) obj, iK2, this.v);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(i | 1);
                ick.e((et5) obj7, (sr9) obj3, this.t, (fje) obj6, (yr6) obj5, (cz2) obj4, (uu5) obj, iK3, this.v);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iK4 = nal.K(i | 1);
                a7e.S((List) obj7, this.x, (vt5) obj6, (gt5) obj5, (gt5) obj4, this.t, (uu5) obj, iK4, this.v);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK5 = nal.K(i | 1);
                g9h.k((lke) obj7, (fz1) obj6, (d17) obj3, (String) obj5, this.t, (cz2) obj4, (uu5) obj, iK5, this.v);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bh2(et5 et5Var, sr9 sr9Var, boolean z, fje fjeVar, yr6 yr6Var, cz2 cz2Var, int i, int i2) {
        this.q = (byte) 2;
        this.w = et5Var;
        this.x = sr9Var;
        this.t = z;
        this.y = fjeVar;
        this.z = yr6Var;
        this.A = cz2Var;
        this.u = i;
        this.v = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bh2(lke lkeVar, fz1 fz1Var, d17 d17Var, String str, boolean z, cz2 cz2Var, int i, int i2) {
        this.q = (byte) 4;
        this.w = lkeVar;
        this.y = fz1Var;
        this.x = d17Var;
        this.z = str;
        this.t = z;
        this.A = cz2Var;
        this.u = i;
        this.v = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ bh2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z, int i, int i2, byte b) {
        this.q = b;
        this.w = obj;
        this.x = obj2;
        this.y = obj3;
        this.z = obj4;
        this.A = obj5;
        this.t = z;
        this.u = i;
        this.v = i2;
    }
}
