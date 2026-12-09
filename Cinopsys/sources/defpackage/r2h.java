package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r2h {
    public static final pq6 g = rn3.H(new r8g(13), new f9g(27));
    public final b4b a;
    public final b4b b = new b4b(0.0f);
    public final c4b c = new c4b(0);
    public b1d d = b1d.e;
    public long e = h5h.b;
    public final f4b f;

    public r2h(dsa dsaVar, float f) {
        this.a = new b4b(f);
        this.f = new f4b(dsaVar, ya6.L);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    public final void a(dsa dsaVar, b1d b1dVar, int i, int i2) {
        float f;
        float f2;
        float f3 = i2 - i;
        this.b.i(f3);
        float f4 = b1dVar.a;
        float f5 = b1dVar.b;
        b1d b1dVar2 = this.d;
        float f6 = b1dVar2.a;
        b4b b4bVar = this.a;
        if (f4 != f6 || f5 != b1dVar2.b) {
            if (dsaVar == dsa.q) {
                f = b1dVar.d;
                f4 = f5;
            } else {
                f = b1dVar.c;
            }
            float fH = b4bVar.h();
            float f7 = i;
            float f8 = fH + f7;
            if (f > f8) {
                f2 = f - f8;
            } else if (f4 < fH) {
                float f9 = f - f4;
                if (f9 > f7) {
                    f2 = f - f8;
                } else if (f9 <= f7) {
                    f2 = f4 - fH;
                } else {
                    f2 = 0.0f;
                }
            } else {
                f2 = 0.0f;
            }
            b4bVar.i(b4bVar.h() + f2);
            this.d = b1dVar;
        }
        b4bVar.i(zsk.t(b4bVar.h(), 0.0f, f3));
        this.c.i(i);
    }
}
