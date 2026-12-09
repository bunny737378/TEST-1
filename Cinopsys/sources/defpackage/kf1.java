package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kf1 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ z4h t;
    public final /* synthetic */ gt5 u;

    public /* synthetic */ kf1(z4h z4hVar, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = z4hVar;
        this.u = gt5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        gt5 gt5Var = this.u;
        z4h z4hVar = this.t;
        switch (b) {
            case 0:
                u4h u4hVar = (u4h) obj;
                if (z4hVar != null) {
                    z4hVar.a.setValue(u4hVar);
                }
                if (gt5Var != null) {
                    gt5Var.j(u4hVar);
                }
                return woi.a;
            default:
                z4hVar.c.add(gt5Var);
                return new db1(z4hVar, gt5Var, (byte) 14);
        }
    }
}
