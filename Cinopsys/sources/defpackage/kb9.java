package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kb9 {
    public final hc3 a;
    public final boolean b;
    public final ss5 c;
    public final b4b d;
    public p4g e;
    public float f;

    public kb9(hc3 hc3Var, boolean z, ss5 ss5Var) {
        hc3Var.getClass();
        this.a = hc3Var;
        this.b = z;
        this.c = ss5Var;
        this.d = new b4b(0.0f);
    }

    public final void a(float f) {
        p4g p4gVar = this.e;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.e = null;
        this.f = 0.0f;
        b4b b4bVar = this.d;
        b4bVar.i((f * 0.55f) + b4bVar.h());
    }

    public final void b(float f) {
        this.f = 0.0f;
        this.d.i(f - (((float) Math.ceil((f - 180.0f) / 360.0f)) * 360.0f));
        this.c.b();
    }

    public final void c(float f) {
        float fT = zsk.t(0.55f * f, -900.0f, 900.0f);
        byte b = 1;
        hc3 hc3Var = this.a;
        ja3 ja3Var = null;
        boolean z = this.b;
        b4b b4bVar = this.d;
        if (z) {
            jb9 jb9Var = new jb9(b4bVar.h(), ihk.o(b4bVar.h(), 0.0f, true), 0.0f, ayc.e0(1.0f, 500.0f, null, 4), this, null);
            p4g p4gVar = this.e;
            if (p4gVar != null) {
                p4gVar.l(null);
            }
            this.e = null;
            this.f = 0.0f;
            this.e = i53.A(hc3Var, null, null, new m41(b, ja3Var, jb9Var), 3);
            return;
        }
        jb9 jb9Var2 = new jb9(b4bVar.h(), ihk.o(b4bVar.h(), fT, false), fT, ayc.e0(0.72f, 90.0f, null, 4), this, null);
        p4g p4gVar2 = this.e;
        if (p4gVar2 != null) {
            p4gVar2.l(null);
        }
        this.e = null;
        this.f = 0.0f;
        this.e = i53.A(hc3Var, null, null, new m41(b, ja3Var, jb9Var2), 3);
    }

    public final void d() {
        if (this.b) {
            return;
        }
        float fH = this.d.h();
        ja3 ja3Var = null;
        ib9 ib9Var = new ib9(fH, (ul8.R(fH / 360.0f) * 360.0f) + 360.0f, this, null);
        p4g p4gVar = this.e;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.e = null;
        this.f = 0.0f;
        this.e = i53.A(this.a, null, null, new m41((byte) 1, ja3Var, ib9Var), 3);
    }

    public final void e() {
        b4b b4bVar = this.d;
        float fR = (ul8.R(b4bVar.h() / 180.0f) * 180.0f) + 180.0f;
        ja3 ja3Var = null;
        if (this.b) {
            p4g p4gVar = this.e;
            if (p4gVar != null) {
                p4gVar.l(null);
            }
            this.e = null;
            this.f = 0.0f;
            b(fR);
            return;
        }
        jb9 jb9Var = new jb9(b4bVar.h(), fR, this.f, ayc.e0(0.82f, 70.0f, null, 4), this, null);
        p4g p4gVar2 = this.e;
        if (p4gVar2 != null) {
            p4gVar2.l(null);
        }
        this.e = null;
        this.f = 0.0f;
        this.e = i53.A(this.a, null, null, new m41((byte) 1, ja3Var, jb9Var), 3);
    }
}
