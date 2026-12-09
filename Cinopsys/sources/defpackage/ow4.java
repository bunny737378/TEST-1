package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ow4 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ Object G;
    public final /* synthetic */ Object H;
    public final /* synthetic */ qt5 I;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ String t;
    public final /* synthetic */ ut5 u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ int y;
    public final /* synthetic */ Object z;

    public /* synthetic */ ow4(g gVar, String str, ut5 ut5Var, boolean z, boolean z2, vbd vbdVar, u57 u57Var, boolean z3, cz2 cz2Var, cz2 cz2Var2, cz2 cz2Var3, cz2 cz2Var4, s0h s0hVar, s1b s1bVar, cz2 cz2Var5, int i) {
        this.z = gVar;
        this.t = str;
        this.u = ut5Var;
        this.v = z;
        this.w = z2;
        this.A = vbdVar;
        this.B = u57Var;
        this.x = z3;
        this.C = cz2Var;
        this.D = cz2Var2;
        this.E = cz2Var3;
        this.F = cz2Var4;
        this.G = s0hVar;
        this.H = s1bVar;
        this.I = cz2Var5;
        this.y = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.y;
        qt5 qt5Var = this.I;
        Object obj3 = this.H;
        Object obj4 = this.G;
        Object obj5 = this.F;
        Object obj6 = this.E;
        Object obj7 = this.D;
        Object obj8 = this.C;
        Object obj9 = this.B;
        Object obj10 = this.A;
        Object obj11 = this.z;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                qw4.a((v2) obj11, (sr9) obj9, (v2) obj10, this.v, this.t, (Integer) obj6, this.w, (tdb) obj5, (cn) obj4, this.u, (String) obj8, (String) obj7, (gt5) obj3, (gt5) qt5Var, this.x, (uu5) obj, iK);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                ((g) obj11).h(this.t, this.u, this.v, this.w, (vbd) obj10, (u57) obj9, this.x, (cz2) obj8, (cz2) obj7, (cz2) obj6, (cz2) obj5, (s0h) obj4, (s1b) obj3, (cz2) qt5Var, (uu5) obj, iK2);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ow4(v2 v2Var, sr9 sr9Var, v2 v2Var2, boolean z, String str, Integer num, boolean z2, tdb tdbVar, cn cnVar, ut5 ut5Var, String str2, String str3, gt5 gt5Var, gt5 gt5Var2, boolean z3, int i) {
        this.z = v2Var;
        this.B = sr9Var;
        this.A = v2Var2;
        this.v = z;
        this.t = str;
        this.E = num;
        this.w = z2;
        this.F = tdbVar;
        this.G = cnVar;
        this.u = ut5Var;
        this.C = str2;
        this.D = str3;
        this.H = gt5Var;
        this.I = gt5Var2;
        this.x = z3;
        this.y = i;
    }
}
