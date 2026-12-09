package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class y06 implements gt5 {
    public final /* synthetic */ boolean q;
    public final /* synthetic */ pe8 t;
    public final /* synthetic */ z06 u;
    public final /* synthetic */ j1d v;

    public y06(boolean z, pe8 pe8Var, z06 z06Var, j1d j1dVar) {
        this.q = z;
        this.t = pe8Var;
        this.u = z06Var;
        this.v = j1dVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) throws Throwable {
        Object acdVar;
        boolean z;
        pe8 pe8Var;
        ph4 ph4Var = (ph4) obj;
        ph4Var.getClass();
        yo1 yo1Var = null;
        if (this.q && (pe8Var = this.t) != null) {
            z06 z06Var = this.u;
            z06Var.getClass();
            b16 b16Var = (b16) pe8Var.t;
            jy5 jy5Var = z06Var.a;
            wid.c(b16Var, jy5Var.a, jy5Var.b, jy5Var.c, z06Var.h, z06Var.e, z06Var.f);
            b16Var.d(z06Var.b, "specularIntensity");
            b16Var.e("edgeShadow", z06Var.c);
            b16Var.d(z06Var.d, "specularExponent");
            long j = z06Var.g;
            b16Var.c("lightPosition", Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
            yo1Var = (yo1) pe8Var.q;
        }
        yo1 yo1Var2 = yo1Var;
        woi woiVar = woi.a;
        boolean z2 = false;
        if (yo1Var2 != null) {
            if (gs.c(ph4Var.E0().H()).isHardwareAccelerated()) {
                try {
                    ph4.U0(ph4Var, yo1Var2, 0L, 0L, 0.0f, null, 0, 126);
                    acdVar = woiVar;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                Throwable thA = dcd.a(acdVar);
                if (thA != null && !(thA instanceof RuntimeException)) {
                    throw thA;
                }
                z = !(acdVar instanceof acd);
            } else {
                z = false;
            }
            if (z) {
                z2 = true;
            }
        }
        this.v.q = z2;
        if (!z2) {
            ph4.H0(ph4Var, -72057594037927936L, 0L, 0L, 0.0f, null, 0, 126);
        }
        return woiVar;
    }
}
