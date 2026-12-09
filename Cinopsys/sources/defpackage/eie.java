package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class eie extends ojg implements yt5 {
    public /* synthetic */ ws3 A;
    public /* synthetic */ boolean w;
    public /* synthetic */ q6h x;
    public /* synthetic */ i4 y;
    public /* synthetic */ boolean z;

    public eie(ja3 ja3Var) {
        super(6, ja3Var);
    }

    @Override // defpackage.yt5
    public final Object o(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
        eie eieVar = new eie((ja3) obj6);
        eieVar.w = zBooleanValue;
        eieVar.x = (q6h) obj2;
        eieVar.y = (i4) obj3;
        eieVar.z = zBooleanValue2;
        eieVar.A = (ws3) obj5;
        return eieVar.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        q6h q6hVar = this.x;
        i4 i4Var = this.y;
        boolean z2 = this.z;
        ws3 ws3Var = this.A;
        d26.N(obj);
        return new qhe(z, q6hVar, i4Var, z2, ws3Var);
    }
}
