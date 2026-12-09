package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dy3 implements yqd {
    public final gt5 a;
    public final cy3 b = new cy3(this);
    public final r4a c = new r4a();
    public final f4b d;
    public final f4b e;
    public final f4b f;

    public dy3(gt5 gt5Var) {
        this.a = gt5Var;
        Boolean bool = Boolean.FALSE;
        this.d = tl8.B(bool);
        this.e = tl8.B(bool);
        this.f = tl8.B(bool);
    }

    @Override // defpackage.yqd
    public final boolean a() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    @Override // defpackage.yqd
    public final Object b(k4a k4aVar, ut5 ut5Var, ja3 ja3Var) {
        Object objQ = bv3.q(ja3Var, new oy0((Object) this, (Object) k4aVar, (Object) ut5Var, (ja3) null, (byte) 7));
        return objQ == jc3.q ? objQ : woi.a;
    }

    @Override // defpackage.yqd
    public final float e(float f) {
        return ((Number) this.a.j(Float.valueOf(f))).floatValue();
    }
}
