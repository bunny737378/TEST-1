package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ya7 {
    public final kn4 a;
    public boolean b;

    public ya7(i9e i9eVar) {
        i9eVar.getClass();
        this.a = new kn4(i9eVar, new hi1(2, this, ya7.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0, (byte) 4));
    }

    public final void a(int i) {
        kn4 kn4Var = this.a;
        if (i < 64) {
            kn4Var.q |= 1 << i;
            return;
        }
        int i2 = (i >>> 6) - 1;
        long[] jArr = (long[]) kn4Var.v;
        jArr[i2] = jArr[i2] | (1 << (i & 63));
    }

    public final int b() {
        int iNumberOfTrailingZeros;
        kn4 kn4Var = this.a;
        hi1 hi1Var = (hi1) kn4Var.u;
        i9e i9eVar = (i9e) kn4Var.t;
        int iF = i9eVar.f();
        do {
            long j = kn4Var.q;
            if (j == -1) {
                if (iF <= 64) {
                    return -1;
                }
                long[] jArr = (long[]) kn4Var.v;
                int length = jArr.length;
                int i = 0;
                while (i < length) {
                    int i2 = i + 1;
                    int i3 = i2 << 6;
                    long j2 = jArr[i];
                    while (j2 != -1) {
                        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j2);
                        j2 |= 1 << iNumberOfTrailingZeros2;
                        int i4 = iNumberOfTrailingZeros2 + i3;
                        if (((Boolean) hi1Var.p(i9eVar, Integer.valueOf(i4))).booleanValue()) {
                            jArr[i] = j2;
                            return i4;
                        }
                    }
                    jArr[i] = j2;
                    i = i2;
                }
                return -1;
            }
            iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j);
            kn4Var.q |= 1 << iNumberOfTrailingZeros;
        } while (!((Boolean) hi1Var.p(i9eVar, Integer.valueOf(iNumberOfTrailingZeros))).booleanValue());
        return iNumberOfTrailingZeros;
    }
}
