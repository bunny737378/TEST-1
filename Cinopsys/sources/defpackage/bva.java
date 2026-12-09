package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bva implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ c3a v;
    public final /* synthetic */ s0h w;
    public final /* synthetic */ fje x;

    public /* synthetic */ bva(boolean z, boolean z2, c3a c3aVar, s0h s0hVar, fje fjeVar, byte b) {
        this.q = b;
        this.t = z;
        this.u = z2;
        this.v = c3aVar;
        this.w = s0hVar;
        this.x = fjeVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    g.R.g(this.t, this.u, this.v, null, this.w, this.x, 0.0f, 0.0f, uu5Var, 100663296, 200);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    g.R.g(this.t, this.u, this.v, null, this.w, this.x, 0.0f, 0.0f, uu5Var2, 100663296, 200);
                }
                break;
        }
        return woiVar;
    }
}
