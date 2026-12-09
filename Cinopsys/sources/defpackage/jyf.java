package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jyf implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ l1d t;
    public final /* synthetic */ gt5 u;

    public /* synthetic */ jyf(l1d l1dVar, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = l1dVar;
        this.u = gt5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.u;
        l1d l1dVar = this.t;
        float fFloatValue = ((Float) obj).floatValue();
        switch (b) {
            case 0:
                float f = l1dVar.q - fFloatValue;
                l1dVar.q = f;
                gt5Var.j(Float.valueOf(f));
                break;
            default:
                float f2 = l1dVar.q - fFloatValue;
                l1dVar.q = f2;
                gt5Var.j(Float.valueOf(f2));
                break;
        }
        return woiVar;
    }
}
