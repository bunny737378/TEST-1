package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kw4 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ byte u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ qt5 y;
    public final /* synthetic */ Object z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kw4(v2 v2Var, tdb tdbVar, boolean z, int i, k3b k3bVar, gt5 gt5Var, d5g d5gVar, sr9 sr9Var, int i2) {
        this.v = v2Var;
        this.w = tdbVar;
        this.t = z;
        this.u = i;
        this.x = k3bVar;
        this.y = gt5Var;
        this.z = d5gVar;
        this.A = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.z;
        qt5 qt5Var = this.y;
        Object obj4 = this.x;
        Object obj5 = this.A;
        Object obj6 = this.w;
        Object obj7 = this.v;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(14155777);
                qw4.l((v2) obj7, (tdb) obj6, this.t, this.u, (k3b) obj4, (gt5) qt5Var, (d5g) obj3, (sr9) obj5, (uu5) obj, iK);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1572865);
                vbb.c((String) obj7, (jw6) obj6, this.t, (et5) obj4, (et5) qt5Var, (String) obj3, (cz2) obj5, (uu5) obj, iK2, this.u);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(1);
                n7b.w((snc) obj7, (qmc) obj6, (sr9) obj5, (List) obj4, (wt5) qt5Var, (wv0) obj3, this.t, (uu5) obj, iK3, this.u);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kw4(snc sncVar, qmc qmcVar, sr9 sr9Var, List list, wt5 wt5Var, wv0 wv0Var, boolean z, int i, int i2) {
        this.v = sncVar;
        this.w = qmcVar;
        this.A = sr9Var;
        this.x = list;
        this.y = wt5Var;
        this.z = wv0Var;
        this.t = z;
        this.u = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kw4(String str, jw6 jw6Var, boolean z, et5 et5Var, et5 et5Var2, String str2, cz2 cz2Var, int i, int i2) {
        this.v = str;
        this.w = jw6Var;
        this.t = z;
        this.x = et5Var;
        this.y = et5Var2;
        this.z = str2;
        this.A = cz2Var;
        this.u = i2;
    }
}
