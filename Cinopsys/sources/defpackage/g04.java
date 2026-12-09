package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class g04 implements wm2 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ g04(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // defpackage.wm2
    public final long a() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                h04 h04Var = (h04) obj;
                long j = ((fgd) h04Var.L.t).c;
                if (j != 16) {
                    return j;
                }
                ofd ofdVar = (ofd) bki.p(h04Var, sfd.b);
                if (ofdVar != null) {
                    long j2 = ofdVar.a;
                    if (j2 != 16) {
                        return j2;
                    }
                }
                return ((wl2) bki.p(h04Var, a73.a)).a;
            case 1:
                h04 h04Var2 = (h04) obj;
                return ((pl8) bki.p(h04Var2, sl8.a)).a.g;
            case 2:
                h04 h04Var3 = (h04) obj;
                return ((pl8) bki.p(h04Var3, sl8.a)).a.f;
            default:
                return ((fgd) obj).c;
        }
    }
}
