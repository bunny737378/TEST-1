package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ked implements pe4 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ned t;

    public /* synthetic */ ked(ned nedVar, byte b) {
        this.q = b;
        this.t = nedVar;
    }

    @Override // defpackage.pe4
    public final double c(double d) {
        byte b = this.q;
        ned nedVar = this.t;
        switch (b) {
            case 0:
                return zsk.s(nedVar.k.c(d), nedVar.e, nedVar.f);
            default:
                return nedVar.n.c(zsk.s(d, nedVar.e, nedVar.f));
        }
    }
}
