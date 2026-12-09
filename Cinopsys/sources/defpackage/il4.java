package defpackage;

import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class il4 {
    public final jl4 a;
    public final int b;
    public final Date c;
    public final yxi d;
    public final boolean e;
    public final boolean f;
    public final long g;

    public il4(jl4 jl4Var, int i, Date date, yxi yxiVar, boolean z, boolean z2, long j) {
        yxiVar.getClass();
        this.a = jl4Var;
        this.b = i;
        this.c = date;
        this.d = yxiVar;
        this.e = z;
        this.f = z2;
        this.g = j;
    }

    public final String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jl4 jl4Var = this.a;
        jSONObject.put("eTag", jl4Var.a);
        Date date = jl4Var.b;
        if (date != null) {
            jSONObject.put("lastRefreshTime", date.getTime());
        }
        jSONObject.put("responseCode", this.b);
        Date date2 = this.c;
        if (date2 != null) {
            jSONObject.put("requestDate", date2.getTime());
        }
        jSONObject.put("verificationResult", this.d.name());
        jSONObject.put("isLoadShedderResponse", this.e);
        jSONObject.put("isFallbackURL", this.f);
        jSONObject.put("payloadChecksum", this.g);
        String string = jSONObject.toString();
        string.getClass();
        return string;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof il4)) {
            return false;
        }
        il4 il4Var = (il4) obj;
        return this.a.equals(il4Var.a) && this.b == il4Var.b && e77.i(this.c, il4Var.c) && this.d == il4Var.d && this.e == il4Var.e && this.f == il4Var.f && this.g == il4Var.g;
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, this.a.hashCode() * 31, 31);
        Date date = this.c;
        return Long.hashCode(this.g) + tb2.d(tb2.d((this.d.hashCode() + ((iB + (date == null ? 0 : date.hashCode())) * 31)) * 31, 31, this.e), 31, this.f);
    }

    public final String toString() {
        return "ETagCacheMetadata(eTagData=" + this.a + ", responseCode=" + this.b + ", requestDate=" + this.c + ", verificationResult=" + this.d + ", isLoadShedderResponse=" + this.e + ", isFallbackURL=" + this.f + ", payloadChecksum=" + this.g + ')';
    }
}
