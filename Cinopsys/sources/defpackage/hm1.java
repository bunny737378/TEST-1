package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hm1 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ xqe t;
    public final /* synthetic */ hc3 u;
    public final /* synthetic */ et5 v;

    public /* synthetic */ hm1(hc3 hc3Var, xqe xqeVar, et5 et5Var) {
        this.q = (byte) 3;
        this.u = hc3Var;
        this.t = xqeVar;
        this.v = et5Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        yqe yqeVar = yqe.q;
        woi woiVar = woi.a;
        et5 et5Var = this.v;
        hc3 hc3Var = this.u;
        xqe xqeVar = this.t;
        switch (b) {
            case 0:
                int iOrdinal = xqeVar.d().ordinal();
                if (iOrdinal == 1) {
                    et5Var.b();
                } else if (iOrdinal != 2) {
                    i53.A(hc3Var, null, null, new sa0(xqeVar, null, (byte) 4), 3);
                } else {
                    i53.A(hc3Var, null, null, new sa0(xqeVar, null, (byte) 3), 3);
                }
                return woiVar;
            case 1:
                if (((Boolean) xqeVar.c.j(yqeVar)).booleanValue()) {
                    i53.A(hc3Var, null, null, new sa0(xqeVar, null, (byte) 7), 3).W(new im1(xqeVar, et5Var, (byte) 0));
                }
                return woiVar;
            case 2:
                int iOrdinal2 = xqeVar.d().ordinal();
                if (iOrdinal2 == 0) {
                    i53.A(hc3Var, null, null, new sa0(xqeVar, null, (byte) 10), 3);
                    return woiVar;
                }
                if (iOrdinal2 == 1) {
                    et5Var.b();
                    return woiVar;
                }
                if (iOrdinal2 == 2) {
                    i53.A(hc3Var, null, null, new sa0(xqeVar, null, (byte) 9), 3);
                    return woiVar;
                }
                qp3.c();
                return null;
            case 3:
                return i53.A(hc3Var, null, null, new sa0(xqeVar, null, (byte) 13), 3).W(new im1(xqeVar, et5Var, (byte) 2));
            case 4:
                if (((Boolean) xqeVar.c.j(yqeVar)).booleanValue()) {
                    i53.A(hc3Var, null, null, new sa0(xqeVar, null, (byte) 15), 3).W(new im1(xqeVar, et5Var, (byte) 3));
                }
                return woiVar;
            default:
                if (xqeVar.d() == yqe.t && xqeVar.e()) {
                    i53.A(hc3Var, null, null, new sa0(xqeVar, null, (byte) 16), 3);
                } else {
                    i53.A(hc3Var, null, null, new sa0(xqeVar, null, (byte) 17), 3).W(new qf(et5Var, (byte) 27));
                }
                return woiVar;
        }
    }

    public /* synthetic */ hm1(xqe xqeVar, hc3 hc3Var, et5 et5Var, byte b) {
        this.q = b;
        this.t = xqeVar;
        this.u = hc3Var;
        this.v = et5Var;
    }

    public /* synthetic */ hm1(xqe xqeVar, et5 et5Var, hc3 hc3Var, byte b) {
        this.q = b;
        this.t = xqeVar;
        this.v = et5Var;
        this.u = hc3Var;
    }
}
