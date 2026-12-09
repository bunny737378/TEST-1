package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class msk extends k3 {
    public static final Parcelable.Creator<msk> CREATOR = new wik((byte) 11);
    public final String q;
    public final String t;
    public final int u;
    public final long v;

    public msk(int i, long j, String str, String str2) {
        this.q = str;
        this.t = str2;
        this.u = i;
        this.v = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof msk)) {
            return false;
        }
        msk mskVar = (msk) obj;
        return Objects.equals(this.q, mskVar.q) && Objects.equals(this.t, mskVar.t) && this.u == mskVar.u && this.v == mskVar.v;
    }

    public final int hashCode() {
        return Objects.hash(this.q, this.t, Integer.valueOf(this.u), Long.valueOf(this.v));
    }

    public final String toString() {
        String str = this.q;
        int length = String.valueOf(str).length();
        String str2 = this.t;
        int length2 = String.valueOf(str2).length();
        int i = this.u;
        int length3 = String.valueOf(i).length();
        long j = this.v;
        StringBuilder sb = new StringBuilder(length + 54 + length2 + 9 + length3 + 6 + String.valueOf(j).length() + 1);
        tb2.A(sb, "DiagnosticSignalParcel{signalName='", str, "', signalMetadata='", str2);
        sb.append("', count=");
        sb.append(i);
        sb.append(", sum=");
        sb.append(j);
        sb.append('}');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.k0(parcel, 2, this.q);
        bn1.k0(parcel, 3, this.t);
        bn1.q0(parcel, 4, 4);
        parcel.writeInt(this.u);
        bn1.q0(parcel, 5, 8);
        parcel.writeLong(this.v);
        bn1.s0(parcel, iR0);
    }
}
