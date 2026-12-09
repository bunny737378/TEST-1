package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class htb implements d66 {
    public final /* synthetic */ byte a;
    public ArrayList b;

    public htb(JSONArray jSONArray) {
        this.a = (byte) 0;
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new gtb(jSONObjectOptJSONObject));
                }
            }
        }
        this.b = arrayList;
    }

    @Override // defpackage.d66
    public final Object a(Object obj) {
        switch (this.a) {
            case 1:
                return Integer.valueOf(((Number) obj).intValue());
            default:
                return ((x1j) obj).f;
        }
    }

    @Override // defpackage.d66
    public final Iterator b() {
        switch (this.a) {
            case 1:
                break;
        }
        return this.b.iterator();
    }

    public final void c(List list) {
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.b;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.b = arrayList;
        }
        boolean zIsEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.b;
        if (zIsEmpty) {
            arrayList2.addAll(list);
            return;
        }
        int size = arrayList2.size() - 1;
        y1g y1gVar = (y1g) this.b.get(size);
        y1g y1gVar2 = (y1g) list.get(0);
        int i = y1gVar.c;
        int i2 = y1gVar.d;
        int i3 = i + i2;
        int i4 = y1gVar2.c;
        ArrayList arrayList3 = this.b;
        if (i3 != i4) {
            arrayList3.addAll(list);
        } else {
            arrayList3.set(size, new y1g(y1gVar.a, y1gVar.b, i, i2 + y1gVar2.d));
            this.b.addAll(list.subList(1, list.size()));
        }
    }

    public final void d(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c(((xba) it.next()).d());
        }
    }

    public /* synthetic */ htb(ArrayList arrayList, byte b) {
        this.a = b;
        this.b = arrayList;
    }

    public /* synthetic */ htb() {
        this.a = (byte) 3;
    }
}
