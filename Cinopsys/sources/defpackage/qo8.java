package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class qo8 extends ojg implements gt5 {
    public Object A;
    public Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte w = 0;
    public byte x;
    public int y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qo8(jhh jhhVar, int i, String str, Integer num, String str2, ja3 ja3Var) {
        super(1, ja3Var);
        this.B = jhhVar;
        this.y = i;
        this.z = str;
        this.C = num;
        this.D = str2;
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
        return ((qo8) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.D;
        Object obj2 = this.C;
        switch (b) {
            case 0:
                return new qo8(ja3Var, (ep8) obj2, (wh9) obj, this.z);
            default:
                return new qo8((jhh) this.B, this.y, this.z, (Integer) obj2, (String) obj, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0167 A[LOOP:0: B:48:0x0161->B:50:0x0167, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x01cd A[LOOP:1: B:56:0x01c7->B:58:0x01cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int iIntValue;
        Object objS;
        Object objS2;
        Map map;
        Object objE;
        ArrayList arrayList;
        Iterator it;
        Map map2;
        Object objE2;
        ArrayList arrayList2;
        Iterator it2;
        Object objE3;
        pbd pbdVar;
        byte b = this.w;
        Object obj2 = this.D;
        Object obj3 = this.C;
        String str = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                ep8 ep8Var = (ep8) obj3;
                zmh zmhVar = ep8Var.b;
                byte b2 = this.x;
                byte b3 = 3;
                byte b4 = 10;
                if (b2 == 0) {
                    d26.N(obj);
                    Integer numH0 = edg.H0(str);
                    if (numH0 != null) {
                        iIntValue = numH0.intValue();
                        int iOrdinal = ((wh9) obj2).ordinal();
                        if (iOrdinal == 0) {
                            this.y = iIntValue;
                            this.x = (byte) 1;
                            objS = ep8Var.S(x73.q, this);
                            if (objS == jc3Var) {
                                return jc3Var;
                            }
                            map = (Map) objS;
                            String strB0 = ep8Var.b0();
                            this.A = map;
                            this.B = ep8Var;
                            this.y = iIntValue;
                            this.x = (byte) 2;
                            bm2 bm2Var = zmhVar.a;
                            objE = bm2Var.e(qo6.b, "movie/{movie_id}/recommendations", new xn8(iIntValue, strB0, (byte) 9), new ymh(bm2Var, b3), this);
                            if (objE == jc3Var) {
                                return jc3Var;
                            }
                            ep8Var.getClass();
                            List list = ((ekh) ep8.W((pbd) objE, "movie recommendations")).b;
                            arrayList = new ArrayList(rl2.t0(list, 10));
                            it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(wj7.W((yjh) it.next(), map));
                            }
                            return arrayList;
                        }
                        if (iOrdinal == 1) {
                            this.y = iIntValue;
                            this.x = (byte) 3;
                            objS2 = ep8Var.S(x73.t, this);
                            if (objS2 == jc3Var) {
                                return jc3Var;
                            }
                            map2 = (Map) objS2;
                            String strB1 = ep8Var.b0();
                            this.A = map2;
                            this.B = ep8Var;
                            this.y = iIntValue;
                            this.x = (byte) 4;
                            bm2 bm2Var2 = zmhVar.a;
                            objE2 = bm2Var2.e(qo6.b, "tv/{tv_id}/recommendations", new xn8(iIntValue, strB1, b4), new ymh(bm2Var2, (byte) 16), this);
                            if (objE2 == jc3Var) {
                                return jc3Var;
                            }
                            ep8Var.getClass();
                            List list2 = ((hkh) ep8.W((pbd) objE2, "show recommendations")).b;
                            arrayList2 = new ArrayList(rl2.t0(list2, 10));
                            it2 = list2.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(wj7.g0((inh) it2.next(), map2));
                            }
                            return arrayList2;
                        }
                    }
                    return mp4.q;
                }
                if (b2 == 1) {
                    iIntValue = this.y;
                    d26.N(obj);
                    objS = obj;
                    map = (Map) objS;
                    String strB2 = ep8Var.b0();
                    this.A = map;
                    this.B = ep8Var;
                    this.y = iIntValue;
                    this.x = (byte) 2;
                    bm2 bm2Var3 = zmhVar.a;
                    objE = bm2Var3.e(qo6.b, "movie/{movie_id}/recommendations", new xn8(iIntValue, strB2, (byte) 9), new ymh(bm2Var3, b3), this);
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            iIntValue = this.y;
                            d26.N(obj);
                            objS2 = obj;
                            map2 = (Map) objS2;
                            String strB3 = ep8Var.b0();
                            this.A = map2;
                            this.B = ep8Var;
                            this.y = iIntValue;
                            this.x = (byte) 4;
                            bm2 bm2Var4 = zmhVar.a;
                            objE2 = bm2Var4.e(qo6.b, "tv/{tv_id}/recommendations", new xn8(iIntValue, strB3, b4), new ymh(bm2Var4, (byte) 16), this);
                            if (objE2 == jc3Var) {
                                return jc3Var;
                            }
                        } else {
                            if (b2 != 4) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ep8Var = (ep8) this.B;
                            Map map3 = (Map) this.A;
                            d26.N(obj);
                            map2 = map3;
                            objE2 = obj;
                        }
                        ep8Var.getClass();
                        List list3 = ((hkh) ep8.W((pbd) objE2, "show recommendations")).b;
                        arrayList2 = new ArrayList(rl2.t0(list3, 10));
                        it2 = list3.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(wj7.g0((inh) it2.next(), map2));
                        }
                        return arrayList2;
                    }
                    ep8Var = (ep8) this.B;
                    Map map4 = (Map) this.A;
                    d26.N(obj);
                    map = map4;
                    objE = obj;
                }
                ep8Var.getClass();
                List list4 = ((ekh) ep8.W((pbd) objE, "movie recommendations")).b;
                arrayList = new ArrayList(rl2.t0(list4, 10));
                it = list4.iterator();
                while (it.hasNext()) {
                    arrayList.add(wj7.W((yjh) it.next(), map));
                }
                return arrayList;
            default:
                jhh jhhVar = (jhh) this.B;
                byte b5 = this.x;
                if (b5 != 0) {
                    if (b5 == 1) {
                        d26.N(obj);
                        objE3 = obj;
                    } else {
                        if (b5 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        pbdVar = (pbd) this.A;
                        d26.N(obj);
                    }
                    return new ja5(true, new Integer(pbdVar.a));
                }
                d26.N(obj);
                zmh zmhVar2 = jhhVar.a;
                int i = this.y;
                this.x = (byte) 1;
                objE3 = zmh.e(zmhVar2, i, null, this, 6);
                if (objE3 == jc3Var) {
                    return jc3Var;
                }
                pbd pbdVar2 = (pbd) objE3;
                boolean zA = pbdVar2.a();
                int i2 = pbdVar2.a;
                if (!zA) {
                    return new ja5(false, new Integer(i2));
                }
                vjh vjhVar = (vjh) pbdVar2.d;
                if (vjhVar == null) {
                    return new ja5(false, new Integer(i2));
                }
                if (!o7g.r0(vjhVar.i(), (Integer) obj3, vjhVar.b, str)) {
                    vjhVar.i();
                    return new ja5(false, new Integer(404));
                }
                this.A = pbdVar2;
                this.x = (byte) 2;
                Set set = jhh.r;
                if (jhhVar.p(this.y, vjhVar, (String) obj2, "show", this) == jc3Var) {
                    return jc3Var;
                }
                pbdVar = pbdVar2;
                return new ja5(true, new Integer(pbdVar.a));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qo8(ja3 ja3Var, ep8 ep8Var, wh9 wh9Var, String str) {
        super(1, ja3Var);
        this.z = str;
        this.D = wh9Var;
        this.C = ep8Var;
    }
}
