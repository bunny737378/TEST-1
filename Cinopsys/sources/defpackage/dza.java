package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dza extends ojg implements xt5 {
    public /* synthetic */ boolean w;
    public /* synthetic */ Long x;
    public /* synthetic */ boolean y;
    public /* synthetic */ boolean z;

    @Override // defpackage.xt5
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
        dza dzaVar = new dza(5, (ja3) obj5);
        dzaVar.w = zBooleanValue;
        dzaVar.x = (Long) obj2;
        dzaVar.y = zBooleanValue2;
        dzaVar.z = zBooleanValue3;
        return dzaVar.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        Long l = this.x;
        boolean z2 = this.y;
        boolean z3 = this.z;
        d26.N(obj);
        return new phg(z, l, z2, z3);
    }
}
