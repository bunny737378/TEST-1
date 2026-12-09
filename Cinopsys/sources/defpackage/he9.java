package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class he9 extends ojg implements vt5 {
    public /* synthetic */ boolean w;

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        he9 he9Var = new he9(3, (ja3) obj3);
        he9Var.w = zBooleanValue;
        return he9Var.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        d26.N(obj);
        return Boolean.valueOf(z);
    }
}
