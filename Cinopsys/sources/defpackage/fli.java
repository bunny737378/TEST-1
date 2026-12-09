package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class fli extends wqb {
    public int[] a = new int[10];
    public int b = 0;

    @Override // defpackage.wqb
    public final Object a() {
        return new eli(Arrays.copyOf(this.a, this.b));
    }

    @Override // defpackage.wqb
    public final void b(int i) {
        int[] iArr = this.a;
        if (iArr.length < i) {
            int length = iArr.length << 1;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(iArr, i);
        }
    }

    @Override // defpackage.wqb
    public final int d() {
        return this.b;
    }

    public final void e(int i) {
        b(d() + 1);
        int[] iArr = this.a;
        int i2 = this.b;
        this.b = i2 + 1;
        iArr[i2] = i;
    }
}
