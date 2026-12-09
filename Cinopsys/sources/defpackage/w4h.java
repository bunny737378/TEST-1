package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w4h implements mb6 {
    public final d2h a;
    public final d2h b;
    public final f4b c;
    public final f4b d;
    public final f4b e;
    public final f4b f;
    public final io1 g;

    public w4h() {
        d2h d2hVar = new d2h();
        this.a = d2hVar;
        this.b = d2hVar;
        pp6 pp6Var = pp6.H;
        this.c = new f4b(null, pp6Var);
        this.d = new f4b(null, pp6Var);
        this.e = new f4b(null, pp6Var);
        this.f = tl8.B(new cf4(0.0f));
        this.g = new io1();
    }

    @Override // defpackage.mb6
    public final float a() {
        return ((cf4) this.f.getValue()).q;
    }

    public final long b(long j) {
        b1d b1dVarW;
        dh7 dh7VarF = f();
        b1d b1dVar = b1d.e;
        if (dh7VarF != null) {
            if (dh7VarF.w()) {
                dh7 dh7VarC = c();
                b1dVarW = dh7VarC != null ? dh7VarC.W(dh7VarF, true) : null;
            } else {
                b1dVarW = b1dVar;
            }
            if (b1dVarW != null) {
                b1dVar = b1dVarW;
            }
        }
        return q6e.v(j, b1dVar);
    }

    public final dh7 c() {
        return (dh7) this.e.getValue();
    }

    public final u4h d() {
        return (u4h) this.b.getValue();
    }

    public final int e(long j, boolean z) {
        u4h u4hVarD = d();
        if (u4hVarD == null) {
            return -1;
        }
        if (z) {
            j = b(j);
        }
        return u4hVarD.b.g(q6e.C(this, j));
    }

    public final dh7 f() {
        return (dh7) this.c.getValue();
    }

    public final boolean g(long j) {
        u4h u4hVarD = d();
        if (u4hVarD == null) {
            return false;
        }
        long jC = q6e.C(this, b(j));
        int iE = u4hVarD.b.e(Float.intBitsToFloat((int) (4294967295L & jC)));
        int i = (int) (jC >> 32);
        return Float.intBitsToFloat(i) >= u4hVarD.h(iE) && Float.intBitsToFloat(i) <= u4hVarD.i(iE);
    }
}
