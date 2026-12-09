package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class ask extends k3 {
    public static final Parcelable.Creator<ask> CREATOR = new wik((byte) 10);
    public final Bundle q;

    public ask(Bundle bundle) {
        this.q = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.e0(parcel, 1, this.q);
        bn1.s0(parcel, iR0);
    }
}
