package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public final class shk extends k3 implements ecd {
    public static final Parcelable.Creator<shk> CREATOR = new ekk((byte) 26);
    public final int q;
    public final int t;
    public final Intent u;

    public shk(int i, int i2, Intent intent) {
        this.q = i;
        this.t = i2;
        this.u = intent;
    }

    @Override // defpackage.ecd
    public final Status b() {
        return this.t == 0 ? Status.w : Status.A;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iR0 = bn1.r0(parcel, 20293);
        bn1.q0(parcel, 1, 4);
        parcel.writeInt(this.q);
        bn1.q0(parcel, 2, 4);
        parcel.writeInt(this.t);
        bn1.j0(parcel, 3, this.u, i);
        bn1.s0(parcel, iR0);
    }
}
