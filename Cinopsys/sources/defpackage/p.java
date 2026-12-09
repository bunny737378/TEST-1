package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p implements Parcelable {
    public final Parcelable q;
    public static final n t = new n();
    public static final Parcelable.Creator<p> CREATOR = new o(0);

    public p(Parcelable parcelable) {
        if (parcelable != null) {
            this.q = parcelable == t ? null : parcelable;
        } else {
            ds.i("superState must not be null");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.q, i);
    }

    public p() {
        this.q = null;
    }

    public p(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.q = parcelable == null ? t : parcelable;
    }
}
