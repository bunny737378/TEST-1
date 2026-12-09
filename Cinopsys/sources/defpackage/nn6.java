package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class nn6 {
    public final LinkedHashMap a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();
    public gt5 d = new mn6(0);
    public boolean e = true;

    public nn6() {
        int i = qkb.a;
    }

    public final void a(wn6 wn6Var, gt5 gt5Var) {
        wn6Var.getClass();
        al0 key = wn6Var.getKey();
        LinkedHashMap linkedHashMap = this.b;
        linkedHashMap.put(wn6Var.getKey(), new gj6((gt5) linkedHashMap.get(key), gt5Var, (byte) 1));
        al0 key2 = wn6Var.getKey();
        LinkedHashMap linkedHashMap2 = this.a;
        if (linkedHashMap2.containsKey(key2)) {
            return;
        }
        linkedHashMap2.put(wn6Var.getKey(), new d2(wn6Var, (byte) 29));
    }
}
