package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hme implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ e4a u;

    public /* synthetic */ hme(et5 et5Var, e4a e4aVar, byte b) {
        this.q = b;
        this.t = et5Var;
        this.u = e4aVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.u;
        et5 et5Var = this.t;
        switch (b) {
            case 0:
                if (!((Boolean) obj).booleanValue()) {
                    et5Var = (et5) e4aVar.getValue();
                }
                et5Var.b();
                break;
            default:
                ysf ysfVar = (ysf) obj;
                float fFloatValue = ((Number) et5Var.b()).floatValue();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (ysfVar.a >> 32)) * fFloatValue;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ysfVar.a & 4294967295L)) * fFloatValue;
                if (Float.intBitsToFloat((int) (((ysf) e4aVar.getValue()).a >> 32)) != fIntBitsToFloat || Float.intBitsToFloat((int) (((ysf) e4aVar.getValue()).a & 4294967295L)) != fIntBitsToFloat2) {
                    e4aVar.setValue(new ysf((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)));
                }
                break;
        }
        return woiVar;
    }
}
