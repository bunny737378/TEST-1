package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class md6 extends ojg implements vt5 {
    public /* synthetic */ boolean w;
    public /* synthetic */ boolean x;
    public final /* synthetic */ vd6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md6(vd6 vd6Var, ja3 ja3Var) {
        super(3, ja3Var);
        this.y = vd6Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        md6 md6Var = new md6(this.y, (ja3) obj3);
        md6Var.w = zBooleanValue;
        md6Var.x = zBooleanValue2;
        return md6Var.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        boolean z2 = this.x;
        d26.N(obj);
        bg2 bg2Var = this.y.j;
        return Boolean.valueOf(z || z2);
    }
}
