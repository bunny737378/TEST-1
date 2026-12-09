package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jvb implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ qt5 C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ String t;
    public final /* synthetic */ int u;
    public final /* synthetic */ String v;
    public final /* synthetic */ String w;
    public final /* synthetic */ sr9 x;
    public final /* synthetic */ String y;
    public final /* synthetic */ short z;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jvb(String str, int i, String str2, String str3, List list, et5 et5Var, sr9 sr9Var, et5 et5Var2, String str4, n58 n58Var, int i2, int i3) {
        this.t = str;
        this.u = i;
        this.v = str2;
        this.w = str3;
        this.A = list;
        this.B = et5Var;
        this.x = sr9Var;
        this.C = et5Var2;
        this.y = str4;
        this.D = n58Var;
        this.z = i3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.D;
        qt5 qt5Var = this.C;
        Object obj4 = this.B;
        Object obj5 = this.A;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(this.u | 1);
                p7b.l(this.t, this.v, (gvb) obj4, this.w, this.y, this.x, (String) obj5, (cz2) qt5Var, (cz2) obj3, (uu5) obj, iK, this.z);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(1);
                o2e.r(this.t, this.u, this.v, this.w, (List) obj5, (et5) obj4, this.x, (et5) qt5Var, this.y, (n58) obj3, (uu5) obj, iK2, this.z);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jvb(String str, String str2, gvb gvbVar, String str3, String str4, sr9 sr9Var, String str5, cz2 cz2Var, cz2 cz2Var2, int i, int i2) {
        this.t = str;
        this.v = str2;
        this.B = gvbVar;
        this.w = str3;
        this.y = str4;
        this.x = sr9Var;
        this.A = str5;
        this.C = cz2Var;
        this.D = cz2Var2;
        this.u = i;
        this.z = i2;
    }
}
