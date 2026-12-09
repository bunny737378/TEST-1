package defpackage;

import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class beg {
    public final ieg a;
    public final String b;
    public final bg2 c;
    public final Date d;
    public final boolean e;

    public beg(ieg iegVar, String str, bg2 bg2Var, Date date, boolean z) {
        iegVar.getClass();
        this.a = iegVar;
        this.b = str;
        this.c = bg2Var;
        this.d = date;
        this.e = z;
    }

    public static beg a(beg begVar) {
        ieg iegVar = begVar.a;
        String str = begVar.b;
        bg2 bg2Var = begVar.c;
        Date date = begVar.d;
        iegVar.getClass();
        bg2Var.getClass();
        date.getClass();
        return new beg(iegVar, str, bg2Var, date, true);
    }

    public final String b() {
        return this.b;
    }

    public final boolean c() {
        return this.e;
    }

    public final JSONObject d() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", this.a.a);
        String str = this.b;
        if (str == null || jSONObject.put("value", str) == null) {
            jSONObject.put("value", JSONObject.NULL);
        }
        jSONObject.put("set_time", this.d.getTime());
        jSONObject.put("is_synced", this.e);
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!beg.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        beg begVar = (beg) obj;
        return e77.i(this.a, begVar.a) && e77.i(this.b, begVar.b) && e77.i(this.d, begVar.d) && this.e == begVar.e;
    }

    public final int hashCode() {
        int iHashCode = this.a.a.hashCode() * 31;
        String str = this.b;
        return Boolean.hashCode(this.e) + ((this.d.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SubscriberAttribute(key=");
        sb.append(this.a);
        sb.append(", value=");
        sb.append(this.b);
        sb.append(", setTime=");
        sb.append(this.d);
        sb.append(", isSynced=");
        return bvc.l(sb, this.e, ')');
    }

    public beg(ieg iegVar, String str, Date date, boolean z) {
        this(iegVar, str, new bg2((byte) 5), date, z);
    }
}
