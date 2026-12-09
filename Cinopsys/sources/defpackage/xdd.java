package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class xdd implements Parcelable {
    public static final Parcelable.Creator<xdd> CREATOR = new wik(12);

    public abstract PendingIntent a();

    public abstract boolean b();

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        bkk bkkVar = (bkk) this;
        parcel.writeParcelable(bkkVar.q, 0);
        parcel.writeInt(bkkVar.t ? 1 : 0);
    }
}
