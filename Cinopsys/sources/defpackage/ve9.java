package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ve9 extends ojg implements wt5 {
    public /* synthetic */ cze w;
    public /* synthetic */ int x;
    public /* synthetic */ ut4 y;
    public final /* synthetic */ ff9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve9(ff9 ff9Var, ja3 ja3Var) {
        super(4, ja3Var);
        this.z = ff9Var;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int iIntValue = ((Number) obj2).intValue();
        ve9 ve9Var = new ve9(this.z, (ja3) obj4);
        ve9Var.w = (cze) obj;
        ve9Var.x = iIntValue;
        ve9Var.y = (ut4) obj3;
        return ve9Var.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Integer num;
        int i;
        String str;
        Double d;
        boolean z;
        boolean z2;
        cze czeVar = this.w;
        int i2 = this.x;
        ut4 ut4Var = this.y;
        d26.N(obj);
        int i3 = ut4Var.a;
        int i4 = ut4Var.b;
        boolean z3 = czeVar != null && czeVar.n;
        if (czeVar != null) {
            num = czeVar.p;
            String str2 = czeVar.u;
            int i5 = czeVar.C;
            d = czeVar.q;
            str = str2;
            i = i5;
        } else {
            num = null;
            i = 0;
            str = null;
            d = null;
        }
        if (i2 <= 0 || i4 < i2) {
            z = false;
            z2 = false;
        } else {
            z2 = true;
            z = false;
        }
        return new uh9(z3, num, i3 > 0 ? true : z, z2, i4, i2, str, i, d);
    }
}
