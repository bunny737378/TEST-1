package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ds4 implements Parcelable {
    public static final Parcelable.Creator<ds4> CREATOR = new ekk(9);
    public final Map q;
    public final yxi t;
    public final LinkedHashMap u;

    public ds4(Map map, yxi yxiVar) {
        yxiVar.getClass();
        this.q = map;
        this.t = yxiVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (((yr4) entry.getValue()).a()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.u = linkedHashMap;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ds4.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        ds4 ds4Var = (ds4) obj;
        return this.q.equals(ds4Var.q) && this.u.equals(ds4Var.u) && this.t == ds4Var.t;
    }

    public final int hashCode() {
        return this.u.hashCode() + (this.q.hashCode() * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        Map map = this.q;
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            parcel.writeString((String) entry.getKey());
            ((yr4) entry.getValue()).writeToParcel(parcel, i);
        }
        parcel.writeString(this.t.name());
    }
}
