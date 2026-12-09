package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class f1d implements id7 {
    public static final f1d a = new f1d();
    public static final k9e b;

    static {
        i9e[] i9eVarArr = new i9e[0];
        if (xcg.X0("RecurrenceMode")) {
            ds.i("Blank serial names are prohibited");
            return;
        }
        lg2 lg2Var = new lg2("RecurrenceMode");
        lg2Var.a("name", ocg.b, (12 & 8) == 0);
        b = new k9e("RecurrenceMode", idg.E, lg2Var.c.size(), ze0.e1(i9eVarArr), lg2Var);
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        k9e k9eVar = b;
        h13 h13VarC = jv3Var.c(k9eVar);
        String strO = "";
        while (true) {
            int iK = h13VarC.k(k9eVar);
            if (iK == -1) {
                d1d d1dVarValueOf = d1d.valueOf(strO);
                h13VarC.a(k9eVar);
                return d1dVarValueOf;
            }
            if (iK != 0) {
                ds.r(bjb.n("Unexpected index: ", iK));
                return null;
            }
            strO = h13VarC.o(k9eVar, 0);
        }
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        d1d d1dVar = (d1d) obj;
        d1dVar.getClass();
        k9e k9eVar = b;
        i13 i13VarC = yp4Var.c(k9eVar);
        i13VarC.w(k9eVar, 0, d1dVar.name());
        i13VarC.a(k9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
