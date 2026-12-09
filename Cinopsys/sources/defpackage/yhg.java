package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yhg implements gt5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ eu0 t;
    public final /* synthetic */ float u;

    public /* synthetic */ yhg(float f, eu0 eu0Var) {
        this.u = f;
        this.t = eu0Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        float f = this.u;
        eu0 eu0Var = this.t;
        switch (b) {
            case 0:
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                xcdVar.o(f);
                xcdVar.p(f);
                float fT = zsk.t(((Number) eu0Var.b.d()).floatValue() / 0.35f, 0.0f, 1.0f);
                xcdVar.c(1.0f - ((3.0f - (fT * 2.0f)) * (fT * fT)));
                xcdVar.g(2);
                break;
            default:
                dh7 dh7Var = (dh7) obj;
                dh7Var.getClass();
                float f2 = f / 2.0f;
                eu0Var.c.setValue(qgl.f(f2, rma.i(dh7Var.F(0L), (((long) Float.floatToRawIntBits(((int) (dh7Var.a() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(((int) (dh7Var.a() & 4294967295L)) / 2.0f)) & 4294967295L))));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ yhg(eu0 eu0Var, float f) {
        this.t = eu0Var;
        this.u = f;
    }
}
