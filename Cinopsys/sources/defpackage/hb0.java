package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hb0 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ yz t;
    public final /* synthetic */ int u;

    public /* synthetic */ hb0(yz yzVar, int i, byte b) {
        this.q = b;
        this.t = yzVar;
        this.u = i;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        float f = 0.0f;
        int i = this.u;
        yz yzVar = this.t;
        xcd xcdVar = (xcd) obj;
        switch (b) {
            case 0:
                xcdVar.getClass();
                float fFloatValue = ((Number) yzVar.d()).floatValue();
                int i2 = jb0.b;
                int i3 = (int) (i2 * fFloatValue);
                int i4 = i2 - 1;
                if (i3 > i4) {
                    i3 = i4;
                }
                float fD = jb0.d(jb0.c(fFloatValue), 0.0f, 0.14f);
                if (i == i3) {
                    f = fD;
                } else if (i == ((i3 + i2) - 1) % i2) {
                    f = 1.0f - fD;
                }
                xcdVar.c(f);
                break;
            default:
                xcdVar.getClass();
                float fT = zsk.t(((Number) yzVar.d()).floatValue() - i, 0.0f, 1.0f);
                if (fT < 1.0f) {
                    xcdVar.v(v7h.I(0.5f, 0.0f));
                    xcdVar.k((-100.0f) * fT);
                    xcdVar.c(1.0f - fT);
                    xcdVar.e(xcdVar.K.b() * 8.0f);
                } else {
                    xcdVar.c(0.0f);
                }
                break;
        }
        return woiVar;
    }
}
