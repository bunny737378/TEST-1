package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class aw2 extends k3 {
    public static final Parcelable.Creator<aw2> CREATOR = new wik((byte) 13);
    public final int q;
    public final int t;
    public final int u;
    public final boolean v;

    public aw2(int i, int i2, int i3, boolean z) {
        this.q = i;
        this.t = i2;
        this.u = i3;
        this.v = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof aw2)) {
            return false;
        }
        aw2 aw2Var = (aw2) obj;
        return this.q == aw2Var.q && this.t == aw2Var.t && this.u == aw2Var.u && this.v == aw2Var.v;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.q), Integer.valueOf(this.t), Integer.valueOf(this.u), Boolean.valueOf(this.v)});
    }

    public final String toString() {
        int i = this.q;
        int length = String.valueOf(i).length();
        int i2 = this.t;
        int length2 = String.valueOf(i2).length();
        int i3 = this.u;
        int length3 = String.valueOf(i3).length();
        boolean z = this.v;
        StringBuilder sb = new StringBuilder(length + 55 + length2 + 19 + length3 + 13 + String.valueOf(z).length() + 1);
        lra.C(sb, "ComplianceOptions{callerProductId=", i, ", dataOwnerProductId=", i2);
        sb.append(", processingReason=");
        sb.append(i3);
        sb.append(", isUserData=");
        sb.append(z);
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.q0(parcel, 1, 4);
        parcel.writeInt(this.q);
        bn1.q0(parcel, 2, 4);
        parcel.writeInt(this.t);
        bn1.q0(parcel, 3, 4);
        parcel.writeInt(this.u);
        bn1.q0(parcel, 4, 4);
        parcel.writeInt(this.v ? 1 : 0);
        bn1.s0(parcel, iR0);
    }
}
