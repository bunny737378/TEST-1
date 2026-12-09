package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ij4 implements ut5 {
    public final /* synthetic */ byte q = 2;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ int u;
    public final /* synthetic */ byte v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ qt5 x;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ij4(int i, jw6 jw6Var, boolean z, et5 et5Var, int i2, int i3) {
        this.u = i;
        this.w = jw6Var;
        this.t = z;
        this.x = et5Var;
        this.v = i3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        qt5 qt5Var = this.x;
        Object obj3 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iK = nal.K(49);
                hz1.p(this.u, this.t, (Integer) obj3, (et5) qt5Var, (uu5) obj, iK, this.v);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iK2 = nal.K(this.u | 1);
                m26.h((ea6) obj3, this.t, (cz2) qt5Var, (uu5) obj, iK2, this.v);
                break;
            default:
                ((Integer) obj2).getClass();
                int iK3 = nal.K(1);
                h6e.m(this.u, (jw6) obj3, this.t, (et5) qt5Var, (uu5) obj, iK3, this.v);
                break;
        }
        return woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ij4(int i, boolean z, Integer num, et5 et5Var, int i2, int i3) {
        this.u = i;
        this.t = z;
        this.w = num;
        this.x = et5Var;
        this.v = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ij4(ea6 ea6Var, boolean z, cz2 cz2Var, int i, int i2) {
        this.w = ea6Var;
        this.t = z;
        this.x = cz2Var;
        this.u = i;
        this.v = i2;
    }
}
