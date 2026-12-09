package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class eq4 extends gq4 {
    public static final eq4 j = new eq4();

    public final boolean equals(Object obj) {
        return obj instanceof eq4;
    }

    public final int hashCode() {
        return r1d.a(eq4.class).hashCode() + 527;
    }

    public final void o0(byte[] bArr, int i, int i2) {
        bArr.getClass();
        bArr[i2] = (byte) (i >>> 24);
        bArr[i2 + 1] = (byte) (i >>> 16);
        bArr[i2 + 2] = (byte) (i >>> 8);
        bArr[i2 + 3] = (byte) i;
    }
}
