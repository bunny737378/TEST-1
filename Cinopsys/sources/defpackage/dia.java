package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class dia extends ojg implements ut5 {
    public /* synthetic */ Object w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ int y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dia(boolean z, int i, long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = z;
        this.y = i;
        this.z = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        dia diaVar = (dia) v((ja3) obj2, (t3a) obj);
        woi woiVar = woi.a;
        diaVar.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        dia diaVar = new dia(this.x, this.y, this.z, ja3Var);
        diaVar.w = obj;
        return diaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Map mapT;
        t3a t3aVar = (t3a) this.w;
        d26.N(obj);
        qpb qpbVar = yia.s;
        Map mapR0 = ick.r0((String) t3aVar.c(qpbVar));
        boolean z = this.x;
        int i = this.y;
        if (z) {
            Integer num = new Integer(i);
            Long l = new Long(this.z);
            if (mapR0.isEmpty()) {
                Map mapSingletonMap = Collections.singletonMap(num, l);
                mapSingletonMap.getClass();
                mapT = mapSingletonMap;
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap(mapR0);
                linkedHashMap.put(num, l);
                mapT = linkedHashMap;
            }
        } else {
            mapT = jk8.T(new Integer(i), mapR0);
        }
        t3aVar.f(qpbVar, ql2.R0(ql2.n1(mapT.entrySet(), new c49((byte) 8)), ",", null, null, new c7a((byte) 16), 30));
        return woi.a;
    }
}
