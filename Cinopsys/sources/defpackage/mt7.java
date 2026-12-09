package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class mt7 {
    public final n5g a;
    public final oyc b;

    public mt7() {
        vdb vdbVar = vdb.v;
        vdbVar.getClass();
        n5g n5gVarA = o5g.a(vdbVar);
        this.a = n5gVarA;
        this.b = rn3.s(n5gVarA);
    }

    public final void a(LinkedHashMap linkedHashMap) {
        n5g n5gVar;
        Object value;
        sdb sdbVarBuilder;
        linkedHashMap.getClass();
        if (linkedHashMap.isEmpty()) {
            return;
        }
        do {
            n5gVar = this.a;
            value = n5gVar.getValue();
            sdbVarBuilder = ((tdb) value).builder();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                sdbVarBuilder.put((String) entry.getKey(), ayc.h0((List) entry.getValue()));
            }
        } while (!n5gVar.i(value, sdbVarBuilder.build()));
    }
}
