package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class bc7 extends f2 {
    public wa7 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc7(ha7 ha7Var, gt5 gt5Var) {
        super(ha7Var, gt5Var);
        ha7Var.getClass();
        this.a.add("primitive");
    }

    @Override // defpackage.f2
    public final wa7 J() {
        wa7 wa7Var = this.g;
        if (wa7Var != null) {
            return wa7Var;
        }
        ds.i("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?");
        return null;
    }

    @Override // defpackage.f2
    public final void M(wa7 wa7Var, String str) {
        str.getClass();
        wa7Var.getClass();
        if (str != "primitive") {
            ds.i("This output can only consume primitives with 'primitive' tag");
        } else if (this.g != null) {
            ds.i("Primitive element was already recorded. Does call to .encodeXxx happen more than once?");
        } else {
            this.g = wa7Var;
            this.c.j(wa7Var);
        }
    }
}
