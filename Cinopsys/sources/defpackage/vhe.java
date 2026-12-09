package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vhe extends ojg implements xt5 {
    public /* synthetic */ int w;
    public /* synthetic */ int x;
    public /* synthetic */ int y;
    public /* synthetic */ Integer z;

    @Override // defpackage.xt5
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        int iIntValue3 = ((Number) obj3).intValue();
        vhe vheVar = new vhe(5, (ja3) obj5);
        vheVar.w = iIntValue;
        vheVar.x = iIntValue2;
        vheVar.y = iIntValue3;
        vheVar.z = (Integer) obj4;
        return vheVar.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int i = this.w;
        int i2 = this.x;
        int i3 = this.y;
        Integer num = this.z;
        d26.N(obj);
        return new k3b(new Integer(Math.max(i + i2, num != null ? num.intValue() : 0)), new Integer(i3));
    }
}
