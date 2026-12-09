package defpackage;

import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class i46 extends qgl {
    @Override // defpackage.qgl
    public final oag J(Map map, JSONObject jSONObject) throws JSONException {
        dfg dfgVarB;
        String string = jSONObject.getString("platform_product_identifier");
        String strOptString = jSONObject.optString("platform_product_plan_identifier");
        strOptString.getClass();
        Object obj = null;
        if (strOptString.length() <= 0) {
            strOptString = null;
        }
        List list = (List) map.get(string);
        if (strOptString == null) {
            if (list == null || list.size() != 1) {
                list = null;
            }
            if (list == null) {
                return null;
            }
            if (((oag) list.get(0)).a() != ntb.INAPP) {
                list = null;
            }
            if (list != null) {
                return (oag) ql2.M0(list);
            }
            return null;
        }
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            efg efgVarG = ((oag) obj2).g();
            if (e77.i((efgVarG == null || (dfgVarB = efgVarG.b()) == null) ? null : dfgVarB.getId(), strOptString)) {
                obj = obj2;
                break;
            }
        }
        return (oag) obj;
    }
}
