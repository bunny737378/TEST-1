package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r6d implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ e4a u;
    public final /* synthetic */ Enum v;
    public final /* synthetic */ pzi w;

    public /* synthetic */ r6d(Enum r1, int i, pzi pziVar, e4a e4aVar, byte b) {
        this.q = b;
        this.v = r1;
        this.t = i;
        this.w = pziVar;
        this.u = e4aVar;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        woi woiVar = woi.a;
        pzi pziVar = this.w;
        Enum r6 = this.v;
        switch (b) {
            case 0:
                l8d l8dVar = (l8d) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue = ((Number) obj4).intValue();
                u6d u6dVar = (u6d) pziVar;
                k24 k24Var = (k24) r6;
                l8dVar.getClass();
                int i = (iIntValue & 6) == 0 ? (uu5Var.g(l8dVar) ? 4 : 2) | iIntValue : iIntValue;
                if ((iIntValue & 48) == 0) {
                    i |= uu5Var.h(zBooleanValue) ? 32 : 16;
                }
                if (!uu5Var.Y(i & 1, (i & 147) != 146)) {
                    uu5Var.b0();
                } else {
                    int i2 = this.t + 1;
                    boolean z = !((s6d) this.u.getValue()).b().contains(k24Var);
                    boolean zI = uu5Var.i(u6dVar) | uu5Var.e(k24Var.ordinal());
                    Object objT = uu5Var.T();
                    if (zI || objT == a13.a) {
                        objT = new dbc(u6dVar, k24Var, (byte) 16);
                        uu5Var.t0(objT);
                    }
                    aab.g(zBooleanValue, k24Var, i2, z, (gt5) objT, f8d.c(l8dVar, uu5Var, 1), uu5Var, (i >> 3) & 14);
                }
                break;
            case 1:
                l8d l8dVar2 = (l8d) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                l8dVar2.getClass();
                int i3 = (iIntValue2 & 6) == 0 ? iIntValue2 | (uu5Var2.g(l8dVar2) ? 4 : 2) : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i3 |= uu5Var2.h(zBooleanValue2) ? 32 : 16;
                }
                if (!uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
                    uu5Var2.b0();
                } else {
                    f8d.a(zBooleanValue2, ttf.f(pr9Var, 1.0f), ul8.N(270131107, new f7d((cyb) r6, this.t, (i7d) pziVar, l8dVar2, this.u, (byte) 0), uu5Var2), uu5Var2, ((i3 >> 3) & 14) | 432);
                }
                break;
            default:
                l8d l8dVar3 = (l8d) obj;
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue3 = ((Number) obj4).intValue();
                l8dVar3.getClass();
                int i4 = (iIntValue3 & 6) == 0 ? iIntValue3 | (uu5Var3.g(l8dVar3) ? 4 : 2) : iIntValue3;
                if ((iIntValue3 & 48) == 0) {
                    i4 |= uu5Var3.h(zBooleanValue3) ? 32 : 16;
                }
                if (!uu5Var3.Y(i4 & 1, (i4 & 147) != 146)) {
                    uu5Var3.b0();
                } else {
                    f8d.a(zBooleanValue3, ttf.f(pr9Var, 1.0f), ul8.N(1655703771, new f7d((xtc) r6, this.t, (e8d) pziVar, l8dVar3, this.u, (byte) 1), uu5Var3), uu5Var3, ((i4 >> 3) & 14) | 432);
                }
                break;
        }
        return woiVar;
    }
}
