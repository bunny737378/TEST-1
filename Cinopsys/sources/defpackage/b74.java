package defpackage;

import java.nio.ByteBuffer;
import java.security.DigestException;
import java.security.InvalidParameterException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.ShortBufferException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b74 extends MessageDigest implements Cloneable {
    public final int q;
    public final byte[] t;
    public int u;

    public b74(String str, int i) {
        super(str);
        if (xcg.X0(str)) {
            throw new InvalidParameterException("algorithm cannot be blank");
        }
        if (i < 0) {
            throw new InvalidParameterException("digestLength cannot be negative");
        }
        this.t = new byte[64];
        this.q = i;
        this.u = 0;
    }

    public abstract void a(int i, byte[] bArr);

    public abstract Object b();

    public abstract void c(byte[] bArr, int i, byte[] bArr2, int i2);

    @Override // java.security.MessageDigest, java.security.MessageDigestSpi
    public final Object clone() {
        return b();
    }

    public abstract byte[] d(int i, byte[] bArr);

    @Override // java.security.MessageDigest
    public final int digest(byte[] bArr, int i, int i2) throws DigestException {
        if (bArr == null) {
            ds.i("buf cannot be null");
            return 0;
        }
        if (bArr.length - i < i2) {
            StringBuilder sb = new StringBuilder("Too Short. size[");
            lra.B(sb, bArr.length, "] - offset[", i, "] < len[");
            ds.i(cg5.o(sb, i2, ']'));
            return 0;
        }
        if (i < 0) {
            throw new DigestException(tb2.k(i, "offset[", "] < 0"));
        }
        if (i2 < 0) {
            throw new DigestException(tb2.k(i2, "len[", "] < 0"));
        }
        if (i <= bArr.length - i2) {
            return engineDigest(bArr, i, i2);
        }
        StringBuilder sbT = lra.t(i, "offset[", "] > size[");
        sbT.append(bArr.length);
        sbT.append("] - len[");
        sbT.append(i2);
        sbT.append(']');
        throw new DigestException(sbT.toString());
    }

    public abstract void e();

    @Override // java.security.MessageDigestSpi
    public final int engineDigest(byte[] bArr, int i, int i2) throws DigestException, ShortBufferException {
        bArr.getClass();
        int i3 = this.q;
        if (i2 < i3) {
            throw new DigestException("partial digests not returned. len[" + i2 + "] < digestLength[" + i3 + ']');
        }
        if (bArr.length - i < i3) {
            throw new DigestException("insufficient space in the output buffer to store the digest.");
        }
        int i4 = this.u;
        if (bArr.length - i < i3) {
            StringBuilder sb = new StringBuilder("Too Short. size[");
            lra.B(sb, bArr.length, "] - offset[", i, "] < len[");
            throw new ShortBufferException(cg5.o(sb, i3, ']'));
        }
        if (i < 0) {
            ds.l(tb2.k(i, "offset[", "] < 0"));
            return 0;
        }
        if (i3 < 0) {
            ds.l(tb2.k(i3, "len[", "] < 0"));
            return 0;
        }
        if (i > bArr.length - i3) {
            StringBuilder sbT = lra.t(i, "offset[", "] > size[");
            sbT.append(bArr.length);
            sbT.append("] - len[");
            sbT.append(i3);
            sbT.append(']');
            throw new IndexOutOfBoundsException(sbT.toString());
        }
        byte[] bArr2 = this.t;
        ze0.J0(bArr2, i4, 4);
        c(bArr, i, bArr2, i4);
        ze0.J0(bArr2, 0, 6);
        this.u = 0;
        e();
        return i3;
    }

    @Override // java.security.MessageDigestSpi
    public final int engineGetDigestLength() {
        return this.q;
    }

    @Override // java.security.MessageDigestSpi
    public final void engineReset() {
        reset();
    }

    @Override // java.security.MessageDigestSpi
    public final void engineUpdate(byte b) {
        int i = this.u;
        int i2 = i + 1;
        this.u = i2;
        byte[] bArr = this.t;
        bArr[i] = b;
        if (i2 == bArr.length) {
            a(0, bArr);
            this.u = 0;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof b74) && e77.i(((b74) obj).t, this.t);
    }

    public final void f(byte[] bArr, int i, int i2) {
        int i3 = this.u;
        byte[] bArr2 = this.t;
        int length = bArr2.length;
        int i4 = i + i2;
        if (i3 > 0) {
            int i5 = i2 + i3;
            if (i5 < length) {
                ze0.x0(i3, i, i4, bArr, bArr2);
                this.u = i5;
                return;
            } else {
                int i6 = (length - i3) + i;
                ze0.x0(i3, i, i6, bArr, bArr2);
                a(0, bArr2);
                i = i6;
                i3 = 0;
            }
        }
        while (i < i4) {
            int i7 = i + length;
            if (i7 > i4) {
                ze0.x0(0, i, i4, bArr, bArr2);
                i3 = i4 - i;
                break;
            } else {
                a(i, bArr);
                i = i7;
            }
        }
        this.u = i3;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.t);
    }

    @Override // java.security.MessageDigest
    public final void reset() {
        ze0.J0(this.t, 0, 6);
        this.u = 0;
        e();
    }

    @Override // java.security.MessageDigest
    public final String toString() {
        StringBuilder sb = new StringBuilder("Digest[");
        String algorithm = getAlgorithm();
        algorithm.getClass();
        sb.append(algorithm);
        sb.append("]@");
        sb.append(Arrays.hashCode(this.t));
        return sb.toString();
    }

    @Override // java.security.MessageDigest
    public final void update(byte[] bArr, int i, int i2) {
        bArr.getClass();
        if (bArr.length - i < i2) {
            StringBuilder sb = new StringBuilder("Too Short. size[");
            lra.B(sb, bArr.length, "] - offset[", i, "] < len[");
            ds.i(cg5.o(sb, i2, ']'));
        } else {
            if (i < 0) {
                ds.l(tb2.k(i, "offset[", "] < 0"));
                return;
            }
            if (i2 < 0) {
                ds.l(tb2.k(i2, "len[", "] < 0"));
                return;
            }
            if (i <= bArr.length - i2) {
                f(bArr, i, i2);
                return;
            }
            StringBuilder sbT = lra.t(i, "offset[", "] > size[");
            sbT.append(bArr.length);
            sbT.append("] - len[");
            sbT.append(i2);
            sbT.append(']');
            throw new IndexOutOfBoundsException(sbT.toString());
        }
    }

    @Override // java.security.MessageDigestSpi
    public final void engineUpdate(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        super.engineUpdate(byteBuffer);
    }

    @Override // java.security.MessageDigestSpi
    public final void engineUpdate(byte[] bArr, int i, int i2) {
        bArr.getClass();
        update(bArr, i, i2);
    }

    public b74(b74 b74Var) {
        super(b74Var.getAlgorithm());
        this.q = b74Var.q;
        byte[] bArr = b74Var.t;
        this.t = Arrays.copyOf(bArr, bArr.length);
        this.u = b74Var.u;
    }

    @Override // java.security.MessageDigest
    public final void update(byte b) {
        int i = this.u;
        int i2 = i + 1;
        this.u = i2;
        byte[] bArr = this.t;
        bArr[i] = b;
        if (i2 == bArr.length) {
            a(0, bArr);
            this.u = 0;
        }
    }

    @Override // java.security.MessageDigest
    public final void update(byte[] bArr) {
        bArr.getClass();
        f(bArr, 0, bArr.length);
    }

    @Override // java.security.MessageDigest
    public final byte[] digest(byte[] bArr) {
        bArr.getClass();
        f(bArr, 0, bArr.length);
        int i = this.u;
        byte[] bArr2 = this.t;
        ze0.J0(bArr2, i, 4);
        byte[] bArrD = d(i, bArr2);
        ze0.J0(bArr2, 0, 6);
        this.u = 0;
        e();
        return bArrD;
    }

    @Override // java.security.MessageDigest
    public final byte[] digest() {
        int i = this.u;
        byte[] bArr = this.t;
        ze0.J0(bArr, i, 4);
        byte[] bArrD = d(i, bArr);
        ze0.J0(bArr, 0, 6);
        this.u = 0;
        e();
        return bArrD;
    }

    @Override // java.security.MessageDigestSpi
    public final byte[] engineDigest() {
        return digest();
    }
}
