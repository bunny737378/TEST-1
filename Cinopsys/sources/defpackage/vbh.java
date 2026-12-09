package defpackage;

import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class vbh {
    public final long a;
    public final boolean b;
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();

    public vbh(long j, boolean z) {
        this.a = j;
        this.b = z;
    }

    public final long a(float f, long j) {
        Long lValueOf = Long.valueOf(c(f, j));
        HashMap map = this.c;
        Object wl2Var = map.get(lValueOf);
        if (wl2Var == null) {
            long jG = j != 0 ? j << 32 : this.a;
            if (this.b) {
                jG = rn3.G(jG, -4294967296L, zsk.u(ul8.R(f * 8.0f), 0, 8) / 8.0f);
            }
            wl2Var = new wl2(jG);
            map.put(lValueOf, wl2Var);
        }
        return ((wl2) wl2Var).a;
    }

    public final dm2 b(float f, long j) {
        Long lValueOf = Long.valueOf(c(f, j));
        HashMap map = this.d;
        Object yi1Var = map.get(lValueOf);
        if (yi1Var == null) {
            yi1Var = new yi1(5, a(f, j));
            map.put(lValueOf, yi1Var);
        }
        return (dm2) yi1Var;
    }

    public final long c(float f, long j) {
        return (((long) (this.b ? zsk.u(ul8.R(f * 8.0f), 0, 8) : 0)) << 32) | (j & 4294967295L);
    }
}
