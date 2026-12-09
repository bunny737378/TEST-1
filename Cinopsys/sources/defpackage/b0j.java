package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class b0j extends pzi {
    public final y3a b;

    public b0j() {
        long[] jArr = cod.a;
        this.b = new y3a();
    }

    @Override // defpackage.pzi
    public final void d() {
        y3a y3aVarF = qsh.f(this.b);
        Object[] objArr = y3aVarF.c;
        long[] jArr = y3aVarF.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        a0j a0jVar = (a0j) objArr[(i << 3) + i3];
                        a0jVar.d = true;
                        if (a0jVar.c <= 0) {
                            e(a0jVar.a);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void e(Object obj) {
        a0j a0jVar = (a0j) this.b.k(obj);
        if (a0jVar != null) {
            a0jVar.b.a();
        }
    }
}
