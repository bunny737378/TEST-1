package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ozd extends ojg implements yt5 {
    public /* synthetic */ int A;
    public /* synthetic */ Double w;
    public /* synthetic */ boolean x;
    public /* synthetic */ h0e y;
    public /* synthetic */ String z;

    public ozd(ja3 ja3Var) {
        super(6, ja3Var);
    }

    @Override // defpackage.yt5
    public final Object o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        int iIntValue = ((Number) obj5).intValue();
        ozd ozdVar = new ozd((ja3) obj6);
        ozdVar.w = (Double) obj;
        ozdVar.x = zBooleanValue;
        ozdVar.y = (h0e) obj3;
        ozdVar.z = (String) obj4;
        ozdVar.A = iIntValue;
        return ozdVar.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Double d = this.w;
        boolean z = this.x;
        h0e h0eVar = this.y;
        String str = this.z;
        int i = this.A;
        d26.N(obj);
        return new yyd(d, z, h0eVar, str, i);
    }
}
