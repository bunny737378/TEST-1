package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class eo8 extends ojg implements gt5 {
    public byte A;
    public final /* synthetic */ ep8 B;
    public final /* synthetic */ LinkedHashMap C;
    public final /* synthetic */ boolean D;
    public final /* synthetic */ byte w;
    public Map x;
    public ep8 y;
    public ep8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eo8(ep8 ep8Var, LinkedHashMap linkedHashMap, boolean z, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.B = ep8Var;
        this.C = linkedHashMap;
        this.D = z;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((eo8) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new eo8(this.B, this.C, this.D, ja3Var, (byte) 0);
            default:
                return new eo8(this.B, this.C, this.D, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0095 A[LOOP:0: B:20:0x008f->B:22:0x0095, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0137 A[LOOP:1: B:41:0x0131->B:43:0x0137, LOOP_END] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objS;
        String str;
        Object objE;
        ep8 ep8Var;
        Map map;
        ArrayList arrayList;
        Iterator it;
        Object objS2;
        Object objE2;
        ep8 ep8Var2;
        Map map2;
        ArrayList arrayList2;
        Iterator it2;
        byte b = this.w;
        boolean z = this.D;
        LinkedHashMap linkedHashMap = this.C;
        jc3 jc3Var = jc3.q;
        ep8 ep8Var3 = this.B;
        switch (b) {
            case 0:
                byte b2 = this.A;
                if (b2 != 0) {
                    if (b2 == 1) {
                        d26.N(obj);
                        objS = obj;
                    } else {
                        if (b2 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ep8 ep8Var4 = this.z;
                        ep8 ep8Var5 = this.y;
                        map = this.x;
                        d26.N(obj);
                        ep8Var = ep8Var4;
                        ep8Var3 = ep8Var5;
                        objE = obj;
                    }
                    ep8Var.getClass();
                    ekh ekhVar = (ekh) ep8.W((pbd) objE, "discover movies");
                    List list = ekhVar.b;
                    ep8Var3.getClass();
                    arrayList = new ArrayList(rl2.t0(list, 10));
                    it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(wj7.W((yjh) it.next(), map));
                    }
                    return new o73(arrayList, ep8.V(list.size(), ekhVar.a, ekhVar.c, ekhVar.d));
                }
                d26.N(obj);
                this.A = (byte) 1;
                objS = ep8Var3.S(x73.q, this);
                if (objS == jc3Var) {
                    return jc3Var;
                }
                Map map3 = (Map) objS;
                zmh zmhVar = ep8Var3.b;
                str = z ? "no-cache" : null;
                this.x = map3;
                this.y = ep8Var3;
                this.z = ep8Var3;
                this.A = (byte) 2;
                bm2 bm2Var = zmhVar.a;
                objE = bm2Var.e(qo6.b, "discover/movie", new xmh(linkedHashMap, str, (byte) 0), new dff(bm2Var, (byte) 23), this);
                if (objE == jc3Var) {
                    return jc3Var;
                }
                ep8Var = ep8Var3;
                map = map3;
                ep8Var.getClass();
                ekh ekhVar2 = (ekh) ep8.W((pbd) objE, "discover movies");
                List list2 = ekhVar2.b;
                ep8Var3.getClass();
                arrayList = new ArrayList(rl2.t0(list2, 10));
                it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(wj7.W((yjh) it.next(), map));
                }
                return new o73(arrayList, ep8.V(list2.size(), ekhVar2.a, ekhVar2.c, ekhVar2.d));
            default:
                byte b3 = this.A;
                if (b3 != 0) {
                    if (b3 == 1) {
                        d26.N(obj);
                        objS2 = obj;
                    } else {
                        if (b3 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ep8 ep8Var6 = this.z;
                        ep8 ep8Var7 = this.y;
                        map2 = this.x;
                        d26.N(obj);
                        ep8Var2 = ep8Var6;
                        ep8Var3 = ep8Var7;
                        objE2 = obj;
                    }
                    ep8Var2.getClass();
                    hkh hkhVar = (hkh) ep8.W((pbd) objE2, "discover shows");
                    List list3 = hkhVar.b;
                    ep8Var3.getClass();
                    arrayList2 = new ArrayList(rl2.t0(list3, 10));
                    it2 = list3.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(wj7.g0((inh) it2.next(), map2));
                    }
                    return new o73(arrayList2, ep8.V(list3.size(), hkhVar.a, hkhVar.c, hkhVar.d));
                }
                d26.N(obj);
                this.A = (byte) 1;
                objS2 = ep8Var3.S(x73.t, this);
                if (objS2 == jc3Var) {
                    return jc3Var;
                }
                Map map4 = (Map) objS2;
                zmh zmhVar2 = ep8Var3.b;
                str = z ? "no-cache" : null;
                this.x = map4;
                this.y = ep8Var3;
                this.z = ep8Var3;
                this.A = (byte) 2;
                bm2 bm2Var2 = zmhVar2.a;
                objE2 = bm2Var2.e(qo6.b, "discover/tv", new xmh(linkedHashMap, str, (byte) 1), new dff(bm2Var2, (byte) 24), this);
                if (objE2 == jc3Var) {
                    return jc3Var;
                }
                ep8Var2 = ep8Var3;
                map2 = map4;
                ep8Var2.getClass();
                hkh hkhVar2 = (hkh) ep8.W((pbd) objE2, "discover shows");
                List list4 = hkhVar2.b;
                ep8Var3.getClass();
                arrayList2 = new ArrayList(rl2.t0(list4, 10));
                it2 = list4.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(wj7.g0((inh) it2.next(), map2));
                }
                return new o73(arrayList2, ep8.V(list4.size(), hkhVar2.a, hkhVar2.c, hkhVar2.d));
        }
    }
}
