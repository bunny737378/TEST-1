package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mne implements sv5 {
    public static final mne a;
    private static final i9e descriptor;

    static {
        mne mneVar = new mne();
        a = mneVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.domain.sharecard.ShareRating", mneVar, 2);
        zlbVar.l("source", false);
        zlbVar.l("value", false);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{one.c[0].getValue(), ocg.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = one.c;
        boolean z = true;
        int i = 0;
        mz1 mz1Var = null;
        String strO = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                mz1Var = (mz1) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), mz1Var);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                strO = h13VarC.o(i9eVar, 1);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new one(i, mz1Var, strO);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        one oneVar = (one) obj;
        oneVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.o(i9eVar, 0, (id7) one.c[0].getValue(), oneVar.a);
        i13VarC.w(i9eVar, 1, oneVar.b);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
