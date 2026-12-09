package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class syg extends k3 {
    public static final Parcelable.Creator<syg> CREATOR = new in3((byte) 9);
    public final int q;
    public List t;

    public syg(int i, List list) {
        this.q = i;
        this.t = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.q0(parcel, 1, 4);
        parcel.writeInt(this.q);
        bn1.n0(parcel, 2, this.t);
        bn1.s0(parcel, iR0);
    }
}
