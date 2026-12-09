package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ac7 extends c2 {
    public final wa7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac7(ha7 ha7Var, wa7 wa7Var, String str) {
        super(ha7Var, str);
        ha7Var.getClass();
        wa7Var.getClass();
        this.f = wa7Var;
        this.a.add("primitive");
    }

    @Override // defpackage.c2
    public final wa7 G(String str) {
        str.getClass();
        if (str.equals("primitive")) {
            return this.f;
        }
        ds.i("This input can only handle primitives with 'primitive' tag");
        return null;
    }

    @Override // defpackage.c2
    public final wa7 U() {
        return this.f;
    }

    @Override // defpackage.h13
    public final int k(i9e i9eVar) {
        i9eVar.getClass();
        return 0;
    }

    public /* synthetic */ ac7(ha7 ha7Var, wa7 wa7Var) {
        this(ha7Var, wa7Var, null);
    }
}
