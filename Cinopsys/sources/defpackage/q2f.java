package defpackage;

import android.util.Base64;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class q2f {
    public final byte[] a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final byte[] h;

    public q2f(byte[] bArr, String str, String str2, String str3, String str4, String str5, String str6, byte[] bArr2) {
        bArr.getClass();
        str.getClass();
        str3.getClass();
        str5.getClass();
        this.a = bArr;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = bArr2;
    }

    public final byte[] a() {
        byte[] bArrDecode;
        byte[] bytes;
        byte[] bytes2;
        Charset charset = g52.a;
        byte[] bytes3 = this.b.getBytes(charset);
        bytes3.getClass();
        byte[] bArrB1 = ze0.b1(this.a, bytes3);
        String str = this.c;
        if (str == null || (bArrDecode = Base64.decode(str, 0)) == null) {
            bArrDecode = new byte[0];
        }
        byte[] bArrB2 = ze0.b1(bArrB1, bArrDecode);
        byte[] bytes4 = this.d.getBytes(charset);
        bytes4.getClass();
        byte[] bArrB3 = ze0.b1(bArrB2, bytes4);
        String str2 = this.e;
        if (str2 != null) {
            bytes = str2.getBytes(charset);
            bytes.getClass();
        } else {
            bytes = new byte[0];
        }
        byte[] bArrB4 = ze0.b1(bArrB3, bytes);
        byte[] bytes5 = this.f.getBytes(charset);
        bytes5.getClass();
        byte[] bArrB5 = ze0.b1(bArrB4, bytes5);
        String str3 = this.g;
        if (str3 != null) {
            bytes2 = str3.getBytes(charset);
            bytes2.getClass();
        } else {
            bytes2 = new byte[0];
        }
        byte[] bArrB6 = ze0.b1(bArrB5, bytes2);
        byte[] bArr = this.h;
        if (bArr == null) {
            bArr = new byte[0];
        }
        return ze0.b1(bArrB6, bArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!q2f.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        q2f q2fVar = (q2f) obj;
        if (!Arrays.equals(this.a, q2fVar.a) || !e77.i(this.b, q2fVar.b) || !e77.i(this.c, q2fVar.c) || !e77.i(this.d, q2fVar.d) || !e77.i(this.e, q2fVar.e) || !e77.i(this.f, q2fVar.f) || !e77.i(this.g, q2fVar.g)) {
            return false;
        }
        byte[] bArr = q2fVar.h;
        byte[] bArr2 = this.h;
        if (bArr2 != null) {
            if (bArr == null || !Arrays.equals(bArr2, bArr)) {
                return false;
            }
        } else if (bArr != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iE = bjb.e(Arrays.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iE2 = bjb.e((iE + (str != null ? str.hashCode() : 0)) * 31, 31, this.d);
        String str2 = this.e;
        int iE3 = bjb.e((iE2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f);
        String str3 = this.g;
        int iHashCode = (iE3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        byte[] bArr = this.h;
        return iHashCode + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public final String toString() {
        return "Parameters(salt=" + Arrays.toString(this.a) + ", authValue=" + this.b + ", nonce=" + this.c + ", urlPath=" + this.d + ", postParamsHashHeader=" + this.e + ", requestTime=" + this.f + ", eTag=" + this.g + ", body=" + Arrays.toString(this.h) + ')';
    }
}
