package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b24 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ c30 t;

    public /* synthetic */ b24(c30 c30Var, byte b) {
        this.q = b;
        this.t = c30Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        c30 c30Var = this.t;
        xcd xcdVar = (xcd) obj;
        switch (b) {
            case 0:
                xcdVar.getClass();
                xcdVar.o(((Number) c30Var.t.getValue()).floatValue());
                xcdVar.p(((Number) c30Var.t.getValue()).floatValue());
                break;
            case 1:
                xcdVar.getClass();
                xcdVar.o(((Number) c30Var.t.getValue()).floatValue());
                xcdVar.p(((Number) c30Var.t.getValue()).floatValue());
                break;
            case 2:
                xcdVar.getClass();
                xcdVar.o(((Number) c30Var.t.getValue()).floatValue());
                xcdVar.p(((Number) c30Var.t.getValue()).floatValue());
                break;
            case 3:
                xcdVar.getClass();
                xcdVar.o(((Number) c30Var.t.getValue()).floatValue());
                xcdVar.p(((Number) c30Var.t.getValue()).floatValue());
                break;
            case 4:
                xcdVar.getClass();
                xcdVar.o(((Number) c30Var.t.getValue()).floatValue());
                xcdVar.p(((Number) c30Var.t.getValue()).floatValue());
                break;
            case 5:
                xcdVar.getClass();
                float fFloatValue = ((Number) c30Var.t.getValue()).floatValue();
                xcdVar.m((1.0f - fFloatValue) * ((float) Math.sin(3.0f * fFloatValue * 2.0f * 3.1415927f)) * 15.0f);
                xcdVar.v(v7h.I(0.5f, 0.0f));
                break;
            case 6:
                xcdVar.getClass();
                xcdVar.o(((Number) c30Var.t.getValue()).floatValue());
                xcdVar.p(((Number) c30Var.t.getValue()).floatValue());
                break;
            case 7:
                xcdVar.getClass();
                xcdVar.o(((Number) c30Var.t.getValue()).floatValue());
                xcdVar.p(((Number) c30Var.t.getValue()).floatValue());
                break;
            case 8:
                xcdVar.getClass();
                xcdVar.o(((Number) c30Var.t.getValue()).floatValue());
                xcdVar.p(((Number) c30Var.t.getValue()).floatValue());
                break;
            case 9:
                xcdVar.getClass();
                xcdVar.o(((Number) c30Var.t.getValue()).floatValue());
                xcdVar.p(((Number) c30Var.t.getValue()).floatValue());
                break;
            default:
                xcdVar.getClass();
                float fCos = (((1.0f - ((float) Math.cos(((((Number) c30Var.t.getValue()).floatValue() * 3.0f) * 2.0f) * 3.1415927f))) * 0.06f) / 2.0f) + 1.0f;
                xcdVar.o(fCos);
                xcdVar.p(fCos);
                break;
        }
        return woiVar;
    }
}
