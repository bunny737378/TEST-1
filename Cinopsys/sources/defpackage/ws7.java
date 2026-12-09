package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ws7 extends pzi {
    public final a3a b;

    public ws7() {
        a3a a3aVar = q47.a;
        this.b = new a3a();
    }

    @Override // defpackage.pzi
    public final void d() {
        a3a a3aVar = this.b;
        int[] iArr = a3aVar.b;
        Object[] objArr = a3aVar.c;
        long[] jArr = a3aVar.a;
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
                        int i4 = (i << 3) + i3;
                        int i5 = iArr[i4];
                        p3a p3aVar = (p3a) objArr[i4];
                        Object[] objArr2 = p3aVar.a;
                        int i6 = p3aVar.b;
                        for (int i7 = 0; i7 < i6; i7++) {
                            vs7 vs7Var = (vs7) objArr2[i7];
                            hy1 hy1Var = vs7Var.d;
                            if (hy1Var != null) {
                                hy1Var.cancel();
                            }
                            vs7Var.d = null;
                            ui8 ui8Var = (ui8) vs7Var.a.q;
                            ui8Var.t = true;
                            ui8Var.q = false;
                            ui8Var.a();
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
}
