package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class abl extends k3 {
    public static final Parcelable.Creator<abl> CREATOR = new wik(28);
    public final ArrayList q;

    public abl(ArrayList arrayList) {
        this.q = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.n0(parcel, 1, this.q);
        bn1.s0(parcel, iR0);
    }
}
