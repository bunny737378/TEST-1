package defpackage;

import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class xn extends qgl {
    public final /* synthetic */ byte e;

    public /* synthetic */ xn(byte b) {
        this.e = b;
    }

    @Override // defpackage.qgl
    public final oag J(Map map, JSONObject jSONObject) {
        switch (this.e) {
            case 0:
                List list = (List) map.get(jSONObject.getString("platform_product_identifier"));
                if (list != null) {
                    return (oag) ql2.M0(list);
                }
                return null;
            case 1:
                List list2 = (List) map.get(jSONObject.getString("platform_product_identifier"));
                if (list2 != null) {
                    return (oag) ql2.M0(list2);
                }
                return null;
            default:
                List list3 = (List) map.get(jSONObject.getString("platform_product_identifier"));
                if (list3 != null) {
                    return (oag) ql2.K0(list3);
                }
                return null;
        }
    }
}
