package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes3.dex */
public final class hqb implements Parcelable {
    public static final Parcelable.Creator<hqb> CREATOR = new ekk(18);
    public final String q;
    public final String t;
    public final gqb u;
    public final String v;
    public final String w;
    public final String x;
    public final String y;
    public final String z;

    public hqb(String str, String str2, gqb gqbVar, String str3, String str4, String str5, String str6, String str7) {
        this.q = str;
        this.t = str2;
        this.u = gqbVar;
        this.v = str3;
        this.w = str4;
        this.x = str5;
        this.y = str6;
        this.z = str7;
    }

    public final String a() {
        return this.q;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hqb)) {
            return false;
        }
        hqb hqbVar = (hqb) obj;
        return e77.i(this.q, hqbVar.q) && e77.i(this.t, hqbVar.t) && e77.i(this.u, hqbVar.u) && e77.i(this.v, hqbVar.v) && e77.i(this.w, hqbVar.w) && e77.i(this.x, hqbVar.x) && e77.i(this.y, hqbVar.y) && e77.i(this.z, hqbVar.z);
    }

    public final int hashCode() {
        int iHashCode = this.q.hashCode() * 31;
        String str = this.t;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        gqb gqbVar = this.u;
        int iHashCode3 = (iHashCode2 + (gqbVar == null ? 0 : gqbVar.hashCode())) * 31;
        String str2 = this.v;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.w;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.x;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.y;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.z;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PresentedOfferingContext(offeringIdentifier=");
        sb.append(this.q);
        sb.append(", placementIdentifier=");
        sb.append(this.t);
        sb.append(", targetingContext=");
        sb.append(this.u);
        sb.append(", checkpointIdentifier=");
        sb.append(this.v);
        sb.append(", traceId=");
        sb.append(this.w);
        sb.append(", workflowId=");
        sb.append(this.x);
        sb.append(", stepId=");
        sb.append(this.y);
        sb.append(", blobRef=");
        return tb2.p(sb, this.z, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.q);
        parcel.writeString(this.t);
        gqb gqbVar = this.u;
        if (gqbVar == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            gqbVar.writeToParcel(parcel, i);
        }
        parcel.writeString(this.v);
        parcel.writeString(this.w);
        parcel.writeString(this.x);
        parcel.writeString(this.y);
        parcel.writeString(this.z);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public hqb(String str) {
        this(str, null, null, null, null, null, null, null);
        str.getClass();
    }
}
