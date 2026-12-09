package defpackage;

import java.net.URL;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class p66 {
    public final URL a;
    public final LinkedHashMap b;
    public final JSONObject c;

    public p66(URL url, LinkedHashMap linkedHashMap, JSONObject jSONObject) {
        this.a = url;
        this.b = linkedHashMap;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p66)) {
            return false;
        }
        p66 p66Var = (p66) obj;
        return this.a.equals(p66Var.a) && this.b.equals(p66Var.b) && e77.i(this.c, p66Var.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        JSONObject jSONObject = this.c;
        return iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public final String toString() {
        return "HTTPRequest(fullURL=" + this.a + ", headers=" + this.b + ", body=" + this.c + ')';
    }
}
