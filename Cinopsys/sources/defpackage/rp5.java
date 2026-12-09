package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rp5 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ float u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ qt5 w;
    public final /* synthetic */ Object x;

    public /* synthetic */ rp5(int i, float f, s1b s1bVar, cz2 cz2Var, cz2 cz2Var2, int i2) {
        this.q = (byte) 0;
        this.t = i;
        this.u = f;
        this.v = s1bVar;
        this.w = cz2Var;
        this.x = cz2Var2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.x;
        qt5 qt5Var = this.w;
        Object obj4 = this.v;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(27649);
                vp5.b(this.t, this.u, (s1b) obj4, (cz2) qt5Var, (cz2) obj3, (uu5) obj, iK);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(385);
                mbc.f((i0g) obj4, (gt5) qt5Var, (sr9) obj3, this.t, this.u, (uu5) obj, iK2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(385);
                dbb.i((lrc) obj4, (gt5) qt5Var, (sr9) obj3, this.t, this.u, (uu5) obj, iK3);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ rp5(Enum r1, gt5 gt5Var, sr9 sr9Var, int i, float f, int i2, byte b) {
        this.q = b;
        this.v = r1;
        this.w = gt5Var;
        this.x = sr9Var;
        this.t = i;
        this.u = f;
    }
}
