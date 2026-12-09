package defpackage;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* JADX INFO: loaded from: classes.dex */
public final class vu {
    public final w04 a;
    public long b = 9205357640488583168L;
    public final wl4 c;
    public final f4b d;
    public final boolean e;
    public boolean f;
    public long g;
    public long h;
    public final sz3 i;

    public vu(Context context, w04 w04Var, s1b s1bVar) {
        this.a = w04Var;
        wl4 wl4Var = new wl4(context, rn3.Y(-43234558140743680L));
        this.c = wl4Var;
        this.d = new f4b(woi.a, pp6.H);
        this.e = true;
        this.g = 0L;
        this.h = -1L;
        vjg vjgVarA = rjg.a(new uu(this, (byte) 0));
        this.i = Build.VERSION.SDK_INT >= 31 ? new ecg(vjgVarA, this, wl4Var) : new y26(vjgVarA, this, wl4Var, s1bVar);
    }

    public final void a() {
        boolean z;
        wl4 wl4Var = this.c;
        EdgeEffect edgeEffect = wl4Var.d;
        boolean z2 = true;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z = !edgeEffect.isFinished();
        } else {
            z = false;
        }
        EdgeEffect edgeEffect2 = wl4Var.e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z = !edgeEffect2.isFinished() || z;
        }
        EdgeEffect edgeEffect3 = wl4Var.f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z = !edgeEffect3.isFinished() || z;
        }
        EdgeEffect edgeEffect4 = wl4Var.g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            if (edgeEffect4.isFinished() && !z) {
                z2 = false;
            }
            z = z2;
        }
        if (z) {
            d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object b(long j, ut5 ut5Var, la3 la3Var) {
        su suVar;
        float fY;
        float fY2;
        long j2;
        if (la3Var instanceof su) {
            suVar = (su) la3Var;
            int i = suVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                suVar.y = i - Integer.MIN_VALUE;
            } else {
                suVar = new su(this, la3Var);
            }
        } else {
            suVar = new su(this, la3Var);
        }
        Object objP = suVar.w;
        int i2 = suVar.y;
        woi woiVar = woi.a;
        wl4 wl4Var = this.c;
        if (i2 == 0) {
            d26.N(objP);
            boolean zC = ysf.c(this.g);
            Object obj = jc3.q;
            if (zC) {
                Object objA = qxi.a(j);
                suVar.y = 1;
                if (ut5Var.p(objA, suVar) != obj) {
                    return woiVar;
                }
            } else {
                boolean zG = wl4.g(wl4Var.f);
                w04 w04Var = this.a;
                if (!zG || qxi.d(j) >= 0.0f) {
                    fY = (!wl4.g(wl4Var.g) || qxi.d(j) <= 0.0f) ? 0.0f : -hz1.y(wl4Var.d(), -qxi.d(j), Float.intBitsToFloat((int) (this.g >> 32)), w04Var);
                } else {
                    fY = hz1.y(wl4Var.c(), qxi.d(j), Float.intBitsToFloat((int) (this.g >> 32)), w04Var);
                }
                if (!wl4.g(wl4Var.d) || qxi.e(j) >= 0.0f) {
                    fY2 = (!wl4.g(wl4Var.e) || qxi.e(j) <= 0.0f) ? 0.0f : -hz1.y(wl4Var.b(), -qxi.e(j), Float.intBitsToFloat((int) (this.g & 4294967295L)), w04Var);
                } else {
                    fY2 = hz1.y(wl4Var.e(), qxi.e(j), Float.intBitsToFloat((int) (this.g & 4294967295L)), w04Var);
                }
                long jA = qsh.a(fY, fY2);
                if (!qxi.c(jA)) {
                    d();
                }
                long jF = qxi.f(j, jA);
                Object objA2 = qxi.a(jF);
                suVar.v = jF;
                suVar.y = 2;
                objP = ut5Var.p(objA2, suVar);
                if (objP != obj) {
                    j2 = jF;
                }
            }
            return obj;
        }
        if (i2 == 1) {
            d26.N(objP);
            return woiVar;
        }
        if (i2 != 2) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j2 = suVar.v;
        d26.N(objP);
        long jF2 = qxi.f(j2, ((qxi) objP).j());
        this.f = false;
        if (qxi.d(jF2) > 0.0f) {
            hz1.m0(wl4Var.c(), ul8.R(qxi.d(jF2)));
        } else if (qxi.d(jF2) < 0.0f) {
            hz1.m0(wl4Var.d(), -ul8.R(qxi.d(jF2)));
        }
        if (qxi.e(jF2) > 0.0f) {
            hz1.m0(wl4Var.e(), ul8.R(qxi.e(jF2)));
        } else if (qxi.e(jF2) < 0.0f) {
            hz1.m0(wl4Var.b(), -ul8.R(qxi.e(jF2)));
        }
        a();
        return woiVar;
    }

    public final long c() {
        long jW = this.b;
        if ((9223372034707292159L & jW) == 9205357640488583168L) {
            jW = qt.w(this.g);
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jW >> 32)) / Float.intBitsToFloat((int) (this.g >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jW & 4294967295L)) / Float.intBitsToFloat((int) (this.g & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    public final void d() {
        if (this.e) {
            this.d.setValue(woi.a);
        }
    }

    public final boolean e() {
        wl4 wl4Var = this.c;
        EdgeEffect edgeEffect = wl4Var.d;
        if (edgeEffect != null && hz1.e0(edgeEffect) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect2 = wl4Var.e;
        if (edgeEffect2 != null && hz1.e0(edgeEffect2) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect3 = wl4Var.f;
        if (edgeEffect3 != null && hz1.e0(edgeEffect3) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect4 = wl4Var.g;
        return (edgeEffect4 == null || hz1.e0(edgeEffect4) == 0.0f) ? false : true;
    }

    public final float f(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c() >> 32));
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g & 4294967295L));
        EdgeEffect edgeEffectB = this.c.b();
        return hz1.e0(edgeEffectB) == 0.0f ? Float.intBitsToFloat((int) (this.g & 4294967295L)) * (-hz1.n0(edgeEffectB, -fIntBitsToFloat2, 1.0f - fIntBitsToFloat)) : Float.intBitsToFloat(i);
    }

    public final float g(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c() & 4294967295L));
        int i = (int) (j >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g >> 32));
        EdgeEffect edgeEffectC = this.c.c();
        return hz1.e0(edgeEffectC) == 0.0f ? Float.intBitsToFloat((int) (this.g >> 32)) * hz1.n0(edgeEffectC, fIntBitsToFloat2, 1.0f - fIntBitsToFloat) : Float.intBitsToFloat(i);
    }

    public final float h(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c() & 4294967295L));
        int i = (int) (j >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g >> 32));
        EdgeEffect edgeEffectD = this.c.d();
        return hz1.e0(edgeEffectD) == 0.0f ? Float.intBitsToFloat((int) (this.g >> 32)) * (-hz1.n0(edgeEffectD, -fIntBitsToFloat2, fIntBitsToFloat)) : Float.intBitsToFloat(i);
    }

    public final float i(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (c() >> 32));
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i) / Float.intBitsToFloat((int) (this.g & 4294967295L));
        EdgeEffect edgeEffectE = this.c.e();
        return hz1.e0(edgeEffectE) == 0.0f ? Float.intBitsToFloat((int) (this.g & 4294967295L)) * hz1.n0(edgeEffectE, fIntBitsToFloat2, fIntBitsToFloat) : Float.intBitsToFloat(i);
    }

    public final void j(long j) {
        boolean zA = ysf.a(this.g, 0L);
        boolean zA2 = ysf.a(j, this.g);
        this.g = j;
        if (!zA2) {
            long jR = (((long) ul8.R(Float.intBitsToFloat((int) (j >> 32)))) << 32) | (((long) ul8.R(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L);
            wl4 wl4Var = this.c;
            wl4Var.c = jR;
            EdgeEffect edgeEffect = wl4Var.d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (jR >> 32), (int) (jR & 4294967295L));
            }
            EdgeEffect edgeEffect2 = wl4Var.e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (jR >> 32), (int) (jR & 4294967295L));
            }
            EdgeEffect edgeEffect3 = wl4Var.f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (jR & 4294967295L), (int) (jR >> 32));
            }
            EdgeEffect edgeEffect4 = wl4Var.g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (jR & 4294967295L), (int) (jR >> 32));
            }
            EdgeEffect edgeEffect5 = wl4Var.h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (jR >> 32), (int) (jR & 4294967295L));
            }
            EdgeEffect edgeEffect6 = wl4Var.i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (jR >> 32), (int) (jR & 4294967295L));
            }
            EdgeEffect edgeEffect7 = wl4Var.j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (jR & 4294967295L), (int) (jR >> 32));
            }
            EdgeEffect edgeEffect8 = wl4Var.k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (4294967295L & jR), (int) (jR >> 32));
            }
        }
        if (zA || zA2) {
            return;
        }
        a();
    }
}
