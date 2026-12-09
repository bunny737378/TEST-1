package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q20 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte q = 3;
    public final /* synthetic */ Object t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ qt5 v;
    public final /* synthetic */ int w;
    public final /* synthetic */ short x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q20(et5 et5Var, et5 et5Var2, wv0 wv0Var, String str, String str2, String str3, boolean z, e5d e5dVar, et5 et5Var3, int i, int i2) {
        this.y = et5Var;
        this.z = et5Var2;
        this.t = wv0Var;
        this.A = str;
        this.B = str2;
        this.C = str3;
        this.u = z;
        this.D = e5dVar;
        this.v = et5Var3;
        this.w = i;
        this.x = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.w;
        qt5 qt5Var = this.v;
        Object obj3 = this.D;
        Object obj4 = this.C;
        Object obj5 = this.B;
        Object obj6 = this.A;
        Object obj7 = this.t;
        Object obj8 = this.z;
        Object obj9 = this.y;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                ul8.a((qgi) obj9, (gt5) obj8, (sr9) obj7, (wr4) obj6, (h15) obj5, (ut5) obj4, (er4) obj3, this.u, (cz2) qt5Var, (uu5) obj, iK, this.x);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                rpe.u((et5) obj9, (sr9) obj7, this.u, (fje) obj8, (jq1) obj6, (ll1) obj5, (s1b) obj4, (c3a) obj3, (cz2) qt5Var, (uu5) obj, iK2, this.x);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(i | 1);
                sy1.g((String) obj9, (List) obj8, (String) obj6, (et5) obj5, (sr9) obj7, (String) obj4, (et5) obj3, this.u, (cz2) qt5Var, (uu5) obj, iK3, this.x);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK4 = nal.K(i | 1);
                f5d.b((et5) obj9, (et5) obj8, (wv0) obj7, (String) obj6, (String) obj5, (String) obj4, this.u, (e5d) obj3, (et5) qt5Var, (uu5) obj, iK4, this.x);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q20(et5 et5Var, sr9 sr9Var, boolean z, fje fjeVar, jq1 jq1Var, ll1 ll1Var, s1b s1bVar, c3a c3aVar, cz2 cz2Var, int i, int i2) {
        this.y = et5Var;
        this.t = sr9Var;
        this.u = z;
        this.z = fjeVar;
        this.A = jq1Var;
        this.B = ll1Var;
        this.C = s1bVar;
        this.D = c3aVar;
        this.v = cz2Var;
        this.w = i;
        this.x = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q20(qgi qgiVar, gt5 gt5Var, sr9 sr9Var, wr4 wr4Var, h15 h15Var, ut5 ut5Var, er4 er4Var, boolean z, cz2 cz2Var, int i, int i2) {
        this.y = qgiVar;
        this.z = gt5Var;
        this.t = sr9Var;
        this.A = wr4Var;
        this.B = h15Var;
        this.C = ut5Var;
        this.D = er4Var;
        this.u = z;
        this.v = cz2Var;
        this.w = i;
        this.x = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ q20(String str, List list, String str2, et5 et5Var, sr9 sr9Var, String str3, et5 et5Var2, boolean z, cz2 cz2Var, int i, int i2) {
        this.y = str;
        this.z = list;
        this.A = str2;
        this.B = et5Var;
        this.t = sr9Var;
        this.C = str3;
        this.D = et5Var2;
        this.u = z;
        this.v = cz2Var;
        this.w = i;
        this.x = i2;
    }
}
