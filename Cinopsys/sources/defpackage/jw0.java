package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jw0 extends ojg implements vt5 {
    public /* synthetic */ int w;
    public /* synthetic */ int x;

    public jw0() {
        super(3, null);
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        jw0 jw0Var = new jw0(3, (ja3) obj3);
        jw0Var.w = iIntValue;
        jw0Var.x = iIntValue2;
        return jw0Var.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int i = this.w;
        int i2 = this.x;
        d26.N(obj);
        return new k3b(new Integer(i), new Integer(i2));
    }
}
