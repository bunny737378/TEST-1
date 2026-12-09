package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e4c implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ qt5 B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ String t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ et5 v;
    public final /* synthetic */ sr9 w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ int y;
    public final /* synthetic */ short z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ e4c(u4c u4cVar, et5 et5Var, sr9 sr9Var, et5 et5Var2, boolean z, boolean z2, String str, List list, int i, int i2) {
        this.A = u4cVar;
        this.v = et5Var;
        this.w = sr9Var;
        this.B = et5Var2;
        this.u = z;
        this.x = z2;
        this.t = str;
        this.C = list;
        this.y = i;
        this.z = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.y;
        Object obj3 = this.C;
        qt5 qt5Var = this.B;
        Object obj4 = this.A;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                f4c.e((u4c) obj4, this.v, this.w, (et5) qt5Var, this.u, this.x, this.t, (List) obj3, (uu5) obj, iK, this.z);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                p7e.b(this.t, this.u, this.v, this.w, this.x, (s1b) obj4, (cz2) qt5Var, (cz2) obj3, (uu5) obj, iK2, this.z);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ e4c(String str, boolean z, et5 et5Var, sr9 sr9Var, boolean z2, s1b s1bVar, cz2 cz2Var, cz2 cz2Var2, int i, int i2) {
        this.t = str;
        this.u = z;
        this.v = et5Var;
        this.w = sr9Var;
        this.x = z2;
        this.A = s1bVar;
        this.B = cz2Var;
        this.C = cz2Var2;
        this.y = i;
        this.z = i2;
    }
}
