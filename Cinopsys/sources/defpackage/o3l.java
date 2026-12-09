package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class o3l extends ch8 {
    public final /* synthetic */ c4l g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3l(c4l c4lVar) {
        super(20);
        this.g = c4lVar;
    }

    @Override // defpackage.ch8
    public final Object a(Object obj) throws Throwable {
        LinkedHashMap linkedHashMap;
        String str = (String) obj;
        ual.m(str);
        c4l c4lVar = this.g;
        c4lVar.b0();
        ual.m(str);
        wzk wzkVar = c4lVar.t.u;
        sbl.W(wzkVar);
        qzk qzkVarH0 = wzkVar.h0(str);
        if (qzkVarH0 == null) {
            return null;
        }
        k2l k2lVar = ((f4l) c4lVar.q).x;
        f4l.m(k2lVar);
        k2lVar.F.b("Populate EES config from database on cache miss. appId", str);
        c4lVar.h0(str, c4lVar.i0(str, (byte[]) qzkVarH0.t));
        o3l o3lVar = c4lVar.C;
        synchronized (o3lVar.c) {
            Set setEntrySet = o3lVar.b.a.entrySet();
            setEntrySet.getClass();
            linkedHashMap = new LinkedHashMap(setEntrySet.size());
            Set<Map.Entry> setEntrySet2 = o3lVar.b.a.entrySet();
            setEntrySet2.getClass();
            for (Map.Entry entry : setEntrySet2) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return (muk) linkedHashMap.get(str);
    }
}
