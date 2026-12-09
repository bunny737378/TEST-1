package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class yr4 implements Parcelable {
    public static final Parcelable.Creator<yr4> CREATOR = new ekk((byte) 8);
    public final String A;
    public final String B;
    public final boolean C;
    public final Date D;
    public final Date E;
    public final y0b F;
    public final JSONObject G;
    public final yxi H;
    public final String q;
    public final boolean t;
    public final boolean u;
    public final jcb v;
    public final Date w;
    public final Date x;
    public final Date y;
    public final kag z;

    public yr4(String str, boolean z, boolean z2, jcb jcbVar, Date date, Date date2, Date date3, kag kagVar, String str2, String str3, boolean z3, Date date4, Date date5, y0b y0bVar, JSONObject jSONObject, yxi yxiVar) {
        str.getClass();
        jcbVar.getClass();
        date.getClass();
        date2.getClass();
        kagVar.getClass();
        str2.getClass();
        y0bVar.getClass();
        yxiVar.getClass();
        this.q = str;
        this.t = z;
        this.u = z2;
        this.v = jcbVar;
        this.w = date;
        this.x = date2;
        this.y = date3;
        this.z = kagVar;
        this.A = str2;
        this.B = str3;
        this.C = z3;
        this.D = date4;
        this.E = date5;
        this.F = y0bVar;
        this.G = jSONObject;
        this.H = yxiVar;
    }

    public final boolean a() {
        return this.t;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!yr4.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        yr4 yr4Var = (yr4) obj;
        return e77.i(this.q, yr4Var.q) && this.t == yr4Var.t && this.u == yr4Var.u && this.v == yr4Var.v && e77.i(this.w, yr4Var.w) && e77.i(this.x, yr4Var.x) && e77.i(this.y, yr4Var.y) && this.z == yr4Var.z && e77.i(this.A, yr4Var.A) && e77.i(this.B, yr4Var.B) && this.C == yr4Var.C && e77.i(this.D, yr4Var.D) && e77.i(this.E, yr4Var.E) && this.F == yr4Var.F && this.H == yr4Var.H;
    }

    public final int hashCode() {
        int iHashCode = (this.x.hashCode() + ((this.w.hashCode() + ((this.v.hashCode() + tb2.d(tb2.d(this.q.hashCode() * 31, 31, this.t), 31, this.u)) * 31)) * 31)) * 31;
        Date date = this.y;
        int iE = bjb.e((this.z.hashCode() + ((iHashCode + (date != null ? date.hashCode() : 0)) * 31)) * 31, 31, this.A);
        String str = this.B;
        int iD = tb2.d((iE + (str != null ? str.hashCode() : 0)) * 31, 31, this.C);
        Date date2 = this.D;
        int iHashCode2 = (iD + (date2 != null ? date2.hashCode() : 0)) * 31;
        Date date3 = this.E;
        return this.F.hashCode() + ((iHashCode2 + (date3 != null ? date3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "EntitlementInfo(identifier='" + this.q + "', isActive=" + this.t + ", willRenew=" + this.u + ", periodType=" + this.v + ", latestPurchaseDate=" + this.w + ", originalPurchaseDate=" + this.x + ", expirationDate=" + this.y + ", store=" + this.z + ", productIdentifier='" + this.A + "', productPlanIdentifier='" + this.B + "', isSandbox=" + this.C + ", unsubscribeDetectedAt=" + this.D + ", billingIssueDetectedAt=" + this.E + ", ownershipType=" + this.F + ", verification=" + this.H + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.q);
        parcel.writeInt(this.t ? 1 : 0);
        parcel.writeInt(this.u ? 1 : 0);
        parcel.writeString(this.v.name());
        parcel.writeSerializable(this.w);
        parcel.writeSerializable(this.x);
        parcel.writeSerializable(this.y);
        parcel.writeString(this.z.name());
        parcel.writeString(this.A);
        parcel.writeString(this.B);
        parcel.writeInt(this.C ? 1 : 0);
        parcel.writeSerializable(this.D);
        parcel.writeSerializable(this.E);
        parcel.writeString(this.F.name());
        parcel.writeString(this.G.toString());
        parcel.writeString(this.H.name());
    }
}
