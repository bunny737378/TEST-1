package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class h8h {
    public final int a;
    public final rr9 b;
    public final gt5 c;
    public h8h d;
    public long e;
    public long f;
    public long g = Long.MIN_VALUE;
    public final /* synthetic */ i8h h;

    public h8h(i8h i8hVar, int i, rr9 rr9Var, gt5 gt5Var) {
        this.h = i8hVar;
        this.a = i;
        this.b = rr9Var;
        this.c = gt5Var;
    }

    public final void a(long j, long j2, long j3, long j4, float[] fArr) {
        n2d n2dVar;
        n2d n2dVar2;
        long j5 = this.h.f;
        rr9 rr9Var = this.b;
        gca gcaVarP = rn3.P(rr9Var, 2);
        ci7 ci7VarS = rn3.S(rr9Var);
        boolean zK = ci7VarS.K();
        aca acaVar = ci7VarS.Y;
        if (zK) {
            if (((gca) acaVar.e) != gcaVarP) {
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L);
                long j6 = gcaVarP.u;
                gca gcaVar = (gca) acaVar.e;
                gcaVar.getClass();
                long J = bv3.J(gcaVar.c0(gcaVarP, jFloatToRawIntBits, true));
                n2dVar = new n2d(J, (((long) (((int) (J >> 32)) + ((int) (j6 >> 32)))) << 32) | (((long) (((int) (J & 4294967295L)) + ((int) (j6 & 4294967295L)))) & 4294967295L), j3, j4, j5, fArr, rr9Var);
            } else {
                n2dVar = new n2d(j, j2, j3, j4, j5, fArr, rr9Var);
            }
            n2dVar2 = n2dVar;
        } else {
            n2dVar2 = null;
        }
        if (n2dVar2 == null) {
            return;
        }
        this.c.j(n2dVar2);
    }

    public final void b() {
        i8h i8hVar = this.h;
        a3a a3aVar = i8hVar.a;
        int i = this.a;
        h8h h8hVar = (h8h) a3aVar.h(i);
        if (h8hVar != null) {
            if (h8hVar == this) {
                h8h h8hVar2 = this.d;
                this.d = null;
                if (h8hVar2 != null) {
                    a3aVar.g(i, h8hVar2);
                    return;
                }
                ci7 ci7VarS = rn3.S(this.b.q);
                if (ci7VarS.J()) {
                    c1d rectManager = ((gt) fi7.a(ci7VarS)).getRectManager();
                    rectManager.getClass();
                    if (ci7VarS.y != -4) {
                        px6 px6Var = rectManager.c;
                        int iD = rectManager.d(ci7VarS);
                        long[] jArr = (long[]) px6Var.c;
                        int i2 = iD + 2;
                        jArr[i2] = jArr[i2] & 8070450532247928831L;
                        return;
                    }
                    return;
                }
                return;
            }
            a3aVar.g(i, h8hVar);
            while (true) {
                h8h h8hVar3 = h8hVar.d;
                if (h8hVar3 == null) {
                    break;
                }
                if (h8hVar3 == this) {
                    h8hVar.d = this.d;
                    this.d = null;
                    return;
                }
                h8hVar = h8hVar3;
            }
        }
        h8h h8hVar4 = i8hVar.b;
        if (h8hVar4 == this) {
            i8hVar.b = h8hVar4.d;
            this.d = null;
            return;
        }
        h8h h8hVar5 = h8hVar4 != null ? h8hVar4.d : null;
        while (true) {
            h8h h8hVar6 = h8hVar4;
            h8hVar4 = h8hVar5;
            if (h8hVar4 == null) {
                return;
            }
            if (h8hVar4 == this) {
                if (h8hVar6 != null) {
                    h8hVar6.d = h8hVar4.d;
                }
                this.d = null;
                return;
            }
            h8hVar5 = h8hVar4.d;
        }
    }
}
