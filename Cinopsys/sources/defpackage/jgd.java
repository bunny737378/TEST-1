package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jgd {
    public static final ehd a;

    static {
        sa7 sa7Var = new sa7();
        ao0 ao0Var = ao0.a;
        sa7Var.a(jgd.class, ao0Var);
        sa7Var.a(dr0.class, ao0Var);
        a = new ehd(sa7Var);
    }

    public static dr0 a(long j, String str, String str2, String str3, String str4) {
        if (str3.length() > 256) {
            str3 = str3.substring(0, 256);
        }
        return new dr0(j, str, str2, str3, str4);
    }

    public static dr0 b(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        return a(jSONObject.getLong("templateVersion"), jSONObject.getString("rolloutId"), jSONObject.getString("parameterKey"), jSONObject.getString("parameterValue"), jSONObject.getString("variantId"));
    }

    public final yp0 c() {
        xp0 xp0Var = new xp0();
        dr0 dr0Var = (dr0) this;
        String str = dr0Var.e;
        if (str == null) {
            vbd.s("Null variantId");
            return null;
        }
        String str2 = dr0Var.b;
        if (str2 == null) {
            vbd.s("Null rolloutId");
            return null;
        }
        xp0Var.a = new zp0(str2, str);
        xp0Var.b(dr0Var.c);
        xp0Var.c(dr0Var.d);
        xp0Var.d(dr0Var.f);
        return xp0Var.a();
    }
}
