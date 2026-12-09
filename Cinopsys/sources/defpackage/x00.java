package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class x00 {
    public final float a;
    public final hc3 b;
    public final et5 c;
    public final et5 d;
    public final boolean e;
    public final yz f;
    public r0b g;
    public x3g h;
    public p4g i;
    public long j;
    public boolean k;

    public x00(float f, hc3 hc3Var, et5 et5Var, et5 et5Var2) {
        this.a = f;
        this.b = hc3Var;
        this.c = et5Var;
        this.d = et5Var2;
        this.e = hc3Var.i().R(ya6.D) != null;
        this.f = bf3.a(f);
        this.g = new r0b(null, null, null, f);
    }

    public final void a() {
        this.j++;
        this.k = false;
        p4g p4gVar = this.i;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.i = null;
    }

    public final float b() {
        return ((Number) this.f.d()).floatValue();
    }

    public final boolean c() {
        return this.k || this.f.e();
    }

    public final boolean d() {
        return c() || b() != this.a;
    }

    public final void e(float f, x3g x3gVar, boolean z, boolean z2) {
        long j = this.j + 1;
        this.j = j;
        p4g p4gVar = this.i;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.k = true;
        this.i = i53.A(this.b, z2 ? c84.u : ip4.q, null, new w00(z, x3gVar, this, f, j, null), 2);
    }

    public final void f(r0b r0bVar) {
        this.g = r0bVar;
        this.h = null;
        t06 t06Var = r0bVar.c;
        e(t06Var != null ? t06Var.a : r0bVar.d, null, true, false);
    }
}
