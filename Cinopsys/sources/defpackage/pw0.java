package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pw0 extends ojg implements yt5 {
    public /* synthetic */ int A;
    public /* synthetic */ hw0 w;
    public /* synthetic */ boolean x;
    public /* synthetic */ long y;
    public /* synthetic */ String z;

    public pw0(ja3 ja3Var) {
        super(6, ja3Var);
    }

    @Override // defpackage.yt5
    public final Object o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        long jLongValue = ((Number) obj3).longValue();
        int iIntValue = ((Number) obj5).intValue();
        pw0 pw0Var = new pw0((ja3) obj6);
        pw0Var.w = (hw0) obj;
        pw0Var.x = zBooleanValue;
        pw0Var.y = jLongValue;
        pw0Var.z = (String) obj4;
        pw0Var.A = iIntValue;
        return pw0Var.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        hw0 hw0Var = this.w;
        boolean z = this.x;
        long j = this.y;
        String str = this.z;
        int i = this.A;
        d26.N(obj);
        return hw0.a(hw0Var, z, j, str, i, null, null, 0, 0, 7711);
    }
}
