package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class e9l extends k3 {
    public static final Parcelable.Creator<e9l> CREATOR = new wik((byte) 21);
    public final int[] A;
    public final byte[][] B;
    public final String q;
    public final byte[] t;
    public final byte[][] u;
    public final byte[][] v;
    public final byte[][] w;
    public final byte[][] x;
    public final int[] y;
    public final byte[][] z;

    public e9l(String str, byte[] bArr, byte[][] bArr2, byte[][] bArr3, byte[][] bArr4, byte[][] bArr5, int[] iArr, byte[][] bArr6, int[] iArr2, byte[][] bArr7) {
        this.q = str;
        this.t = bArr;
        this.u = bArr2;
        this.v = bArr3;
        this.w = bArr4;
        this.x = bArr5;
        this.y = iArr;
        this.z = bArr6;
        this.A = iArr2;
        this.B = bArr7;
    }

    public static void d(StringBuilder sb, String str, byte[][] bArr) {
        sb.append(str);
        sb.append('=');
        if (bArr == null) {
            sb.append("null");
            return;
        }
        sb.append('(');
        boolean z = true;
        int i = 0;
        while (i < bArr.length) {
            byte[] bArr2 = bArr[i];
            if (!z) {
                sb.append(", ");
            }
            sb.append('\'');
            ual.p(bArr2);
            sb.append(Base64.encodeToString(bArr2, 3));
            sb.append('\'');
            i++;
            z = false;
        }
        sb.append(')');
    }

    public static Set f(byte[][] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) == 0) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSetT0 = h6e.t0(length);
        for (byte[] bArr2 : bArr) {
            ual.p(bArr2);
            hashSetT0.add(Base64.encodeToString(bArr2, 3));
        }
        return hashSetT0;
    }

    public static List i(int[] iArr) {
        if (iArr == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(iArr.length >> 1);
        for (int i = 0; i < iArr.length; i += 2) {
            arrayList.add(new m9l(iArr[i], iArr[i + 1]));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public final Set e() {
        ArrayList arrayList = new ArrayList();
        byte[][] bArr = this.z;
        if (bArr != null) {
            Collections.addAll(arrayList, bArr);
        }
        byte[] bArr2 = this.t;
        if (bArr2 != null) {
            arrayList.add(bArr2);
        }
        return f((byte[][]) arrayList.toArray(new byte[0][]));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashSet] */
    public final boolean equals(Object obj) {
        Object objT0;
        Object objT1;
        int length;
        int length2;
        if (obj instanceof e9l) {
            e9l e9lVar = (e9l) obj;
            if (sqh.S(this.q, e9lVar.q) && sqh.S(e(), e9lVar.e()) && sqh.S(f(this.u), f(e9lVar.u)) && sqh.S(f(this.v), f(e9lVar.v)) && sqh.S(f(this.w), f(e9lVar.w)) && sqh.S(f(this.x), f(e9lVar.x))) {
                int[] iArr = this.y;
                if (iArr == null || (length2 = iArr.length) == 0) {
                    objT0 = Collections.EMPTY_SET;
                } else {
                    objT0 = h6e.t0(length2);
                    for (int i : iArr) {
                        objT0.add(Integer.valueOf(i));
                    }
                }
                int[] iArr2 = e9lVar.y;
                if (iArr2 == null || (length = iArr2.length) == 0) {
                    objT1 = Collections.EMPTY_SET;
                } else {
                    objT1 = h6e.t0(length);
                    for (int i2 : iArr2) {
                        objT1.add(Integer.valueOf(i2));
                    }
                }
                if (sqh.S(objT0, objT1) && sqh.S(i(this.A), i(e9lVar.A)) && sqh.S(f(this.B), f(e9lVar.B))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder("ExperimentTokens");
        sb.append('(');
        String str = this.q;
        if (str == null) {
            string = "null";
        } else {
            StringBuilder sb2 = new StringBuilder(str.length() + 2);
            sb2.append('\'');
            sb2.append(str);
            sb2.append('\'');
            string = sb2.toString();
        }
        sb.append(string);
        sb.append(", direct==");
        byte[] bArr = this.t;
        if (bArr == null) {
            sb.append("null");
        } else {
            sb.append('\'');
            sb.append(Base64.encodeToString(bArr, 3));
            sb.append('\'');
        }
        sb.append(", ");
        d(sb, "GAIA=", this.u);
        sb.append(", ");
        d(sb, "PSEUDO=", this.v);
        sb.append(", ");
        d(sb, "ALWAYS=", this.w);
        sb.append(", ");
        d(sb, "OTHER=", this.x);
        sb.append(", weak=");
        sb.append(Arrays.toString(this.y));
        sb.append(", ");
        d(sb, "directs=", this.z);
        sb.append(", genDims=");
        sb.append(Arrays.toString(i(this.A).toArray()));
        sb.append(", ");
        d(sb, "external=", this.B);
        sb.append(')');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.k0(parcel, 2, this.q);
        bn1.f0(parcel, 3, this.t);
        bn1.g0(parcel, 4, this.u);
        bn1.g0(parcel, 5, this.v);
        bn1.g0(parcel, 6, this.w);
        bn1.g0(parcel, 7, this.x);
        bn1.i0(parcel, 8, this.y);
        bn1.g0(parcel, 9, this.z);
        bn1.i0(parcel, 10, this.A);
        bn1.g0(parcel, 11, this.B);
        bn1.s0(parcel, iR0);
    }
}
