package defpackage;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class ltb {
    public final Map a;
    public final q66 b;
    public final boolean c;

    public ltb(Map map, q66 q66Var, boolean z) {
        this.a = map;
        this.b = q66Var;
        this.c = z;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Map map = this.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(kk8.Q(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            ktb ktbVar = (ktb) entry.getValue();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("product_identifier", ktbVar.a);
            String str = ktbVar.b;
            if (str != null) {
                jSONObject2.put("base_plan_id", str);
            }
            jSONObject2.put("entitlements", new JSONArray((Collection) ktbVar.c));
            linkedHashMap.put(key, jSONObject2);
        }
        jSONObject.put("product_entitlement_mapping", new JSONObject(linkedHashMap));
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ltb)) {
            return false;
        }
        ltb ltbVar = (ltb) obj;
        return this.a.equals(ltbVar.a) && this.b == ltbVar.b && this.c == ltbVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        q66 q66Var = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (q66Var == null ? 0 : q66Var.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProductEntitlementMapping(mappings=");
        sb.append(this.a);
        sb.append(", originalSource=");
        sb.append(this.b);
        sb.append(", loadedFromCache=");
        return bvc.l(sb, this.c, ')');
    }
}
