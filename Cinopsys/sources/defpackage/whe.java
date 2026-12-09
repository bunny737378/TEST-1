package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class whe extends ojg implements xt5 {
    public final /* synthetic */ kie A;
    public /* synthetic */ tui w;
    public /* synthetic */ rui x;
    public /* synthetic */ int y;
    public /* synthetic */ k3b z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public whe(kie kieVar, ja3 ja3Var) {
        super(5, ja3Var);
        this.A = kieVar;
    }

    @Override // defpackage.xt5
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int iIntValue = ((Number) obj3).intValue();
        whe wheVar = new whe(this.A, (ja3) obj5);
        wheVar.w = (tui) obj;
        wheVar.x = (rui) obj2;
        wheVar.y = iIntValue;
        wheVar.z = (k3b) obj4;
        return wheVar.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        tui tuiVar = this.w;
        rui ruiVar = this.x;
        int i = this.y;
        k3b k3bVar = this.z;
        d26.N(obj);
        int iIntValue = ((Number) k3bVar.q).intValue();
        int iIntValue2 = ((Number) k3bVar.t).intValue();
        if (tuiVar == null) {
            return null;
        }
        boolean z = ruiVar != null ? ruiVar.f : false;
        this.A.U.getClass();
        return eu7.a(tuiVar, i, iIntValue, iIntValue2, z, null, null, 0, null);
    }
}
