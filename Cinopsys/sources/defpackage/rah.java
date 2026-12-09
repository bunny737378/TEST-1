package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rah implements qah {
    public final boolean q;
    public final f4b t;
    public final c4b u;
    public final c4b v;
    public final c4b w;
    public final c4b x;

    public rah(int i, int i2, int i3, boolean z) {
        if (i < 0 || i >= 24) {
            ds.i("initialHour should in [0..23] range");
            throw null;
        }
        if (i2 < 0 || i2 >= 60) {
            ds.i("initialMinute should be in [0..59] range");
            throw null;
        }
        this.q = z;
        this.t = tl8.B(new pah(i3));
        this.u = new c4b(i);
        this.v = new c4b(i2);
        this.w = new c4b(i);
        this.x = new c4b(i2);
    }

    public final void a(int i) {
        this.v.i(i);
        this.x.i(i);
    }

    @Override // defpackage.qah
    public final int b() {
        return this.u.h();
    }

    @Override // defpackage.qah
    public final void c(int i) {
        this.u.i(i);
        this.w.i(i);
    }

    @Override // defpackage.qah
    public final int f() {
        return ((pah) this.t.getValue()).a ? 1 : 0;
    }

    @Override // defpackage.qah
    public final boolean g() {
        return this.q;
    }
}
