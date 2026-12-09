package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fm7 {
    public final hc3 a;
    public final f56 b;
    public final bf0 c;
    public wr4 d;
    public h15 e;
    public x3g f;
    public boolean g;
    public final f4b h;
    public final f4b i;
    public final f4b j;
    public final f4b k;
    public long l;
    public long m;
    public long n;
    public j56 o;
    public final yz p;
    public final yz q;
    public final f4b r;

    public fm7(hc3 hc3Var, f56 f56Var, bf0 bf0Var) {
        this.a = hc3Var;
        this.b = f56Var;
        this.c = bf0Var;
        Boolean bool = Boolean.FALSE;
        this.h = tl8.B(bool);
        this.i = tl8.B(bool);
        this.j = tl8.B(bool);
        this.k = tl8.B(bool);
        this.l = 9223372034707292159L;
        long j = 0;
        this.m = 0L;
        this.n = 9223372034707292159L;
        this.o = f56Var.b();
        Object obj = null;
        int i = 12;
        this.p = new yz(new r47(j), ick.o, obj, i);
        this.q = new yz(Float.valueOf(1.0f), ick.i, obj, i);
        this.r = tl8.B(new r47(j));
    }

    public final void a() {
        j56 j56Var = this.o;
        if (j56Var != null) {
            f4b f4bVar = this.i;
            if (((Boolean) f4bVar.getValue()).booleanValue()) {
                return;
            }
            wr4 wr4Var = this.d;
            ja3 ja3Var = null;
            d35 d35VarC = wr4Var != null ? wr4Var.a.c() : null;
            hc3 hc3Var = this.a;
            if (d35VarC == null) {
                if (c()) {
                    j56Var.g(1.0f);
                    i53.A(hc3Var, null, null, new cm7(this, ja3Var, (byte) 0), 3);
                    return;
                }
                return;
            }
            f4bVar.setValue(Boolean.TRUE);
            boolean zC = c();
            if (!zC) {
                j56Var.g(d35VarC.a());
            }
            i53.A(hc3Var, null, null, new kg0((byte) 3, null, this, d35VarC, j56Var, zC), 3);
        }
    }

    public final void b() {
        if (((Boolean) this.h.getValue()).booleanValue()) {
            i53.A(this.a, null, null, new cm7(this, null, (byte) 1), 3);
        }
    }

    public final boolean c() {
        return ((Boolean) this.j.getValue()).booleanValue();
    }

    public final void d() {
        f4b f4bVar = this.h;
        boolean zBooleanValue = ((Boolean) f4bVar.getValue()).booleanValue();
        byte b = 3;
        hc3 hc3Var = this.a;
        ja3 ja3Var = null;
        if (zBooleanValue) {
            f4bVar.setValue(Boolean.FALSE);
            i53.A(hc3Var, null, null, new cm7(this, ja3Var, (byte) 2), 3);
        }
        f4b f4bVar2 = this.i;
        if (((Boolean) f4bVar2.getValue()).booleanValue()) {
            f4bVar2.setValue(Boolean.FALSE);
            i53.A(hc3Var, null, null, new cm7(this, ja3Var, b), 3);
        }
        if (c()) {
            this.j.setValue(Boolean.FALSE);
            i53.A(hc3Var, null, null, new cm7(this, ja3Var, (byte) 4), 3);
        }
        this.g = false;
        e(0L);
        this.l = 9223372034707292159L;
        j56 j56Var = this.o;
        if (j56Var != null) {
            this.b.a(j56Var);
        }
        this.o = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }

    public final void e(long j) {
        this.r.setValue(new r47(j));
    }
}
