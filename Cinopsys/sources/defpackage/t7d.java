package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t7d implements wt5 {
    public final /* synthetic */ cyf A;
    public final /* synthetic */ byte q;
    public final /* synthetic */ Enum t;
    public final /* synthetic */ int u;
    public final /* synthetic */ b8d v;
    public final /* synthetic */ e4a w;
    public final /* synthetic */ kcc x;
    public final /* synthetic */ hc3 y;
    public final /* synthetic */ String z;

    public /* synthetic */ t7d(Enum r1, int i, b8d b8dVar, e4a e4aVar, kcc kccVar, hc3 hc3Var, String str, cyf cyfVar, byte b) {
        this.q = b;
        this.t = r1;
        this.u = i;
        this.v = b8dVar;
        this.w = e4aVar;
        this.x = kccVar;
        this.y = hc3Var;
        this.z = str;
        this.A = cyfVar;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.q;
        woi woiVar = woi.a;
        Enum r3 = this.t;
        pr9 pr9Var = pr9.q;
        switch (b) {
            case 0:
                l8d l8dVar = (l8d) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue = ((Number) obj4).intValue();
                l8dVar.getClass();
                int i = (iIntValue & 6) == 0 ? (uu5Var.g(l8dVar) ? 4 : 2) | iIntValue : iIntValue;
                if ((iIntValue & 48) == 0) {
                    i |= uu5Var.h(zBooleanValue) ? 32 : 16;
                }
                if (!uu5Var.Y(i & 1, (i & 147) != 146)) {
                    uu5Var.b0();
                } else {
                    f8d.a(zBooleanValue, ttf.f(pr9Var, 1.0f), ul8.N(-949292692, new s7d((i1f) r3, this.u, this.v, this.w, this.x, this.y, this.z, l8dVar, this.A, (byte) 0), uu5Var), uu5Var, ((i >> 3) & 14) | 432);
                }
                break;
            case 1:
                l8d l8dVar2 = (l8d) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                l8dVar2.getClass();
                int i2 = (iIntValue2 & 6) == 0 ? (uu5Var2.g(l8dVar2) ? 4 : 2) | iIntValue2 : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i2 |= uu5Var2.h(zBooleanValue2) ? 32 : 16;
                }
                if (!uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
                    uu5Var2.b0();
                } else {
                    f8d.a(zBooleanValue2, ttf.f(pr9Var, 1.0f), ul8.N(-930865939, new s7d((i1f) r3, this.u, this.v, this.w, this.x, this.y, this.z, l8dVar2, this.A, (byte) 1), uu5Var2), uu5Var2, ((i2 >> 3) & 14) | 432);
                }
                break;
            default:
                l8d l8dVar3 = (l8d) obj;
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue3 = ((Number) obj4).intValue();
                l8dVar3.getClass();
                int i3 = (iIntValue3 & 6) == 0 ? (uu5Var3.g(l8dVar3) ? 4 : 2) | iIntValue3 : iIntValue3;
                if ((iIntValue3 & 48) == 0) {
                    i3 |= uu5Var3.h(zBooleanValue3) ? 32 : 16;
                }
                if (!uu5Var3.Y(i3 & 1, (i3 & 147) != 146)) {
                    uu5Var3.b0();
                } else {
                    f8d.a(zBooleanValue3, ttf.f(pr9Var, 1.0f), ul8.N(-589283126, new s7d((a1a) r3, this.u, this.v, this.w, this.x, this.y, this.z, l8dVar3, this.A, (byte) 2), uu5Var3), uu5Var3, ((i3 >> 3) & 14) | 432);
                }
                break;
        }
        return woiVar;
    }
}
