package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class m9l extends k3 implements Comparable {
    public static final Parcelable.Creator<m9l> CREATOR = new wik((byte) 25);
    public final int q;
    public final int t;

    public m9l(int i, int i2) {
        this.q = i;
        this.t = i2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        m9l m9lVar = (m9l) obj;
        int i = m9lVar.q;
        int i2 = this.q;
        if (i2 < i) {
            return -1;
        }
        if (i2 > i) {
            return 1;
        }
        int i3 = m9lVar.t;
        int i4 = this.t;
        if (i4 < i3) {
            return -1;
        }
        return i4 > i3 ? 1 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0004, code lost:
    
        r0 = (r3 = (defpackage.m9l) r3).q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000e, code lost:
    
        r3 = r3.t;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof defpackage.m9l
            if (r0 == 0) goto L18
            m9l r3 = (defpackage.m9l) r3
            int r0 = r3.q
            int r1 = r2.q
            if (r1 < r0) goto L18
            if (r1 > r0) goto L18
            int r3 = r3.t
            int r2 = r2.t
            if (r2 < r3) goto L18
            if (r2 > r3) goto L18
            r2 = 1
            return r2
        L18:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m9l.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return (this.q * 31) + this.t;
    }

    public final String toString() {
        int i = this.q;
        int length = String.valueOf(i).length();
        int i2 = this.t;
        StringBuilder sb = new StringBuilder(length + 19 + String.valueOf(i2).length() + 1);
        lra.C(sb, "GenericDimension(", i, ", ", i2);
        sb.append(')');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.q0(parcel, 1, 4);
        parcel.writeInt(this.q);
        bn1.q0(parcel, 2, 4);
        parcel.writeInt(this.t);
        bn1.s0(parcel, iR0);
    }
}
