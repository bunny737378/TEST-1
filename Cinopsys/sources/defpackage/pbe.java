package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class pbe extends pzi {
    public final LinkedHashMap b = new LinkedHashMap();

    @Override // defpackage.pzi
    public final void d() {
        LinkedHashMap linkedHashMap = this.b;
        Collection collectionValues = linkedHashMap.values();
        collectionValues.getClass();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((uzi) it.next()).a();
        }
        linkedHashMap.clear();
    }
}
