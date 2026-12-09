package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class tli extends wqb {
    public short[] a = new short[10];
    public int b = 0;

    @Override // defpackage.wqb
    public final Object a() {
        return new sli(Arrays.copyOf(this.a, this.b));
    }

    @Override // defpackage.wqb
    public final void b(int i) {
        short[] sArr = this.a;
        if (sArr.length < i) {
            int length = sArr.length << 1;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(sArr, i);
        }
    }

    @Override // defpackage.wqb
    public final int d() {
        return this.b;
    }

    public final void e(short s) {
        b(d() + 1);
        short[] sArr = this.a;
        int i = this.b;
        this.b = i + 1;
        sArr[i] = s;
    }
}
