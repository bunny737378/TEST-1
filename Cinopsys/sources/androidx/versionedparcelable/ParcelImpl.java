package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.byi;
import defpackage.cyi;
import defpackage.ekk;

/* JADX INFO: loaded from: classes2.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new ekk((byte) 15);
    public final cyi q;

    public ParcelImpl(Parcel parcel) {
        this.q = new byi(parcel).g();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        new byi(parcel).i(this.q);
    }
}
