package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class qlk extends vlk {
    public final rn3 b;
    public final rn3 c;
    public final int[] d;
    public final int e;

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    public qlk(rn3 rn3Var, rn3 rn3Var2) {
        this.b = rn3Var;
        this.c = rn3Var2;
        int iJ0 = rn3Var2.j0();
        if (!(iJ0 <= 28)) {
            ds.i("metadata size too large");
            throw null;
        }
        int[] iArr = new int[iJ0];
        this.d = iArr;
        long j = 0;
        int i = 0;
        int i2 = 0;
        while (i < iJ0) {
            rkk rkkVarD = d(i);
            long j2 = rkkVarD.e | j;
            if (j2 == j) {
                int i3 = 0;
                while (true) {
                    if (i3 >= i2) {
                        i3 = -1;
                        break;
                    } else if (rkkVarD.equals(d(iArr[i3] & 31))) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 != -1) {
                    iArr[i3] = rkkVarD.c ? iArr[i3] | (1 << (i + 4)) : i;
                } else {
                    iArr[i2] = i;
                    i2++;
                }
            } else {
                iArr[i2] = i;
                i2++;
            }
            i++;
            j = j2;
        }
        this.e = i2;
    }

    @Override // defpackage.vlk
    public final void a(mlk mlkVar, hlk hlkVar) {
        for (int i = 0; i < this.e; i++) {
            int i2 = this.d[i];
            rkk rkkVarD = d(i2 & 31);
            if (rkkVarD.c) {
                mlkVar.b(rkkVarD, new plk(this, rkkVarD, i2), hlkVar);
            } else {
                rn3 rn3Var = this.b;
                int iJ0 = rn3Var.j0();
                if (i2 >= iJ0) {
                    rn3Var = this.c;
                    i2 -= iJ0;
                }
                mlkVar.a(rkkVarD, rkkVarD.b.cast(rn3Var.n0(i2)), hlkVar);
            }
        }
    }

    @Override // defpackage.vlk
    public final int b() {
        return this.e;
    }

    @Override // defpackage.vlk
    public final Set c() {
        return new oe0(this, (byte) 5);
    }

    public final rkk d(int i) {
        rn3 rn3Var = this.b;
        int iJ0 = rn3Var.j0();
        return i >= iJ0 ? this.c.l0(i - iJ0) : rn3Var.l0(i);
    }
}
