package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pa3 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ sr9 v;
    public final /* synthetic */ int w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ pa3(sr9 sr9Var, go goVar, int i, boolean z, sj5 sj5Var, boolean z2, int i2) {
        this.q = (byte) 5;
        this.v = sr9Var;
        this.x = goVar;
        this.w = i;
        this.t = z;
        this.y = sj5Var;
        this.u = z2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        int i = this.w;
        woi woiVar = woi.a;
        Object obj3 = this.y;
        Object obj4 = this.x;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(i | 1);
                jz1.i((wv0) obj4, this.t, this.u, (gt5) obj3, this.v, (uu5) obj, iK);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(i | 1);
                cz1.y(this.t, this.u, (et5) obj4, (et5) obj3, this.v, (uu5) obj, iK2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(i | 1);
                ck7.i((ea8) obj4, this.t, this.u, (et5) obj3, this.v, (uu5) obj, iK3);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iK4 = nal.K(i | 1);
                c6e.R((String) obj4, (String) obj3, this.v, this.t, this.u, (uu5) obj, iK4);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iK5 = nal.K(i | 1);
                mhg.p((sch) obj4, this.t, this.u, this.v, (et5) obj3, (uu5) obj, iK5);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK6 = nal.K(1);
                oah.d(this.v, (go) obj4, this.w, this.t, (sj5) obj3, this.u, (uu5) obj, iK6);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ pa3(sch schVar, boolean z, boolean z2, sr9 sr9Var, et5 et5Var, int i) {
        this.q = (byte) 4;
        this.x = schVar;
        this.t = z;
        this.u = z2;
        this.v = sr9Var;
        this.y = et5Var;
        this.w = i;
    }

    public /* synthetic */ pa3(Object obj, boolean z, boolean z2, qt5 qt5Var, sr9 sr9Var, int i, byte b) {
        this.q = b;
        this.x = obj;
        this.t = z;
        this.u = z2;
        this.y = qt5Var;
        this.v = sr9Var;
        this.w = i;
    }

    public /* synthetic */ pa3(String str, String str2, sr9 sr9Var, boolean z, boolean z2, int i) {
        this.q = (byte) 3;
        this.x = str;
        this.y = str2;
        this.v = sr9Var;
        this.t = z;
        this.u = z2;
        this.w = i;
    }

    public /* synthetic */ pa3(boolean z, boolean z2, et5 et5Var, et5 et5Var2, sr9 sr9Var, int i) {
        this.q = (byte) 1;
        this.t = z;
        this.u = z2;
        this.x = et5Var;
        this.y = et5Var2;
        this.v = sr9Var;
        this.w = i;
    }
}
