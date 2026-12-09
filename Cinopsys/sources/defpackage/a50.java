package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a50 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;

    public /* synthetic */ a50(int i, int i2, cz2 cz2Var, boolean z) {
        this.q = (byte) 0;
        this.u = z;
        this.t = i;
        this.v = cz2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        long jC;
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.t;
        Object obj3 = this.v;
        boolean z = this.u;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                u6e.u(i, nal.K(433), (cz2) obj3, (uu5) obj, z);
                break;
            case 1:
                jw6 jw6Var = (jw6) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    String strD0 = ual.d0(i, uu5Var);
                    if (z) {
                        uu5Var.i0(-644498779);
                        jC = ((pl8) uu5Var.k(sl8.a)).a.s;
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-644419016);
                        jC = wl2.c(0.38f, ((pl8) uu5Var.k(sl8.a)).a.q);
                        uu5Var.r(false);
                    }
                    rs6.a(jw6Var, strD0, null, jC, uu5Var, 0, 4);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                qw4.u(i, z, (sr9) obj3, (uu5) obj, nal.K(385));
                break;
            case 3:
                ((Integer) obj2).getClass();
                ck7.p((ea8) obj3, z, (uu5) obj, nal.K(i | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                q7b.g(z, (ut5) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                q7b.k((src) obj3, z, (uu5) obj, nal.K(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                x0e.a(z, (zz) obj3, (uu5) obj, nal.K(i | 1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ a50(int i, boolean z, sr9 sr9Var, int i2) {
        this.q = (byte) 2;
        this.t = i;
        this.u = z;
        this.v = sr9Var;
    }

    public /* synthetic */ a50(jw6 jw6Var, int i, boolean z) {
        this.q = (byte) 1;
        this.v = jw6Var;
        this.t = i;
        this.u = z;
    }

    public /* synthetic */ a50(Object obj, boolean z, int i, byte b) {
        this.q = b;
        this.v = obj;
        this.u = z;
        this.t = i;
    }

    public /* synthetic */ a50(boolean z, Object obj, int i, byte b) {
        this.q = b;
        this.u = z;
        this.v = obj;
        this.t = i;
    }
}
