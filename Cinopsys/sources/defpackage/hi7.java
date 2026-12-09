package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class hi7 implements xdg, ab9 {
    public final /* synthetic */ ki7 q;
    public final /* synthetic */ pi7 t;

    public hi7(pi7 pi7Var) {
        this.t = pi7Var;
        this.q = pi7Var.z;
    }

    @Override // defpackage.ab9
    public final xa9 B(int i, int i2, xs xsVar, m0 m0Var, p0 p0Var) {
        return this.q.B(i, i2, xsVar, m0Var, p0Var);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:25:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ba  */
    @Override // defpackage.xdg
    public final List J(ut5 ut5Var, Object obj) {
        ci7 ci7Var;
        ii7 ii7Var;
        pi7 pi7Var = this.t;
        ci7 ci7Var2 = pi7Var.q;
        y3a y3aVar = pi7Var.y;
        ci7 ci7Var3 = (ci7) y3aVar.g(obj);
        if (ci7Var3 != null && ((g4a) ci7Var2.p()).q.k(ci7Var3) < pi7Var.v) {
            return ci7Var3.n();
        }
        y3a y3aVar2 = pi7Var.D;
        y3a y3aVar3 = pi7Var.B;
        h4a h4aVar = pi7Var.E;
        if (h4aVar.u < pi7Var.w) {
            j17.a("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
        }
        ci7 ci7Var4 = (ci7) y3aVar.g(obj);
        int i = h4aVar.u;
        int i2 = pi7Var.w;
        if (i == i2) {
            h4aVar.b(obj);
        } else {
            Object[] objArr = h4aVar.q;
            Object obj2 = objArr[i2];
            objArr[i2] = obj;
        }
        pi7Var.w++;
        if (y3aVar3.b(obj)) {
            ci7Var = (ci7) y3aVar3.g(obj);
            if (ci7Var != null) {
                ii7Var = (ii7) pi7Var.x.g(ci7Var);
            } else {
                ii7Var = null;
            }
            if (ii7Var != null && ii7Var.d) {
                pi7Var.n(ci7Var, obj, false, ut5Var);
            }
            if ((ii7Var != null ? ii7Var.f : null) != null) {
                pi7Var.a(ii7Var, true);
            }
        } else if (ci7Var4 == null) {
            pi7Var.l(obj, ut5Var, false);
            y3aVar2.m(obj, pi7Var.e(obj));
        } else {
            pi7Var.k(((g4a) ci7Var2.p()).q.k(ci7Var4), ((g4a) ci7Var2.p()).q.u);
            pi7Var.G++;
            y3aVar.k(obj);
            y3aVar3.m(obj, ci7Var4);
            y3aVar2.m(obj, pi7Var.e(obj));
            if (ci7Var2.J()) {
                pi7Var.h();
            }
            ci7Var = (ci7) y3aVar3.g(obj);
            if (ci7Var != null) {
                ii7Var = (ii7) pi7Var.x.g(ci7Var);
            } else {
                ii7Var = null;
            }
            if (ii7Var != null) {
                pi7Var.n(ci7Var, obj, false, ut5Var);
            }
            if ((ii7Var != null ? ii7Var.f : null) != null) {
                pi7Var.a(ii7Var, true);
            }
        }
        ci7 ci7Var5 = (ci7) y3aVar3.g(obj);
        if (ci7Var5 == null) {
            return mp4.q;
        }
        List listA0 = ci7Var5.Z.p.A0();
        g4a g4aVar = (g4a) listA0;
        int i3 = g4aVar.q.u;
        for (int i4 = 0; i4 < i3; i4++) {
            ((va9) g4aVar.get(i4)).x.b = true;
        }
        return listA0;
    }

    @Override // defpackage.w04
    public final float N(long j) {
        return this.q.N(j);
    }

    @Override // defpackage.w04
    public final int N0(float f) {
        return this.q.N0(f);
    }

    @Override // defpackage.w04
    public final long T0(long j) {
        return this.q.T0(j);
    }

    @Override // defpackage.w04
    public final float W0(long j) {
        return this.q.W0(j);
    }

    @Override // defpackage.ab9
    public final xa9 X(int i, int i2, Map map, p60 p60Var, gt5 gt5Var) {
        return this.q.X(i, i2, map, p60Var, gt5Var);
    }

    @Override // defpackage.w04
    public final long Z(int i) {
        return this.q.Z(i);
    }

    @Override // defpackage.ab9
    public final xa9 a0(int i, int i2, Map map, gt5 gt5Var) {
        return this.q.X(i, i2, map, null, gt5Var);
    }

    @Override // defpackage.w04
    public final float b() {
        return this.q.t;
    }

    @Override // defpackage.w04
    public final long b0(float f) {
        return this.q.b0(f);
    }

    @Override // defpackage.w67
    public final eh7 getLayoutDirection() {
        return this.q.q;
    }

    @Override // defpackage.w04
    public final float h0(int i) {
        return this.q.h0(i);
    }

    @Override // defpackage.w04
    public final float k0(float f) {
        return this.q.k0(f);
    }

    @Override // defpackage.w04
    public final float r0() {
        return this.q.u;
    }

    @Override // defpackage.w67
    public final boolean u0() {
        return this.q.u0();
    }

    @Override // defpackage.w04
    public final long y(float f) {
        return this.q.y(f);
    }

    @Override // defpackage.w04
    public final float y0(float f) {
        return this.q.b() * f;
    }

    @Override // defpackage.w04
    public final long z(long j) {
        return this.q.z(j);
    }
}
