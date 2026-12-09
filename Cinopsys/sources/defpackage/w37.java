package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class w37 extends ojg implements wt5 {
    public /* synthetic */ boolean w;
    public /* synthetic */ int x;
    public /* synthetic */ boolean y;

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        w37 w37Var = new w37(4, (ja3) obj4);
        w37Var.w = zBooleanValue;
        w37Var.x = iIntValue;
        w37Var.y = zBooleanValue2;
        return w37Var.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        int i = this.x;
        boolean z2 = this.y;
        d26.N(obj);
        return new u37(i, z, z2);
    }
}
