package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hb9 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ kb9 t;

    public /* synthetic */ hb9(kb9 kb9Var, byte b) {
        this.q = b;
        this.t = kb9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        kb9 kb9Var = this.t;
        float fFloatValue = ((Float) obj).floatValue();
        Float f = (Float) obj2;
        switch (b) {
            case 0:
                f.getClass();
                kb9Var.d.i(fFloatValue);
                break;
            default:
                float fFloatValue2 = f.floatValue();
                kb9Var.d.i(fFloatValue);
                kb9Var.f = fFloatValue2;
                break;
        }
        return woiVar;
    }
}
