package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class sqb implements Parcelable {
    public static final Parcelable.Creator<sqb> CREATOR = new ekk((byte) 20);
    public final String q;
    public final long t;
    public final String u;

    public sqb(long j, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.q = str;
        this.t = j;
        this.u = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sqb)) {
            return false;
        }
        sqb sqbVar = (sqb) obj;
        return e77.i(this.q, sqbVar.q) && this.t == sqbVar.t && e77.i(this.u, sqbVar.u);
    }

    public final int hashCode() {
        return this.u.hashCode() + bjb.d(this.q.hashCode() * 31, 31, this.t);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Price(formatted=");
        sb.append(this.q);
        sb.append(", amountMicros=");
        sb.append(this.t);
        sb.append(", currencyCode=");
        return tb2.p(sb, this.u, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.q);
        parcel.writeLong(this.t);
        parcel.writeString(this.u);
    }
}
