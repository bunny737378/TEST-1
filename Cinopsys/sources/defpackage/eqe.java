package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class eqe implements vg8 {
    public final /* synthetic */ vg8 q;
    public final hc3 t;
    public int v;
    public dh7 w;
    public dh7 x;
    public final f4b u = tl8.B(Boolean.FALSE);
    public final c4b y = new c4b(0);
    public final p3a z = new p3a();
    public final y3a A = new y3a();
    public int B = -1;

    public eqe(vg8 vg8Var, hc3 hc3Var) {
        this.q = vg8Var;
        this.t = hc3Var;
    }

    @Override // defpackage.vg8
    public final long a(dh7 dh7Var, dh7 dh7Var2, boolean z) {
        return this.q.a(dh7Var, dh7Var2, z);
    }

    public final boolean b() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    @Override // defpackage.vg8
    public final dh7 c(dh7 dh7Var) {
        return this.q.c(dh7Var);
    }

    @Override // defpackage.vg8
    public final dh7 d(kib kibVar) {
        return this.q.d(kibVar);
    }

    public final void f(boolean z) {
        int i;
        int i2 = this.v;
        if (z) {
            i = i2 + 1;
            this.v = i;
        } else {
            i = i2 - 1;
            if (i < 0) {
                i = 0;
            }
            this.v = i;
        }
        boolean z2 = i > 0;
        if (z2 == b()) {
            return;
        }
        this.u.setValue(Boolean.valueOf(z2));
        if (z2) {
            return;
        }
        y3a y3aVar = this.A;
        Object[] objArr = y3aVar.c;
        long[] jArr = y3aVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j = jArr[i3];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j) < 128) {
                        ((loe) objArr[(i3 << 3) + i5]).c();
                    }
                    j >>= 8;
                }
                if (i4 != 8) {
                    return;
                }
            }
            if (i3 == length) {
                return;
            } else {
                i3++;
            }
        }
    }
}
