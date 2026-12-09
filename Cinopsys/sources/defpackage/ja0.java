package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ja0 extends ojg implements wt5 {
    public /* synthetic */ boolean w;
    public /* synthetic */ wv0 x;
    public /* synthetic */ boolean y;

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        ja0 ja0Var = new ja0(4, (ja3) obj4);
        ja0Var.w = zBooleanValue;
        ja0Var.x = (wv0) obj2;
        ja0Var.y = zBooleanValue2;
        return ja0Var.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        wv0 wv0Var = this.x;
        boolean z2 = this.y;
        d26.N(obj);
        return Boolean.valueOf(z && wv0Var == null && z2);
    }
}
