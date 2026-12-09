package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ctf extends vh7 {
    public b30 G;
    public boolean J;
    public long H = -9223372034707292160L;
    public long I = h63.b(0, 0, 0, 0, 15);
    public final f4b K = tl8.B(null);

    public ctf(b30 b30Var) {
        this.G = b30Var;
    }

    @Override // defpackage.qh7
    public final xa9 c(final ab9 ab9Var, sa9 sa9Var, long j) {
        lib libVarI;
        char c;
        long j2;
        long jD;
        if (ab9Var.u0()) {
            this.I = j;
            this.J = true;
            libVarI = sa9Var.I(j);
        } else {
            libVarI = sa9Var.I(this.J ? this.I : j);
        }
        final lib libVar = libVarI;
        long j3 = (((long) libVar.t) & 4294967295L) | (((long) libVar.q) << 32);
        if (ab9Var.u0()) {
            this.H = j3;
            c = ' ';
            jD = j3;
            j2 = jD;
        } else {
            long j4 = bv3.D(this.H) ? this.H : j3;
            f4b f4bVar = this.K;
            btf btfVar = (btf) f4bVar.getValue();
            if (btfVar != null) {
                yz yzVar = btfVar.a;
                c = ' ';
                j2 = j3;
                boolean z = (a57.b(j4, ((a57) yzVar.d()).a) || yzVar.e()) ? false : true;
                if (!a57.b(j4, ((a57) yzVar.f.getValue()).a) || z) {
                    btfVar.b = ((a57) yzVar.d()).a;
                    i53.A(h1(), null, null, new tu2((byte) 3, j4, null, btfVar, this), 3);
                }
            } else {
                long j5 = j4;
                c = ' ';
                j2 = j3;
                btfVar = new btf(new yz(new a57(j5), ick.p, new a57(4294967297L), 8), j5);
            }
            f4bVar.setValue(btfVar);
            jD = h63.d(j, ((a57) btfVar.a.d()).a);
        }
        final int i = (int) (jD >> c);
        final int i2 = (int) (jD & 4294967295L);
        final long j6 = j2;
        return ab9Var.a0(i, i2, np4.q, new gt5(this) { // from class: atf
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                kib kibVar = (kib) obj;
                long j7 = (((long) i) << 32) | (((long) i2) & 4294967295L);
                eh7 layoutDirection = ab9Var.getLayoutDirection();
                long j8 = j6;
                float f = (((int) (j7 >> 32)) - ((int) (j8 >> 32))) / 2.0f;
                float f2 = (((int) (j7 & 4294967295L)) - ((int) (j8 & 4294967295L))) / 2.0f;
                float f3 = layoutDirection == eh7.q ? -1.0f : (-1.0f) * (-1.0f);
                kib.k(kibVar, libVar, (((long) Math.round((f3 + 1.0f) * f)) << 32) | (((long) Math.round((1.0f - 1.0f) * f2)) & 4294967295L));
                return woi.a;
            }
        });
    }

    @Override // defpackage.rr9
    public final void l1() {
        this.H = -9223372034707292160L;
        this.J = false;
    }

    @Override // defpackage.rr9
    public final void n1() {
        this.K.setValue(null);
    }
}
