package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class gqb implements Parcelable {
    public static final Parcelable.Creator<gqb> CREATOR = new ekk(19);
    public final int q;
    public final String t;

    public gqb(int i, String str) {
        str.getClass();
        this.q = i;
        this.t = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gqb)) {
            return false;
        }
        gqb gqbVar = (gqb) obj;
        return this.q == gqbVar.q && e77.i(this.t, gqbVar.t);
    }

    public final int hashCode() {
        return this.t.hashCode() + (this.q * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TargetingContext(revision=");
        sb.append(this.q);
        sb.append(", ruleId=");
        return tb2.p(sb, this.t, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.q);
        parcel.writeString(this.t);
    }
}
