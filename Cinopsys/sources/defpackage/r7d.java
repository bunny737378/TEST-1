package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r7d implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ kcc t;
    public final /* synthetic */ hc3 u;
    public final /* synthetic */ b8d v;
    public final /* synthetic */ int w;
    public final /* synthetic */ e4a x;
    public final /* synthetic */ cyf y;
    public final /* synthetic */ String z;

    public /* synthetic */ r7d(kcc kccVar, hc3 hc3Var, b8d b8dVar, int i, e4a e4aVar, cyf cyfVar, String str, byte b) {
        this.q = b;
        this.t = kccVar;
        this.u = hc3Var;
        this.v = b8dVar;
        this.w = i;
        this.x = e4aVar;
        this.y = cyfVar;
        this.z = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.w;
        b8d b8dVar = this.v;
        String str = this.z;
        cyf cyfVar = this.y;
        hc3 hc3Var = this.u;
        e4a e4aVar = this.x;
        kcc kccVar = this.t;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (!zBooleanValue && ((w7d) e4aVar.getValue()).b(kccVar) <= 1) {
                    i53.A(hc3Var, null, null, new g93(cyfVar, str, null, (byte) 5), 3);
                } else {
                    b8dVar.e(new m7d(kccVar, i, zBooleanValue));
                }
                break;
            case 1:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                if (!zBooleanValue2 && ((w7d) e4aVar.getValue()).b(kccVar) <= 1) {
                    i53.A(hc3Var, null, null, new g93(cyfVar, str, null, (byte) 6), 3);
                } else {
                    b8dVar.e(new m7d(kccVar, i, zBooleanValue2));
                }
                break;
            default:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                if (!zBooleanValue3 && ((w7d) e4aVar.getValue()).b(kccVar) <= 1) {
                    i53.A(hc3Var, null, null, new g93(cyfVar, str, null, (byte) 7), 3);
                } else {
                    b8dVar.e(new m7d(kccVar, i, zBooleanValue3));
                }
                break;
        }
        return woiVar;
    }
}
