package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class hld extends ojg implements ut5 {
    public final /* synthetic */ pzi A;
    public final /* synthetic */ byte w;
    public int x;
    public byte y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hld(pzi pziVar, boolean z, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = pziVar;
        this.z = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((hld) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        boolean z = this.z;
        pzi pziVar = this.A;
        switch (b) {
            case 0:
                return new hld((jld) pziVar, z, ja3Var, (byte) 0);
            default:
                return new hld((hwf) pziVar, z, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0103 A[Catch: Exception -> 0x016b, bo6 -> 0x01b5, TryCatch #2 {bo6 -> 0x01b5, Exception -> 0x016b, blocks: (B:9:0x0028, B:29:0x00fd, B:31:0x0103, B:32:0x0106, B:33:0x011d, B:35:0x0123, B:37:0x0134, B:38:0x0138, B:27:0x00e4), top: B:90:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0123 A[Catch: Exception -> 0x016b, bo6 -> 0x01b5, TryCatch #2 {bo6 -> 0x01b5, Exception -> 0x016b, blocks: (B:9:0x0028, B:29:0x00fd, B:31:0x0103, B:32:0x0106, B:33:0x011d, B:35:0x0123, B:37:0x0134, B:38:0x0138, B:27:0x00e4), top: B:90:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0134 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x011d A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int i;
        Object objA;
        Object value;
        Object value2;
        bwf bwfVar;
        Object value3;
        bwf bwfVarA;
        Object objM0;
        int i2;
        Object value4;
        bwf bwfVar2;
        String str;
        String str2;
        boolean z;
        ywf ywfVarM;
        boolean z2;
        Object objT;
        Object value5;
        nxf nxfVar;
        Object value6;
        bwf bwfVar3;
        HashSet hashSet;
        ArrayList arrayList;
        byte b = this.w;
        ?? r2 = "call to 'resume' before 'invoke' with coroutine";
        jc3 jc3Var = jc3.q;
        pzi pziVar = this.A;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                jld jldVar = (jld) pziVar;
                n5g n5gVar = jldVar.f;
                wkd wkdVar = jldVar.b;
                byte b2 = this.y;
                if (b2 != 0) {
                    if (b2 == 1) {
                        i = this.x;
                        d26.N(obj);
                        objA = obj;
                    } else {
                        if (b2 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return woiVar;
                }
                d26.N(obj);
                i = jldVar.j + 1;
                jldVar.j = i;
                mmd mmdVar = jldVar.c;
                String str3 = wkdVar.a;
                this.x = i;
                this.y = (byte) 1;
                objA = mmdVar.a.a(str3, this);
                if (objA == jc3Var) {
                    return jc3Var;
                }
                yld yldVar = (yld) objA;
                if (yldVar == null) {
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, ald.a((ald) value, null, null, null, null, false, null, false, false, false, false, 0, false, false, true, null, 24511)));
                } else {
                    String str4 = yldVar.f;
                    String str5 = yldVar.g;
                    jldVar.h = yldVar;
                    while (true) {
                        Object value7 = n5gVar.getValue();
                        ald aldVar = (ald) value7;
                        String str6 = wkdVar.a;
                        String str7 = yldVar.e;
                        mx6 mx6VarH0 = ayc.h0(fcb.y(str4, str5, yldVar.h));
                        Set set = gmd.a;
                        str4.getClass();
                        boolean z3 = gmd.h(str4, str5, "") != null;
                        boolean z4 = this.z;
                        String str8 = str4;
                        if (n5gVar.i(value7, ald.a(aldVar, str6, str7, str8, mx6VarH0, z3, null, !z4, false, z4, false, 0, false, false, false, null, 18080))) {
                            this.x = i;
                            this.y = (byte) 2;
                            if (jldVar.f(yldVar, i, this) == jc3Var) {
                                return jc3Var;
                            }
                        } else {
                            str4 = str8;
                        }
                    }
                }
                return woiVar;
            default:
                hwf hwfVar = (hwf) pziVar;
                ef8 ef8Var = hwfVar.e;
                uvf uvfVar = hwfVar.b;
                qxf qxfVar = hwfVar.c;
                n5g n5gVar2 = hwfVar.f;
                byte b3 = this.y;
                try {
                    if (b3 != 0) {
                        if (b3 == 1) {
                            int i3 = this.x;
                            d26.N(obj);
                            objM0 = obj;
                            i2 = i3;
                        } else {
                            if (b3 != 2) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            int i4 = this.x;
                            d26.N(obj);
                            objT = obj;
                            r2 = i4;
                        }
                        nxfVar = (nxf) objT;
                        if (r2 == hwfVar.j) {
                            hwfVar.i = 2;
                            do {
                                value6 = n5gVar2.getValue();
                                bwfVar3 = (bwf) value6;
                                List list = nxfVar.a;
                                hashSet = new HashSet();
                                arrayList = new ArrayList();
                                for (Object obj2 : list) {
                                    if (hashSet.add(((vwf) obj2).a())) {
                                        arrayList.add(obj2);
                                    }
                                }
                            } while (!n5gVar2.i(value6, bwf.a(bwfVar3, null, null, false, null, null, 0, null, ayc.h0(arrayList), false, false, false, nxfVar.c, nxfVar.d, false, false, false, null, 123519)));
                        }
                        return woiVar;
                    }
                    d26.N(obj);
                    int i5 = hwfVar.j + 1;
                    hwfVar.j = i5;
                    String str9 = uvfVar.a;
                    this.x = i5;
                    this.y = (byte) 1;
                    objM0 = leg.M0(this, new sse(str9, ja3Var, (byte) 13), qxfVar.a.a, true, false);
                    i2 = i5;
                    if (objM0 == jc3Var) {
                        return jc3Var;
                    }
                    jwf jwfVar = (jwf) objM0;
                    if (jwfVar == null) {
                        do {
                            value5 = n5gVar2.getValue();
                        } while (!n5gVar2.i(value5, bwf.a((bwf) value5, null, null, false, null, null, 0, null, null, false, false, false, false, 0, false, false, true, null, 98047)));
                    } else {
                        hwfVar.h = jwfVar;
                        do {
                            value4 = n5gVar2.getValue();
                            bwfVar2 = (bwf) value4;
                            str = uvfVar.a;
                            str2 = jwfVar.e;
                            z = jwfVar.c == null;
                            String str10 = jwfVar.i;
                            ywf.t.getClass();
                            ywfVarM = okb.m(str10);
                            z2 = this.z;
                        } while (!n5gVar2.i(value4, hwf.f(bwf.a(bwfVar2, str, str2, z, ywfVarM, null, 0, null, null, !z2, false, z2, false, 0, false, false, false, null, 72432), jwfVar)));
                        this.x = i2;
                        this.y = (byte) 2;
                        objT = i53.T(qxfVar.e, new ts3(jwfVar, qxfVar, 1, 30, null, (byte) 4), this);
                        r2 = i2;
                        if (objT == jc3Var) {
                            return jc3Var;
                        }
                        nxfVar = (nxf) objT;
                        if (r2 == hwfVar.j) {
                            hwfVar.i = 2;
                            do {
                                value6 = n5gVar2.getValue();
                                bwfVar3 = (bwf) value6;
                                List list2 = nxfVar.a;
                                hashSet = new HashSet();
                                arrayList = new ArrayList();
                                while (r5.hasNext()) {
                                    if (hashSet.add(((vwf) obj2).a())) {
                                        arrayList.add(obj2);
                                    }
                                }
                            } while (!n5gVar2.i(value6, bwf.a(bwfVar3, null, null, false, null, null, 0, null, ayc.h0(arrayList), false, false, false, nxfVar.c, nxfVar.d, false, false, false, null, 123519)));
                        }
                    }
                } catch (bo6 e) {
                    pbd pbdVar = e.q;
                    leg.X0(ef8Var.a, null, bjb.C(pbdVar.a, "load failed http "), false);
                    if (r2 == hwfVar.j) {
                        do {
                            value3 = n5gVar2.getValue();
                            bwf bwfVar4 = (bwf) value3;
                            int i6 = pbdVar.a;
                            bwfVarA = (i6 != 429 && 400 <= i6 && i6 < 500) ? bwf.a(bwfVar4, null, null, false, null, null, 0, null, null, false, false, false, false, 0, false, true, false, null, 113407) : bwf.a(bwfVar4, null, null, false, null, null, 0, null, null, false, false, false, false, 0, ((k0) bwfVar4.h).isEmpty(), false, false, null, 121599);
                        } while (!n5gVar2.i(value3, bwfVarA));
                    }
                } catch (Exception e2) {
                    leg.X0(ef8Var.a, null, bjb.p("load failed: ", e2.getMessage()), false);
                    if (r2 == hwfVar.j) {
                        do {
                            value2 = n5gVar2.getValue();
                            bwfVar = (bwf) value2;
                        } while (!n5gVar2.i(value2, bwf.a(bwfVar, null, null, false, null, null, 0, null, null, false, false, false, false, 0, ((k0) bwfVar.h).isEmpty(), false, false, null, 121599)));
                    }
                }
                return woiVar;
        }
    }
}
