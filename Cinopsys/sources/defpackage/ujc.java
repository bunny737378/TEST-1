package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class ujc implements Parcelable, Serializable {
    public static final Parcelable.Creator<ujc> CREATOR = new in3(6);
    public final wjc q;
    public final String t;

    public ujc(wjc wjcVar, String str) {
        wjcVar.getClass();
        this.q = wjcVar;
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
        if (!ujc.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        ujc ujcVar = (ujc) obj;
        return this.q == ujcVar.q && e77.i(this.t, ujcVar.t);
    }

    public final int hashCode() {
        int iHashCode = this.q.hashCode() * 31;
        String str = this.t;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PurchasesError(code=");
        wjc wjcVar = this.q;
        sb.append(wjcVar);
        sb.append(", underlyingErrorMessage=");
        sb.append(this.t);
        sb.append(", message='");
        sb.append(wjcVar.b());
        sb.append("')");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.q.name());
        parcel.writeString(this.t);
    }
}
