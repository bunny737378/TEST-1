package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class wt1 implements Comparable {
    public static final wt1 u = new wt1(new byte[0]);
    public static final char[] v = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public final byte[] q;
    public int t;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public wt1(byte[] bArr, int i, int i2) {
        this(ze0.E0(bArr, i, i2));
        bArr.getClass();
    }

    public final byte a(int i) {
        byte[] bArr = this.q;
        if (i >= 0 && i < bArr.length) {
            return bArr[i];
        }
        ds.l(cg5.o(lra.t(i, "index (", ") is out of byte string bounds: [0.."), bArr.length, ')'));
        return (byte) 0;
    }

    public final int b() {
        return this.q.length;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        wt1 wt1Var = (wt1) obj;
        wt1Var.getClass();
        byte[] bArr = wt1Var.q;
        if (wt1Var == this) {
            return 0;
        }
        byte[] bArr2 = this.q;
        int iMin = Math.min(bArr2.length, bArr.length);
        for (int i = 0; i < iMin; i++) {
            int iS = e77.s(bArr2[i] & 255, bArr[i] & 255);
            if (iS != 0) {
                return iS;
            }
        }
        return e77.s(bArr2.length, bArr.length);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || wt1.class != obj.getClass()) {
            return false;
        }
        wt1 wt1Var = (wt1) obj;
        byte[] bArr = wt1Var.q;
        int length = bArr.length;
        byte[] bArr2 = this.q;
        if (length != bArr2.length) {
            return false;
        }
        int i2 = wt1Var.t;
        if (i2 == 0 || (i = this.t) == 0 || i2 == i) {
            return Arrays.equals(bArr2, bArr);
        }
        return false;
    }

    public final int hashCode() {
        int i = this.t;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.q);
        this.t = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        byte[] bArr = this.q;
        if (bArr.length == 0) {
            return "ByteString(size=0)";
        }
        String strValueOf = String.valueOf(bArr.length);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 22 + (bArr.length << 1));
        sb.append("ByteString(size=");
        sb.append(strValueOf);
        sb.append(" hex=");
        for (byte b : bArr) {
            char[] cArr = v;
            sb.append(cArr[(b >>> 4) & 15]);
            sb.append(cArr[b & 15]);
        }
        sb.append(')');
        return sb.toString();
    }

    public wt1(byte[] bArr) {
        this.q = bArr;
    }
}
