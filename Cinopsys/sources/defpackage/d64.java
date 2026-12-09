package defpackage;

import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class d64 implements xy4 {
    public final UUID a;
    public final e64 b;
    public final Map c;
    public final UUID d;
    public final bg2 e;
    public final Date f;

    public d64(e64 e64Var, Map map, UUID uuid) {
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        bg2 bg2Var = new bg2((byte) 5);
        Date date = new Date();
        e64Var.getClass();
        this.a = uuidRandomUUID;
        this.b = e64Var;
        this.c = map;
        this.d = uuid;
        this.e = bg2Var;
        this.f = date;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d64)) {
            return false;
        }
        d64 d64Var = (d64) obj;
        return this.a.equals(d64Var.a) && this.b == d64Var.b && this.c.equals(d64Var.c) && this.d.equals(d64Var.d) && this.e.equals(d64Var.e) && this.f.equals(d64Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + bvc.f((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c)) * 31)) * 31);
    }

    @Override // defpackage.xy4
    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", this.a);
        jSONObject.put("version", 1);
        String lowerCase = this.b.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        jSONObject.put("name", lowerCase);
        jSONObject.put("properties", new JSONObject(this.c));
        jSONObject.put("app_session_id", this.d);
        jSONObject.put("timestamp", b97.b(this.f));
        String string = jSONObject.toString();
        string.getClass();
        return string;
    }
}
