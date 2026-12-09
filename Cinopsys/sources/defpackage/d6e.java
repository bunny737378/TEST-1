package defpackage;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes3.dex */
public final class d6e extends xt1 {
    public final transient byte[][] w;
    public final transient int[] x;

    public d6e(byte[][] bArr, int[] iArr) {
        super(xt1.v.q);
        this.w = bArr;
        this.x = iArr;
    }

    @Override // defpackage.xt1
    public final String a() {
        return u().a();
    }

    @Override // defpackage.xt1
    public final xt1 c(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.w;
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.x;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            messageDigest.update(bArr[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return new xt1(bArrDigest);
    }

    @Override // defpackage.xt1
    public final int d() {
        return this.x[this.w.length - 1];
    }

    @Override // defpackage.xt1
    public final String e() {
        return u().e();
    }

    @Override // defpackage.xt1
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xt1) {
            xt1 xt1Var = (xt1) obj;
            if (xt1Var.d() == d() && l(0, xt1Var, d())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.xt1
    public final int f(int i, byte[] bArr) {
        bArr.getClass();
        return u().f(i, bArr);
    }

    @Override // defpackage.xt1
    public final byte[] h() {
        return r();
    }

    @Override // defpackage.xt1
    public final int hashCode() {
        int i = this.t;
        if (i != 0) {
            return i;
        }
        byte[][] bArr = this.w;
        int length = bArr.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.x;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            byte[] bArr2 = bArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr2[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.t = i3;
        return i3;
    }

    @Override // defpackage.xt1
    public final byte i(int i) {
        byte[][] bArr = this.w;
        int length = bArr.length - 1;
        int[] iArr = this.x;
        ayc.n(iArr[length], i, 1L);
        int iF0 = u6e.f0(this, i);
        return bArr[iF0][(i - (iF0 == 0 ? 0 : iArr[iF0 - 1])) + iArr[bArr.length + iF0]];
    }

    @Override // defpackage.xt1
    public final int j(int i, byte[] bArr) {
        bArr.getClass();
        return u().j(i, bArr);
    }

    @Override // defpackage.xt1
    public final boolean l(int i, xt1 xt1Var, int i2) {
        xt1Var.getClass();
        if (i >= 0 && i <= d() - i2) {
            int i3 = i2 + i;
            int iF0 = u6e.f0(this, i);
            int i4 = 0;
            while (i < i3) {
                int[] iArr = this.x;
                int i5 = iF0 == 0 ? 0 : iArr[iF0 - 1];
                int i6 = iArr[iF0] - i5;
                byte[][] bArr = this.w;
                int i7 = iArr[bArr.length + iF0];
                int iMin = Math.min(i3, i6 + i5) - i;
                if (xt1Var.m(i4, bArr[iF0], (i - i5) + i7, iMin)) {
                    i4 += iMin;
                    i += iMin;
                    iF0++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.xt1
    public final boolean m(int i, byte[] bArr, int i2, int i3) {
        bArr.getClass();
        if (i >= 0 && i <= d() - i3 && i2 >= 0 && i2 <= bArr.length - i3) {
            int i4 = i3 + i;
            int iF0 = u6e.f0(this, i);
            while (i < i4) {
                int[] iArr = this.x;
                int i5 = iF0 == 0 ? 0 : iArr[iF0 - 1];
                int i6 = iArr[iF0] - i5;
                byte[][] bArr2 = this.w;
                int i7 = iArr[bArr2.length + iF0];
                int iMin = Math.min(i4, i6 + i5) - i;
                if (ayc.l((i - i5) + i7, i2, iMin, bArr2[iF0], bArr)) {
                    i2 += iMin;
                    i += iMin;
                    iF0++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.xt1
    public final String n(Charset charset) {
        charset.getClass();
        return u().n(charset);
    }

    @Override // defpackage.xt1
    public final xt1 o(int i, int i2) {
        if (i < 0) {
            ds.g(tb2.k(i, "beginIndex=", " < 0"));
            return null;
        }
        if (i2 > d()) {
            StringBuilder sbT = lra.t(i2, "endIndex=", " > length(");
            sbT.append(d());
            sbT.append(')');
            throw new IllegalArgumentException(sbT.toString().toString());
        }
        int i3 = i2 - i;
        if (i3 < 0) {
            ds.g(bjb.i(i2, i, "endIndex=", " < beginIndex="));
            return null;
        }
        if (i == 0 && i2 == d()) {
            return this;
        }
        if (i == i2) {
            return xt1.v;
        }
        int iF0 = u6e.f0(this, i);
        int iF1 = u6e.f0(this, i2 - 1);
        byte[][] bArr = this.w;
        byte[][] bArr2 = (byte[][]) ze0.F0(bArr, iF0, iF1 + 1);
        int[] iArr = new int[bArr2.length << 1];
        int[] iArr2 = this.x;
        if (iF0 <= iF1) {
            int i4 = iF0;
            int i5 = 0;
            while (true) {
                iArr[i5] = Math.min(iArr2[i4] - i, i3);
                int i6 = i5 + 1;
                iArr[i5 + bArr2.length] = iArr2[bArr.length + i4];
                if (i4 == iF1) {
                    break;
                }
                i4++;
                i5 = i6;
            }
        }
        int i7 = iF0 != 0 ? iArr2[iF0 - 1] : 0;
        int length = bArr2.length;
        iArr[length] = (i - i7) + iArr[length];
        return new d6e(bArr2, iArr);
    }

    @Override // defpackage.xt1
    public final xt1 q() {
        return u().q();
    }

    @Override // defpackage.xt1
    public final byte[] r() {
        byte[] bArr = new byte[d()];
        byte[][] bArr2 = this.w;
        int length = bArr2.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.x;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            int i6 = i5 - i2;
            ze0.x0(i3, i4, i4 + i6, bArr2[i], bArr);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    @Override // defpackage.xt1
    public final void t(dp1 dp1Var, int i) {
        int iF0 = u6e.f0(this, 0);
        int i2 = 0;
        while (i2 < i) {
            int[] iArr = this.x;
            int i3 = iF0 == 0 ? 0 : iArr[iF0 - 1];
            int i4 = iArr[iF0] - i3;
            byte[][] bArr = this.w;
            int i5 = iArr[bArr.length + iF0];
            int iMin = Math.min(i, i4 + i3) - i2;
            int i6 = (i2 - i3) + i5;
            q5e q5eVar = new q5e(bArr[iF0], i6, i6 + iMin, true, false);
            q5e q5eVar2 = dp1Var.q;
            if (q5eVar2 == null) {
                q5eVar.g = q5eVar;
                q5eVar.f = q5eVar;
                dp1Var.q = q5eVar;
            } else {
                q5e q5eVar3 = q5eVar2.g;
                q5eVar3.getClass();
                q5eVar3.b(q5eVar);
            }
            i2 += iMin;
            iF0++;
        }
        dp1Var.t += (long) i;
    }

    @Override // defpackage.xt1
    public final String toString() {
        return u().toString();
    }

    public final xt1 u() {
        return new xt1(r());
    }
}
