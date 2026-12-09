package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class j60 extends k3 {
    public static final Parcelable.Creator<j60> CREATOR = ekk.b;
    public static final j60 v;
    public final aw2 q;
    public final boolean t;
    public boolean u;

    static {
        j60 j60Var = new j60(null, false);
        j60Var.u = false;
        v = j60Var;
    }

    public j60(aw2 aw2Var, boolean z) {
        this.q = aw2Var;
        this.t = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j60)) {
            return false;
        }
        j60 j60Var = (j60) obj;
        return dtk.i(this.q, j60Var.q) && this.u == j60Var.u && this.t == j60Var.t;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.q, Boolean.valueOf(this.u), Boolean.valueOf(this.t)});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.q);
        return bjb.t(new StringBuilder(strValueOf.length() + 31), "ApiMetadata(complianceOptions=", strValueOf, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.u) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int iR0 = bn1.r0(parcel, 20293);
        bn1.j0(parcel, 1, this.q, i);
        bn1.q0(parcel, 2, 4);
        parcel.writeInt(this.t ? 1 : 0);
        bn1.s0(parcel, iR0);
    }
}
