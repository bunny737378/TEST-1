package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n07 extends ojg implements ut5 {
    public /* synthetic */ float w;

    public n07() {
        super(2, null);
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((n07) v((ja3) obj2, Float.valueOf(((Number) obj).floatValue()))).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        n07 n07Var = new n07(2, ja3Var);
        n07Var.w = ((Number) obj).floatValue();
        return n07Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        float f = this.w;
        d26.N(obj);
        return Boolean.valueOf(f > 0.0f);
    }
}
