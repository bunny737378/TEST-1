package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zx9 implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;
    public final /* synthetic */ et5 v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ boolean x;

    public /* synthetic */ zx9(String str, String str2, et5 et5Var, boolean z, boolean z2, int i) {
        this.t = str;
        this.u = str2;
        this.v = et5Var;
        this.w = z;
        this.x = z2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        String str;
        boolean z;
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    String str2 = this.t;
                    boolean z2 = this.w;
                    if (str2 != null) {
                        uu5Var.i0(1259288176);
                        str = str2;
                        sy1.p(0, 22, null, uu5Var, null, str, false, z2);
                        z = z2;
                    } else {
                        str = str2;
                        z = z2;
                        uu5Var.i0(383283532);
                    }
                    uu5Var.r(false);
                    String str3 = this.u;
                    if (str3 != null) {
                        uu5Var.i0(383321352);
                        xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                        int iHashCode = Long.hashCode(uu5Var.U);
                        scb scbVarM = uu5Var.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var, pr9.q);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, xhdVarA);
                        tl8.P(akd.x, uu5Var, scbVarM);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF0);
                        if (str != null) {
                            uu5Var.i0(348818906);
                            sy1.p(6, 30, null, uu5Var, null, " · ", false, false);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(348895786);
                            uu5Var.r(false);
                        }
                        if (this.x) {
                            uu5Var.i0(348935528);
                            sy1.p(384, 2, this.v, uu5Var, null, str3, true, z);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(349192239);
                            sy1.p(0, 22, null, uu5Var, null, str3, false, z);
                            uu5Var.r(false);
                        }
                        uu5Var.r(true);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(383321351);
                        uu5Var.r(false);
                    }
                }
                break;
            default:
                ((Integer) obj2).getClass();
                a7e.i(this.t, this.u, this.v, this.w, this.x, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ zx9(String str, boolean z, String str2, boolean z2, et5 et5Var) {
        this.t = str;
        this.w = z;
        this.u = str2;
        this.x = z2;
        this.v = et5Var;
    }
}
