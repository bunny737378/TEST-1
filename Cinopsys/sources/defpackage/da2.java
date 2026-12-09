package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class da2 implements de0 {
    public final float q;
    public final float t;
    public final float u;

    public da2(float f) {
        this.q = f;
        this.t = f;
        this.u = (f + f) / 2.0f;
    }

    @Override // defpackage.de0, defpackage.ge0
    public final float a() {
        return this.u;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002d  */
    @Override // defpackage.de0
    public final void e(w04 w04Var, int i, int[] iArr, eh7 eh7Var, int[] iArr2) {
        int i2;
        if (iArr.length != 0) {
            int iN0 = w04Var.N0(this.q);
            int iN1 = w04Var.N0(this.t);
            int length = iArr.length;
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                int i5 = iArr[i3];
                int i6 = i4 + 1;
                if (i4 == 0) {
                    i2 = 0;
                } else if (i4 == 1) {
                    int i7 = iArr[0];
                    i2 = i7 + (i7 > 0 ? iN0 : iN1);
                } else if (i4 == 2) {
                    i2 = i - i5;
                } else {
                    i2 = 0;
                }
                if (eh7Var != eh7.q) {
                    i2 = (i - i2) - i5;
                }
                iArr2[i4] = i2;
                i3++;
                i4 = i6;
            }
        }
    }
}
