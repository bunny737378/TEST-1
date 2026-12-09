package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ldb extends q3 implements tx6 {
    public final xcb q;

    public ldb(xcb xcbVar) {
        this.q = xcbVar;
    }

    @Override // defpackage.k0
    public final int b() {
        return this.q.t;
    }

    @Override // defpackage.k0, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        xcb xcbVar = this.q;
        Object obj2 = xcbVar.get(key);
        if (obj2 != null) {
            return obj2.equals(entry.getValue());
        }
        return entry.getValue() == null && xcbVar.containsKey(entry.getKey());
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        fii fiiVar = this.q.q;
        hii[] hiiVarArr = new hii[8];
        for (int i = 0; i < 8; i++) {
            hiiVarArr[i] = new jii();
        }
        return new ndb(fiiVar, hiiVarArr);
    }
}
