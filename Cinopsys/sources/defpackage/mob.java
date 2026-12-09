package defpackage;

import java.util.LinkedHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class mob {
    public final pl3 a;
    public final LinkedHashMap b;
    public final JSONObject c;

    public mob(pl3 pl3Var, LinkedHashMap linkedHashMap, JSONObject jSONObject) {
        jSONObject.getClass();
        this.a = pl3Var;
        this.b = linkedHashMap;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mob)) {
            return false;
        }
        mob mobVar = (mob) obj;
        return this.a.equals(mobVar.a) && e77.i(this.b, mobVar.b) && e77.i(this.c, mobVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        LinkedHashMap linkedHashMap = this.b;
        return this.c.hashCode() + ((iHashCode + (linkedHashMap == null ? 0 : linkedHashMap.hashCode())) * 31);
    }

    public final String toString() {
        return "PostReceiptResponse(customerInfo=" + this.a + ", productInfoByProductId=" + this.b + ", body=" + this.c + ')';
    }
}
