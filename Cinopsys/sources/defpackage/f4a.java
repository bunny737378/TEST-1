package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class f4a extends znk {
    public final f4b t;
    public final f4b u;

    public f4a(Object obj) {
        super((byte) 5);
        this.t = tl8.B(obj);
        this.u = tl8.B(obj);
    }

    public final boolean a0() {
        return e77.i(this.t.getValue(), this.u.getValue()) && !((Boolean) ((f4b) this.q).getValue()).booleanValue();
    }

    public final void b0(Boolean bool) {
        this.u.setValue(bool);
    }

    @Override // defpackage.znk
    public final Object q() {
        return this.t.getValue();
    }

    @Override // defpackage.znk
    public final Object s() {
        return this.u.getValue();
    }

    @Override // defpackage.znk
    public final void x(Object obj) {
        this.t.setValue(obj);
    }
}
