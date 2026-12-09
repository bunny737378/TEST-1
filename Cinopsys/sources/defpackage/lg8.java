package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class lg8 implements w04 {
    public final bl6 q;
    public boolean t;
    public long u = 9223372034707292159L;
    public long v = 0;
    public p3a w;
    public final /* synthetic */ og8 x;

    public lg8(og8 og8Var, bl6 bl6Var) {
        this.x = og8Var;
        this.q = bl6Var;
    }

    public final dh7 a() {
        this.t = true;
        og8 og8Var = this.x;
        dh7 dh7VarI0 = og8Var.I0();
        if (r47.b(this.u, 9223372034707292159L)) {
            this.u = bv3.J(dh7VarI0.F(0L));
            this.v = dh7VarI0.a();
        }
        og8Var.K0().Z.b();
        return dh7VarI0;
    }

    @Override // defpackage.w04
    public final float b() {
        return this.x.b();
    }

    public final void c(bl6 bl6Var, float f) {
        og8 og8Var = this.x;
        cid cidVar = og8Var.I;
        if (cidVar == null) {
            cidVar = new cid();
            og8Var.I = cidVar;
        }
        int iT0 = ze0.T0(cidVar.b, bl6Var);
        if (iT0 < 0) {
            int i = cidVar.a;
            bl6[] bl6VarArr = cidVar.b;
            if (i == bl6VarArr.length) {
                int i2 = i << 1;
                cidVar.b = (bl6[]) Arrays.copyOf(bl6VarArr, i2);
                cidVar.c = Arrays.copyOf(cidVar.c, i2);
                cidVar.d = Arrays.copyOf(cidVar.d, i2);
            }
            cidVar.b[i] = bl6Var;
            cidVar.d[i] = 3;
            cidVar.c[i] = f;
            cidVar.a++;
        } else {
            float[] fArr = cidVar.c;
            if (fArr[iT0] == f) {
                byte[] bArr = cidVar.d;
                if (bArr[iT0] == 2) {
                    bArr[iT0] = 0;
                }
            } else {
                fArr[iT0] = f;
                cidVar.d[iT0] = 1;
            }
        }
        bl6 bl6Var2 = this.q;
        if (bl6Var2 == null || e77.i(bl6Var, bl6Var2)) {
            return;
        }
        p3a p3aVar = this.w;
        if (p3aVar == null) {
            p3aVar = new p3a(2);
            this.w = p3aVar;
        }
        if (p3aVar.f(bl6Var)) {
            return;
        }
        p3aVar.b(bl6Var);
    }

    @Override // defpackage.w04
    public final float r0() {
        return this.x.r0();
    }
}
