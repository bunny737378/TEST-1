package defpackage;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class hr6 {
    public final /* synthetic */ byte a;
    public final JSONObject b;

    public /* synthetic */ hr6(JSONObject jSONObject, byte b) {
        this.a = b;
        this.b = jSONObject;
    }

    public final ArrayList a() {
        JSONArray jSONArrayOptJSONArray = this.b.optJSONArray("amr");
        if (jSONArrayOptJSONArray != null) {
            return dq4.G(jSONArrayOptJSONArray);
        }
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                String string = this.b.toString();
                string.getClass();
                return string;
            default:
                return super.toString();
        }
    }
}
