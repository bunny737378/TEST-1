package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ulk extends vlk {
    public final Map b;

    public ulk(rn3 rn3Var, rn3 rn3Var2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        d(linkedHashMap, rn3Var);
        d(linkedHashMap, rn3Var2);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((rkk) entry.getKey()).c) {
                entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
            }
        }
        this.b = Collections.unmodifiableMap(linkedHashMap);
    }

    public static void d(LinkedHashMap linkedHashMap, rn3 rn3Var) {
        for (int i = 0; i < rn3Var.j0(); i++) {
            rkk rkkVarL0 = rn3Var.l0(i);
            Object obj = linkedHashMap.get(rkkVarL0);
            boolean z = rkkVarL0.c;
            Class cls = rkkVarL0.b;
            if (z) {
                List arrayList = (List) obj;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(rkkVarL0, arrayList);
                }
                arrayList.add(cls.cast(rn3Var.n0(i)));
            } else {
                linkedHashMap.put(rkkVarL0, cls.cast(rn3Var.n0(i)));
            }
        }
    }

    @Override // defpackage.vlk
    public final void a(mlk mlkVar, hlk hlkVar) {
        for (Map.Entry entry : this.b.entrySet()) {
            rkk rkkVar = (rkk) entry.getKey();
            Object value = entry.getValue();
            if (rkkVar.c) {
                mlkVar.b(rkkVar, ((List) value).iterator(), hlkVar);
            } else {
                mlkVar.a(rkkVar, value, hlkVar);
            }
        }
    }

    @Override // defpackage.vlk
    public final int b() {
        return this.b.size();
    }

    @Override // defpackage.vlk
    public final Set c() {
        return this.b.keySet();
    }
}
