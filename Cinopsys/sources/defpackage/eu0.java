package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eu0 {
    public final f4b a;
    public final yz b;
    public final f4b c;
    public final f4b d;
    public final yz e;
    public float f;

    public eu0() {
        Boolean bool = Boolean.FALSE;
        this.a = tl8.B(bool);
        this.b = bf3.a(0.0f);
        this.c = tl8.B(b1d.e);
        this.d = tl8.B(bool);
        this.e = new yz(new rma(0L), ick.n, (Object) null, 12);
        this.f = 1.0f;
    }

    public final boolean a() {
        return ((Boolean) this.a.getValue()).booleanValue();
    }

    public final boolean b() {
        return a() || ((Number) this.b.d()).floatValue() > 0.0f;
    }

    public final float c() {
        return zsk.t(1.0f - (rma.d(((rma) this.e.d()).a) / (this.f * 0.5f)), 0.0f, 1.0f) * zsk.t(((Number) this.b.d()).floatValue(), 0.0f, 1.0f);
    }

    public final void d(boolean z) {
        this.d.setValue(Boolean.valueOf(z));
    }

    public final void e(boolean z) {
        this.a.setValue(Boolean.valueOf(z));
    }
}
