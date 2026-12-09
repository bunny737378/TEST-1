package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class fq4 extends gq4 {
    public static final fq4 j = new fq4();

    public final boolean equals(Object obj) {
        return obj instanceof fq4;
    }

    public final int hashCode() {
        return r1d.a(fq4.class).hashCode() + 527;
    }

    public final void o0(byte[] bArr, int i, int i2) {
        bArr.getClass();
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >>> 8);
        bArr[i2 + 2] = (byte) (i >>> 16);
        bArr[i2 + 3] = (byte) (i >>> 24);
    }
}
