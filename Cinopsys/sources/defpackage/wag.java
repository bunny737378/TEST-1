package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class wag implements Parcelable {
    public static final Parcelable.Creator<wag> CREATOR = new ekk((byte) 23);
    public final JSONObject A;
    public final hqb B;
    public final String C;
    public final ijc D;
    public final String E;
    public final String F;
    public final Map G;
    public final l9d H;
    public final String q;
    public final List t;
    public final ntb u;
    public final long v;
    public final String w;
    public final hjc x;
    public final Boolean y;
    public final String z;

    public wag(String str, List list, ntb ntbVar, long j, String str2, hjc hjcVar, Boolean bool, String str3, JSONObject jSONObject, hqb hqbVar, String str4, ijc ijcVar, String str5, String str6, Map map, l9d l9dVar) {
        list.getClass();
        ntbVar.getClass();
        str2.getClass();
        hjcVar.getClass();
        ijcVar.getClass();
        this.q = str;
        this.t = list;
        this.u = ntbVar;
        this.v = j;
        this.w = str2;
        this.x = hjcVar;
        this.y = bool;
        this.z = str3;
        this.A = jSONObject;
        this.B = hqbVar;
        this.C = str4;
        this.D = ijcVar;
        this.E = str5;
        this.F = str6;
        this.G = map;
        this.H = l9dVar;
    }

    public final String a() {
        return this.E;
    }

    public final List b() {
        return this.t;
    }

    public final hjc c() {
        return this.x;
    }

    public final long d() {
        return this.v;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String e() {
        return this.w;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof wag) && new mv2(this).equals(new mv2((wag) obj));
    }

    public final String f() {
        return this.C;
    }

    public final ntb g() {
        return this.u;
    }

    public final Boolean h() {
        return this.y;
    }

    public final int hashCode() {
        return new mv2(this).hashCode();
    }

    public final String toString() {
        return "StoreTransaction(orderId=" + this.q + ", productIds=" + this.t + ", type=" + this.u + ", purchaseTime=" + this.v + ", purchaseToken=" + this.w + ", purchaseState=" + this.x + ", isAutoRenewing=" + this.y + ", signature=" + this.z + ", originalJson=" + this.A + ", presentedOfferingContext=" + this.B + ", storeUserID=" + this.C + ", purchaseType=" + this.D + ", marketplace=" + this.E + ", subscriptionOptionId=" + this.F + ", subscriptionOptionIdForProductIDs=" + this.G + ", replacementMode=" + this.H + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.q);
        parcel.writeStringList(this.t);
        parcel.writeString(this.u.name());
        parcel.writeLong(this.v);
        parcel.writeString(this.w);
        parcel.writeString(this.x.name());
        Boolean bool = this.y;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        parcel.writeString(this.z);
        parcel.writeString(this.A.toString());
        hqb hqbVar = this.B;
        if (hqbVar == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            hqbVar.writeToParcel(parcel, i);
        }
        parcel.writeString(this.C);
        parcel.writeString(this.D.name());
        parcel.writeString(this.E);
        parcel.writeString(this.F);
        Map map = this.G;
        if (map == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map.size());
            for (Map.Entry entry : map.entrySet()) {
                parcel.writeString((String) entry.getKey());
                parcel.writeString((String) entry.getValue());
            }
        }
        parcel.writeParcelable(this.H, i);
    }
}
