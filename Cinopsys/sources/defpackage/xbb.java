package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class xbb implements Parcelable {
    public static final Parcelable.Creator<xbb> CREATOR = new ekk((byte) 17);
    public final int q;
    public final wbb t;
    public final String u;

    public xbb(int i, wbb wbbVar, String str) {
        wbbVar.getClass();
        str.getClass();
        this.q = i;
        this.t = wbbVar;
        this.u = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xbb)) {
            return false;
        }
        xbb xbbVar = (xbb) obj;
        return this.q == xbbVar.q && this.t == xbbVar.t && e77.i(this.u, xbbVar.u);
    }

    public final int hashCode() {
        return this.u.hashCode() + ((this.t.hashCode() + (this.q * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Period(value=");
        sb.append(this.q);
        sb.append(", unit=");
        sb.append(this.t);
        sb.append(", iso8601=");
        return tb2.p(sb, this.u, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.q);
        parcel.writeString(this.t.name());
        parcel.writeString(this.u);
    }
}
