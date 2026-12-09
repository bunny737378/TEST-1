package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Date;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class lfi implements Parcelable {
    public static final Parcelable.Creator<lfi> CREATOR = new ekk((byte) 24);
    public final boolean A;
    public final Date B;
    public final sqb C;
    public final String q;
    public final String t;
    public final String u;
    public final String v;
    public final Date w;
    public final String x;
    public final kag y;
    public final String z;

    /* JADX WARN: Illegal instructions before constructor call */
    public lfi(String str, JSONObject jSONObject) throws JSONException {
        String string;
        Locale locale = Locale.getDefault();
        locale.getClass();
        String string2 = jSONObject.getString("id");
        string2.getClass();
        String string3 = jSONObject.getString("id");
        string3.getClass();
        Date dateD = b97.d(jSONObject.getString("purchase_date"));
        dateD.getClass();
        String strJ0 = v7h.j0("store_transaction_id", jSONObject);
        sqb sqbVarA = null;
        String str2 = (strJ0 == null || xcg.X0(strJ0)) ? null : strJ0;
        String string4 = jSONObject.getString("store");
        hag hagVar = kag.Companion;
        string4.getClass();
        hagVar.getClass();
        kag kagVarA = hag.a(string4);
        String strJ1 = v7h.j0("display_name", jSONObject);
        String str3 = (strJ1 == null || xcg.X0(strJ1)) ? null : strJ1;
        boolean zOptBoolean = jSONObject.optBoolean("is_sandbox", false);
        Date dateI0 = v7h.i0("original_purchase_date", jSONObject);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("price");
        if (jSONObjectOptJSONObject != null && (string = jSONObjectOptJSONObject.toString()) != null) {
            hb7 hb7Var = hc7.a;
            hb7Var.getClass();
            sqbVarA = ((bfg) hb7Var.b(bfg.Companion.serializer(), string)).a(locale);
        }
        this(string2, string3, str, str, dateD, str2, kagVarA, str3, zOptBoolean, dateI0, sqbVarA);
    }

    public final String a() {
        return this.u;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lfi)) {
            return false;
        }
        lfi lfiVar = (lfi) obj;
        return e77.i(this.q, lfiVar.q) && e77.i(this.t, lfiVar.t) && e77.i(this.u, lfiVar.u) && e77.i(this.v, lfiVar.v) && e77.i(this.w, lfiVar.w) && e77.i(this.x, lfiVar.x) && this.y == lfiVar.y && e77.i(this.z, lfiVar.z) && this.A == lfiVar.A && e77.i(this.B, lfiVar.B) && e77.i(this.C, lfiVar.C);
    }

    public final int hashCode() {
        int iHashCode = (this.w.hashCode() + bjb.e(bjb.e(bjb.e(this.q.hashCode() * 31, 31, this.t), 31, this.u), 31, this.v)) * 31;
        String str = this.x;
        int iHashCode2 = (this.y.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        String str2 = this.z;
        int iD = tb2.d((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.A);
        Date date = this.B;
        int iHashCode3 = (iD + (date == null ? 0 : date.hashCode())) * 31;
        sqb sqbVar = this.C;
        return iHashCode3 + (sqbVar != null ? sqbVar.hashCode() : 0);
    }

    public final String toString() {
        return "Transaction(transactionIdentifier=" + this.q + ", revenuecatId=" + this.t + ", productIdentifier=" + this.u + ", productId=" + this.v + ", purchaseDate=" + this.w + ", storeTransactionId=" + this.x + ", store=" + this.y + ", displayName=" + this.z + ", isSandbox=" + this.A + ", originalPurchaseDate=" + this.B + ", price=" + this.C + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.q);
        parcel.writeString(this.t);
        parcel.writeString(this.u);
        parcel.writeString(this.v);
        parcel.writeSerializable(this.w);
        parcel.writeString(this.x);
        parcel.writeString(this.y.name());
        parcel.writeString(this.z);
        parcel.writeInt(this.A ? 1 : 0);
        parcel.writeSerializable(this.B);
        sqb sqbVar = this.C;
        if (sqbVar == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            sqbVar.writeToParcel(parcel, i);
        }
    }

    public lfi(String str, String str2, String str3, String str4, Date date, String str5, kag kagVar, String str6, boolean z, Date date2, sqb sqbVar) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        date.getClass();
        kagVar.getClass();
        this.q = str;
        this.t = str2;
        this.u = str3;
        this.v = str4;
        this.w = date;
        this.x = str5;
        this.y = kagVar;
        this.z = str6;
        this.A = z;
        this.B = date2;
        this.C = sqbVar;
    }
}
