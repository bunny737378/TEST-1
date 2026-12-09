package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a85 extends k3 {
    public static final Parcelable.Creator<a85> CREATOR = new in3((byte) 14);
    public final String q;
    public final int t;
    public final long u;
    public final boolean v;

    public a85(int i, long j, String str, boolean z) {
        this.q = str;
        this.t = i;
        this.u = j;
        this.v = z;
    }

    public final long d() {
        long j = this.u;
        return j == -1 ? this.t : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a85) {
            a85 a85Var = (a85) obj;
            if (dtk.i(this.q, a85Var.q) && d() == a85Var.d() && this.v == a85Var.v) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.q, Long.valueOf(d()), Boolean.valueOf(this.v)});
    }

    public final String toString() {
        pq6 pq6Var = new pq6(this);
        pq6Var.d("name", this.q);
        pq6Var.d("version", Long.valueOf(d()));
        pq6Var.d("is_fully_rolled_out", Boolean.valueOf(this.v));
        return pq6Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.k0(parcel, 1, this.q);
        bn1.q0(parcel, 2, 4);
        parcel.writeInt(this.t);
        long jD = d();
        bn1.q0(parcel, 3, 8);
        parcel.writeLong(jD);
        bn1.q0(parcel, 4, 4);
        parcel.writeInt(this.v ? 1 : 0);
        bn1.s0(parcel, iR0);
    }

    public a85(String str, long j) {
        this(-1, j, str, false);
    }
}
