package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class kli extends wqb {
    public long[] a = new long[10];
    public int b = 0;

    @Override // defpackage.wqb
    public final Object a() {
        return new jli(Arrays.copyOf(this.a, this.b));
    }

    @Override // defpackage.wqb
    public final void b(int i) {
        long[] jArr = this.a;
        if (jArr.length < i) {
            int length = jArr.length << 1;
            if (i < length) {
                i = length;
            }
            this.a = Arrays.copyOf(jArr, i);
        }
    }

    @Override // defpackage.wqb
    public final int d() {
        return this.b;
    }

    public final void e(long j) {
        b(d() + 1);
        long[] jArr = this.a;
        int i = this.b;
        this.b = i + 1;
        jArr[i] = j;
    }
}
