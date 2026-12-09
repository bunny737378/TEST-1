package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class g9l extends k3 implements Comparable {
    public static final Parcelable.Creator<g9l> CREATOR = new wik((byte) 22);
    public final int A;
    public final String q;
    public final long t;
    public final boolean u;
    public final double v;
    public final String w;
    public final byte[] x;
    public final int y;
    public final int z;

    public g9l(String str, long j, boolean z, double d, String str2, byte[] bArr, int i, int i2, int i3) {
        this.q = str;
        this.t = j;
        this.u = z;
        this.v = d;
        this.w = str2;
        this.x = bArr;
        this.y = i;
        this.z = i2;
        this.A = i3;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x009b A[RETURN] */
    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        int i;
        g9l g9lVar = (g9l) obj;
        int iCompareTo = this.q.compareTo(g9lVar.q);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int i2 = g9lVar.y;
        int i3 = this.y;
        if (i3 < i2) {
            i = -1;
        } else {
            i = i3 != i2 ? 1 : 0;
        }
        if (i != 0) {
            return i;
        }
        if (i3 == 1) {
            long j = this.t;
            long j2 = g9lVar.t;
            if (j >= j2) {
                if (j == j2) {
                    return 0;
                }
                return 1;
            }
            return -1;
        }
        if (i3 == 2) {
            boolean z = g9lVar.u;
            boolean z2 = this.u;
            if (z2 != z) {
                if (z2) {
                    return 1;
                }
                return -1;
            }
            return 0;
        }
        if (i3 == 3) {
            return Double.compare(this.v, g9lVar.v);
        }
        if (i3 == 4) {
            String str = g9lVar.w;
            String str2 = this.w;
            if (str2 != str) {
                if (str2 != null) {
                    if (str != null) {
                        return str2.compareTo(str);
                    }
                    return 1;
                }
                return -1;
            }
            return 0;
        }
        if (i3 != 5) {
            throw new AssertionError(bjb.s(new StringBuilder(String.valueOf(i3).length() + 20), "Invalid enum value: ", i3));
        }
        byte[] bArr = g9lVar.x;
        byte[] bArr2 = this.x;
        if (bArr2 != bArr) {
            if (bArr2 != null) {
                if (bArr != null) {
                    int i4 = 0;
                    while (true) {
                        int length = bArr.length;
                        int length2 = bArr2.length;
                        if (i4 >= Math.min(length2, length)) {
                            if (length2 < length) {
                                return -1;
                            }
                            return length2 != length ? 1 : 0;
                        }
                        int i5 = bArr2[i4] - bArr[i4];
                        if (i5 != 0) {
                            return i5;
                        }
                        i4++;
                    }
                }
                return 1;
            }
            return -1;
        }
        return 0;
    }

    public final void d(StringBuilder sb) {
        sb.append("Flag(");
        String str = this.q;
        sb.append(str);
        sb.append(", ");
        int i = this.y;
        if (i == 1) {
            sb.append(this.t);
        } else if (i == 2) {
            sb.append(this.u);
        } else if (i == 3) {
            sb.append(this.v);
        } else if (i == 4) {
            sb.append('\'');
            String str2 = this.w;
            ual.p(str2);
            sb.append(str2);
            sb.append('\'');
        } else {
            if (i != 5) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 16 + String.valueOf(i).length());
                sb2.append("Invalid type: ");
                sb2.append(str);
                sb2.append(", ");
                sb2.append(i);
                throw new AssertionError(sb2.toString());
            }
            sb.append('\'');
            byte[] bArr = this.x;
            ual.p(bArr);
            sb.append(Base64.encodeToString(bArr, 3));
            sb.append('\'');
        }
        sb.append(", ");
        sb.append(i);
        sb.append(", ");
        sb.append(this.z);
        sb.append(", ");
        sb.append(this.A);
        sb.append(')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g9l) {
            g9l g9lVar = (g9l) obj;
            if (sqh.S(this.q, g9lVar.q)) {
                int i = g9lVar.y;
                int i2 = this.y;
                if (i2 == i && this.z == g9lVar.z && this.A == g9lVar.A) {
                    if (i2 == 1) {
                        return this.t == g9lVar.t;
                    }
                    if (i2 == 2) {
                        return this.u == g9lVar.u;
                    }
                    if (i2 == 3) {
                        return this.v == g9lVar.v;
                    }
                    if (i2 == 4) {
                        return sqh.S(this.w, g9lVar.w);
                    }
                    if (i2 == 5) {
                        return Arrays.equals(this.x, g9lVar.x);
                    }
                    throw new AssertionError(bjb.s(new StringBuilder(String.valueOf(i2).length() + 20), "Invalid enum value: ", i2));
                }
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        d(sb);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.q;
        boolean z = str == null;
        int iR0 = bn1.r0(parcel, 20293);
        if (!z) {
            bn1.k0(parcel, 2, str);
        }
        long j = this.t;
        if (j != 0) {
            bn1.q0(parcel, 3, 8);
            parcel.writeLong(j);
        }
        if (this.u) {
            bn1.q0(parcel, 4, 4);
            parcel.writeInt(1);
        }
        double d = this.v;
        if (d != 0.0d) {
            bn1.q0(parcel, 5, 8);
            parcel.writeDouble(d);
        }
        String str2 = this.w;
        if (str2 != null) {
            bn1.k0(parcel, 6, str2);
        }
        byte[] bArr = this.x;
        if (bArr != null) {
            bn1.f0(parcel, 7, bArr);
        }
        int i2 = this.y;
        if (i2 != 0) {
            bn1.q0(parcel, 8, 4);
            parcel.writeInt(i2);
        }
        int i3 = this.z;
        if (i3 != 0) {
            bn1.q0(parcel, 9, 4);
            parcel.writeInt(i3);
        }
        int i4 = this.A;
        if (i4 != 0) {
            bn1.q0(parcel, 10, 4);
            parcel.writeInt(i4);
        }
        bn1.s0(parcel, iR0);
    }
}
