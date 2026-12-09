package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class p5e {
    public final byte[] a;
    public int b;
    public int c;
    public q1d d;
    public boolean e;
    public p5e f;
    public p5e g;

    public p5e() {
        this.a = new byte[8192];
        this.e = true;
        this.d = null;
    }

    public final int a() {
        return this.a.length - this.c;
    }

    public final int b() {
        return this.c - this.b;
    }

    public final p5e c() {
        p5e p5eVar = this.f;
        p5e p5eVar2 = this.g;
        if (p5eVar2 != null) {
            p5eVar2.getClass();
            p5eVar2.f = this.f;
        }
        p5e p5eVar3 = this.f;
        if (p5eVar3 != null) {
            p5eVar3.getClass();
            p5eVar3.g = this.g;
        }
        this.f = null;
        this.g = null;
        return p5eVar;
    }

    public final void d(p5e p5eVar) {
        p5eVar.getClass();
        p5eVar.g = this;
        p5eVar.f = this.f;
        p5e p5eVar2 = this.f;
        if (p5eVar2 != null) {
            p5eVar2.g = p5eVar;
        }
        this.f = p5eVar;
    }

    public final p5e e() {
        q1d q1dVar = this.d;
        if (q1dVar == null) {
            p5e p5eVar = u5e.a;
            q1dVar = new q1d();
            this.d = q1dVar;
        }
        int i = this.b;
        int i2 = this.c;
        q1dVar.a();
        return new p5e(this.a, i, i2, q1dVar);
    }

    public final void f(p5e p5eVar, int i) {
        p5eVar.getClass();
        byte[] bArr = p5eVar.a;
        if (!p5eVar.e) {
            ds.r("only owner can write");
            return;
        }
        int i2 = p5eVar.c;
        if (i2 + i > 8192) {
            q1d q1dVar = p5eVar.d;
            if (q1dVar != null ? q1dVar.b() : false) {
                vbd.q();
                return;
            }
            int i3 = p5eVar.c;
            int i4 = p5eVar.b;
            if ((i3 + i) - i4 > 8192) {
                vbd.q();
                return;
            }
            ze0.x0(0, i4, i3, bArr, bArr);
            i2 = p5eVar.c - p5eVar.b;
            p5eVar.c = i2;
            p5eVar.b = 0;
        }
        int i5 = this.b;
        ze0.x0(i2, i5, i5 + i, this.a, bArr);
        p5eVar.c += i;
        this.b += i;
    }

    public p5e(byte[] bArr, int i, int i2, q1d q1dVar) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = q1dVar;
        this.e = false;
    }
}
