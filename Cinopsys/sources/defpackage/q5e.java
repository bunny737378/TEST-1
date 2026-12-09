package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class q5e {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public q5e f;
    public q5e g;

    public q5e(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        bArr.getClass();
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }

    public final q5e a() {
        q5e q5eVar = this.f;
        if (q5eVar == this) {
            q5eVar = null;
        }
        q5e q5eVar2 = this.g;
        q5eVar2.getClass();
        q5eVar2.f = this.f;
        q5e q5eVar3 = this.f;
        q5eVar3.getClass();
        q5eVar3.g = this.g;
        this.f = null;
        this.g = null;
        return q5eVar;
    }

    public final void b(q5e q5eVar) {
        q5eVar.getClass();
        q5eVar.g = this;
        q5eVar.f = this.f;
        q5e q5eVar2 = this.f;
        q5eVar2.getClass();
        q5eVar2.g = q5eVar;
        this.f = q5eVar;
    }

    public final q5e c() {
        this.d = true;
        return new q5e(this.a, this.b, this.c, true, false);
    }

    public final void d(q5e q5eVar, int i) {
        q5eVar.getClass();
        byte[] bArr = q5eVar.a;
        if (!q5eVar.e) {
            ds.r("only owner can write");
            return;
        }
        int i2 = q5eVar.c;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (q5eVar.d) {
                vbd.q();
                return;
            }
            int i4 = q5eVar.b;
            if (i3 - i4 > 8192) {
                vbd.q();
                return;
            }
            ze0.x0(0, i4, i2, bArr, bArr);
            i2 = q5eVar.c - q5eVar.b;
            q5eVar.c = i2;
            q5eVar.b = 0;
        }
        int i5 = this.b;
        ze0.x0(i2, i5, i5 + i, this.a, bArr);
        q5eVar.c += i;
        this.b += i;
    }

    public q5e() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }
}
