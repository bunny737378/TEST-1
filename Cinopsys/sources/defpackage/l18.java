package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class l18 extends ojg implements ut5 {
    public Object A;
    public final /* synthetic */ String B;
    public Object C;
    public Object D;
    public Object E;
    public Object F;
    public final /* synthetic */ Object G;
    public Object H;
    public final /* synthetic */ byte w = 1;
    public az3 x;
    public boolean y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l18(j8i j8iVar, itd itdVar, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.G = itdVar;
        this.H = j8iVar;
        this.B = str;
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
        return ((l18) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        String str = this.B;
        Object obj2 = this.G;
        switch (b) {
            case 0:
                l18 l18Var = new l18(this.y, (d28) obj2, str, ja3Var);
                l18Var.E = obj;
                return l18Var;
            default:
                l18 l18Var2 = new l18((j8i) this.H, (itd) obj2, str, ja3Var);
                l18Var2.A = obj;
                return l18Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0390  */
    /* JADX WARN: Code duplicated, block: B:114:0x0398  */
    /* JADX WARN: Code duplicated, block: B:118:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:127:0x045c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0478  */
    /* JADX WARN: Code duplicated, block: B:133:0x0498  */
    /* JADX WARN: Code duplicated, block: B:135:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:138:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:141:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:144:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:146:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:147:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:150:0x04da  */
    /* JADX WARN: Code duplicated, block: B:153:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:155:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:160:0x058d  */
    /* JADX WARN: Code duplicated, block: B:162:0x0592 A[LOOP:10: B:123:0x03b5->B:162:0x0592, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:166:0x05a0 A[LOOP:8: B:166:0x05a0->B:238:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:169:0x0640 A[LOOP:9: B:169:0x0640->B:240:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:172:0x06e1  */
    /* JADX WARN: Code duplicated, block: B:176:0x070a  */
    /* JADX WARN: Code duplicated, block: B:179:0x071e A[LOOP:3: B:177:0x0718->B:179:0x071e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:185:0x07e9  */
    /* JADX WARN: Code duplicated, block: B:190:0x0807  */
    /* JADX WARN: Code duplicated, block: B:191:0x0809  */
    /* JADX WARN: Code duplicated, block: B:195:0x081b  */
    /* JADX WARN: Code duplicated, block: B:198:0x0826  */
    /* JADX WARN: Code duplicated, block: B:200:0x082b  */
    /* JADX WARN: Code duplicated, block: B:202:0x0831  */
    /* JADX WARN: Code duplicated, block: B:208:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x04b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x04b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x0458 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:38:0x010f  */
    /* JADX WARN: Code duplicated, block: B:42:0x011e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0122  */
    /* JADX WARN: Code duplicated, block: B:45:0x0125  */
    /* JADX WARN: Code duplicated, block: B:47:0x0128  */
    /* JADX WARN: Code duplicated, block: B:48:0x0131  */
    /* JADX WARN: Code duplicated, block: B:55:0x016f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0191  */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        hc3 hc3Var;
        n5g n5gVar;
        Object objC;
        d18 d18Var;
        az3 az3Var;
        Object value;
        Object obj2;
        boolean z;
        az3 az3Var2;
        d18 d18Var2;
        e28 e28Var;
        Object obj3;
        d28 d28Var;
        Object objG;
        az3 az3Var3;
        e28 e28Var2;
        d18 d18Var3;
        Object obj4;
        boolean z2;
        boolean z3;
        az3 az3Var4;
        d18 d18Var4;
        e28 e28Var3;
        Object obj5;
        Object obj6;
        n5g n5gVar2;
        Object value2;
        az3 az3Var5;
        Object objL;
        d28 d28Var2;
        az3 az3Var6;
        Object objT;
        Object value3;
        Object value4;
        Object obj7;
        d18 d18Var5;
        Set set;
        ArrayList arrayList;
        Iterator it;
        boolean zHasNext;
        Object obj8;
        c18 c18Var;
        String str;
        c18 c18VarC;
        c18 c18Var2;
        String str2;
        b18 b18Var;
        b18 b18Var2;
        n5g n5gVar3;
        Object value5;
        Object next;
        c18 c18Var3;
        Object obj9;
        Throwable thA;
        boolean z4;
        Object value6;
        d18 d18Var6;
        String message;
        mx6 mx6Var;
        m48 m48Var;
        Iterator it2;
        Object value7;
        deb debVar;
        String str3;
        List list;
        boolean z5;
        az3 az3VarC;
        az3 az3VarC2;
        Object objC2;
        List<m8i> list2;
        Object objT2;
        az3 az3Var7;
        b3b b3bVar;
        boolean z6;
        List list3;
        Object objT3;
        List list4;
        List list5;
        ArrayList arrayList2;
        ArrayList arrayList3;
        pw7 pw7Var;
        ArrayList arrayListF1;
        int size;
        int i;
        String strK;
        String strK2;
        m8i m8iVar;
        l1i l1iVar;
        hai haiVar;
        String str4;
        String string;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        String str5 = this.B;
        byte b2 = 2;
        Object obj10 = this.G;
        switch (b) {
            case 0:
                boolean z7 = this.y;
                d28 d28Var3 = (d28) obj10;
                LinkedHashMap linkedHashMap = d28Var3.w;
                g38 g38Var = d28Var3.c;
                n5g n5gVar4 = d28Var3.s;
                hc3 hc3Var2 = (hc3) this.E;
                byte b3 = this.z;
                woi woiVar = woi.a;
                if (b3 != 0) {
                    if (b3 == 1) {
                        az3Var = this.x;
                        d18 d18Var7 = (d18) this.C;
                        d26.N(obj);
                        d18Var = d18Var7;
                        g38Var = g38Var;
                        n5gVar = n5gVar4;
                        hc3Var = hc3Var2;
                        objC = obj;
                    } else if (b3 == 2) {
                        e28Var2 = (e28) this.H;
                        d28 d28Var4 = (d28) this.F;
                        Object obj11 = this.D;
                        obj4 = this.A;
                        az3 az3Var8 = this.x;
                        d18 d18Var8 = (d18) this.C;
                        d26.N(obj);
                        d18Var3 = d18Var8;
                        g38Var = g38Var;
                        objG = obj;
                        az3Var3 = az3Var8;
                        n5gVar = n5gVar4;
                        d28Var = d28Var4;
                        obj2 = obj11;
                        hc3Var = hc3Var2;
                        if (((Boolean) objG).booleanValue()) {
                            d18 d18Var9 = d18Var3;
                            e28Var = e28Var2;
                            az3Var = az3Var3;
                            d18Var = d18Var9;
                            obj3 = obj2;
                            obj2 = obj4;
                            z2 = false;
                        } else {
                            d18 d18Var10 = d18Var3;
                            e28Var = e28Var2;
                            az3Var = az3Var3;
                            d18Var = d18Var10;
                            obj3 = obj2;
                            obj2 = obj4;
                            z2 = true;
                        }
                        if (z2) {
                        }
                        az3Var4 = az3Var;
                        d18Var4 = d18Var;
                        e28Var3 = e28Var;
                        obj5 = obj3;
                        obj6 = obj2;
                        n5gVar2 = d28Var.s;
                        while (true) {
                            value2 = n5gVar2.getValue();
                            z = z7;
                            if (n5gVar2.i(value2, d18.a((d18) value2, e28Var3, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, e28Var3.q, e28Var3.r, false, z3, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -2, -182273, 7))) {
                                if (d28Var.u) {
                                    obj2 = obj6;
                                    az3Var5 = az3Var4;
                                } else {
                                    d28Var.u = true;
                                    g38 g38Var2 = d28Var.c;
                                    this.E = hc3Var;
                                    this.C = d18Var4;
                                    this.x = az3Var4;
                                    this.A = obj6;
                                    this.D = obj5;
                                    this.F = d28Var;
                                    this.H = e28Var3;
                                    this.z = (byte) 3;
                                    objL = g38Var2.l(this);
                                    if (objL == jc3Var) {
                                        return jc3Var;
                                    }
                                    d28Var2 = d28Var;
                                    az3Var6 = az3Var4;
                                    obj7 = obj6;
                                    d18Var5 = d18Var4;
                                    set = (Set) objL;
                                    set.getClass();
                                    List listT = wj7.t(false);
                                    arrayList = new ArrayList();
                                    it = listT.iterator();
                                    while (true) {
                                        zHasNext = it.hasNext();
                                        obj8 = obj7;
                                        c18Var = c18.q;
                                        if (zHasNext) {
                                            next = it.next();
                                            Iterator it3 = it;
                                            c18Var3 = (c18) next;
                                            if (c18Var3 != c18Var) {
                                                d28Var2.getClass();
                                                if (!set.contains(d28.z(c18Var3))) {
                                                    arrayList.add(next);
                                                }
                                            } else {
                                                arrayList.add(next);
                                            }
                                            obj7 = obj8;
                                            it = it3;
                                        } else {
                                            str = e28Var3.u;
                                            if (str == null) {
                                                str = "rank";
                                            }
                                            d28Var2.getClass();
                                            c18VarC = d28.C(str);
                                            if (!arrayList.contains(c18VarC)) {
                                                c18VarC = null;
                                            }
                                            if (c18VarC == null) {
                                                c18Var2 = c18Var;
                                            } else {
                                                c18Var2 = c18VarC;
                                            }
                                            str2 = e28Var3.v;
                                            if (str2 == null) {
                                                str2 = "asc";
                                            }
                                            if (e77.i(str2, "asc")) {
                                                b18Var = b18.q;
                                            } else {
                                                b18Var = b18.t;
                                            }
                                            b18Var2 = b18Var;
                                            n5gVar3 = d28Var2.s;
                                            do {
                                                value5 = n5gVar3.getValue();
                                            } while (!n5gVar3.i(value5, d18.a((d18) value5, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, c18Var2, b18Var2, ayc.h0(arrayList), false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -917505, -1, 7)));
                                            obj2 = obj8;
                                            az3Var5 = az3Var6;
                                            d18Var4 = d18Var5;
                                        }
                                    }
                                }
                                az3Var2 = az3Var5;
                                d18Var2 = d18Var4;
                                if (dcd.a(obj2) != null) {
                                    do {
                                        value4 = n5gVar.getValue();
                                    } while (!n5gVar.i(value4, d18.a((d18) value4, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, true, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1, -2049, 7)));
                                }
                                if (az3Var2 == null) {
                                    do {
                                        value3 = n5gVar.getValue();
                                    } while (!n5gVar.i(value3, d18.a((d18) value3, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -140509185, -1, 7)));
                                } else {
                                    this.E = hc3Var;
                                    this.C = d18Var2;
                                    this.x = null;
                                    this.A = null;
                                    this.D = null;
                                    this.F = null;
                                    this.H = null;
                                    this.z = (byte) 4;
                                    objT = az3Var2.T(this);
                                    if (objT == jc3Var) {
                                        return jc3Var;
                                    }
                                    obj9 = ((dcd) objT).q;
                                    ick.O(hc3Var.i());
                                    thA = dcd.a(obj9);
                                    if (thA == null) {
                                        m48Var = (m48) obj9;
                                        LinkedHashMap linkedHashMap2 = d28Var3.v;
                                        it2 = linkedHashMap.values().iterator();
                                        while (it2.hasNext()) {
                                            ((u97) it2.next()).l(null);
                                        }
                                        linkedHashMap.clear();
                                        linkedHashMap2.clear();
                                        z68 z68Var = d18Var2.o;
                                        List list6 = m48Var.a;
                                        b3b b3bVar2 = m48Var.b;
                                        linkedHashMap2.put(z68Var, new g18(b3bVar2.a, list6, b3bVar2.b()));
                                        do {
                                            value7 = n5gVar.getValue();
                                            debVar = deb.v;
                                        } while (!n5gVar.i(value7, d18.a((d18) value7, null, null, null, null, null, null, null, debVar, debVar, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -140509569, -1, 7)));
                                        d28Var3.n(d18Var2.o);
                                        if (!z) {
                                            list = m48Var.a;
                                            this.E = null;
                                            this.C = null;
                                            this.x = null;
                                            this.A = null;
                                            this.D = null;
                                            this.F = null;
                                            this.z = (byte) 5;
                                            if (g38Var.t(this, str3, list) == jc3Var) {
                                                return jc3Var;
                                            }
                                        }
                                    } else {
                                        if (!z) {
                                        }
                                        do {
                                            value6 = n5gVar.getValue();
                                            d18Var6 = (d18) value6;
                                            if (z4) {
                                                message = d18Var6.B;
                                            } else {
                                                message = thA.getMessage();
                                                if (message == null) {
                                                    message = "Failed to load list";
                                                }
                                            }
                                        } while (!n5gVar.i(value6, d18.a(d18Var6, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, message, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -140509185, -1, 7)));
                                    }
                                }
                            } else {
                                z7 = z;
                            }
                        }
                    } else if (b3 == 3) {
                        e28Var3 = (e28) this.H;
                        d28Var2 = (d28) this.F;
                        obj6 = this.A;
                        az3 az3Var9 = this.x;
                        d18Var4 = (d18) this.C;
                        d26.N(obj);
                        z = z7;
                        g38Var = g38Var;
                        n5gVar = n5gVar4;
                        objL = obj;
                        az3Var6 = az3Var9;
                        hc3Var = hc3Var2;
                        obj7 = obj6;
                        d18Var5 = d18Var4;
                        set = (Set) objL;
                        set.getClass();
                        List listT2 = wj7.t(false);
                        arrayList = new ArrayList();
                        it = listT2.iterator();
                        while (true) {
                            zHasNext = it.hasNext();
                            obj8 = obj7;
                            c18Var = c18.q;
                            if (zHasNext) {
                                next = it.next();
                                Iterator it4 = it;
                                c18Var3 = (c18) next;
                                if (c18Var3 != c18Var) {
                                    d28Var2.getClass();
                                    if (!set.contains(d28.z(c18Var3))) {
                                        arrayList.add(next);
                                    }
                                } else {
                                    arrayList.add(next);
                                }
                                obj7 = obj8;
                                it = it4;
                            } else {
                                str = e28Var3.u;
                                if (str == null) {
                                    str = "rank";
                                }
                                d28Var2.getClass();
                                c18VarC = d28.C(str);
                                if (!arrayList.contains(c18VarC)) {
                                    c18VarC = null;
                                }
                                if (c18VarC == null) {
                                    c18Var2 = c18Var;
                                } else {
                                    c18Var2 = c18VarC;
                                }
                                str2 = e28Var3.v;
                                if (str2 == null) {
                                    str2 = "asc";
                                }
                                if (e77.i(str2, "asc")) {
                                    b18Var = b18.q;
                                } else {
                                    b18Var = b18.t;
                                }
                                b18Var2 = b18Var;
                                n5gVar3 = d28Var2.s;
                                do {
                                    value5 = n5gVar3.getValue();
                                } while (!n5gVar3.i(value5, d18.a((d18) value5, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, c18Var2, b18Var2, ayc.h0(arrayList), false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -917505, -1, 7)));
                                obj2 = obj8;
                                az3Var5 = az3Var6;
                                d18Var4 = d18Var5;
                                az3Var2 = az3Var5;
                                d18Var2 = d18Var4;
                                if (dcd.a(obj2) != null) {
                                    do {
                                        value4 = n5gVar.getValue();
                                    } while (!n5gVar.i(value4, d18.a((d18) value4, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, true, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1, -2049, 7)));
                                }
                                if (az3Var2 == null) {
                                    do {
                                        value3 = n5gVar.getValue();
                                    } while (!n5gVar.i(value3, d18.a((d18) value3, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -140509185, -1, 7)));
                                } else {
                                    this.E = hc3Var;
                                    this.C = d18Var2;
                                    this.x = null;
                                    this.A = null;
                                    this.D = null;
                                    this.F = null;
                                    this.H = null;
                                    this.z = (byte) 4;
                                    objT = az3Var2.T(this);
                                    if (objT == jc3Var) {
                                        return jc3Var;
                                    }
                                    obj9 = ((dcd) objT).q;
                                    ick.O(hc3Var.i());
                                    thA = dcd.a(obj9);
                                    if (thA == null) {
                                        m48Var = (m48) obj9;
                                        LinkedHashMap linkedHashMap3 = d28Var3.v;
                                        it2 = linkedHashMap.values().iterator();
                                        while (it2.hasNext()) {
                                            ((u97) it2.next()).l(null);
                                        }
                                        linkedHashMap.clear();
                                        linkedHashMap3.clear();
                                        z68 z68Var2 = d18Var2.o;
                                        List list7 = m48Var.a;
                                        b3b b3bVar3 = m48Var.b;
                                        linkedHashMap3.put(z68Var2, new g18(b3bVar3.a, list7, b3bVar3.b()));
                                        do {
                                            value7 = n5gVar.getValue();
                                            debVar = deb.v;
                                        } while (!n5gVar.i(value7, d18.a((d18) value7, null, null, null, null, null, null, null, debVar, debVar, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -140509569, -1, 7)));
                                        d28Var3.n(d18Var2.o);
                                        if (!z) {
                                            list = m48Var.a;
                                            this.E = null;
                                            this.C = null;
                                            this.x = null;
                                            this.A = null;
                                            this.D = null;
                                            this.F = null;
                                            this.z = (byte) 5;
                                            if (g38Var.t(this, str3, list) == jc3Var) {
                                                return jc3Var;
                                            }
                                        }
                                    } else {
                                        if (!z) {
                                        }
                                        do {
                                            value6 = n5gVar.getValue();
                                            d18Var6 = (d18) value6;
                                            if (z4) {
                                                message = d18Var6.B;
                                            } else {
                                                message = thA.getMessage();
                                                if (message == null) {
                                                    message = "Failed to load list";
                                                }
                                            }
                                        } while (!n5gVar.i(value6, d18.a(d18Var6, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, message, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -140509185, -1, 7)));
                                    }
                                }
                            }
                        }
                    } else if (b3 == 4) {
                        d18Var2 = (d18) this.C;
                        d26.N(obj);
                        z = z7;
                        g38Var = g38Var;
                        n5gVar = n5gVar4;
                        hc3Var = hc3Var2;
                        objT = obj;
                        obj9 = ((dcd) objT).q;
                        ick.O(hc3Var.i());
                        thA = dcd.a(obj9);
                        if (thA == null) {
                            m48Var = (m48) obj9;
                            LinkedHashMap linkedHashMap4 = d28Var3.v;
                            it2 = linkedHashMap.values().iterator();
                            while (it2.hasNext()) {
                                ((u97) it2.next()).l(null);
                            }
                            linkedHashMap.clear();
                            linkedHashMap4.clear();
                            z68 z68Var3 = d18Var2.o;
                            List list8 = m48Var.a;
                            b3b b3bVar4 = m48Var.b;
                            linkedHashMap4.put(z68Var3, new g18(b3bVar4.a, list8, b3bVar4.b()));
                            do {
                                value7 = n5gVar.getValue();
                                debVar = deb.v;
                            } while (!n5gVar.i(value7, d18.a((d18) value7, null, null, null, null, null, null, null, debVar, debVar, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -140509569, -1, 7)));
                            d28Var3.n(d18Var2.o);
                            if (!z && (str3 = d28Var3.p) != null) {
                                list = m48Var.a;
                                this.E = null;
                                this.C = null;
                                this.x = null;
                                this.A = null;
                                this.D = null;
                                this.F = null;
                                this.z = (byte) 5;
                                if (g38Var.t(this, str3, list) == jc3Var) {
                                    return jc3Var;
                                }
                            }
                        } else {
                            if (!z && (mx6Var = ((d18) n5gVar.getValue()).b) != null) {
                                z4 = mx6Var.isEmpty() ^ true;
                            }
                            do {
                                value6 = n5gVar.getValue();
                                d18Var6 = (d18) value6;
                                if (z4) {
                                    message = d18Var6.B;
                                } else {
                                    message = thA.getMessage();
                                    if (message == null) {
                                        message = "Failed to load list";
                                    }
                                }
                            } while (!n5gVar.i(value6, d18.a(d18Var6, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, message, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -140509185, -1, 7)));
                        }
                    } else {
                        if (b3 != 5) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return woiVar;
                }
                d26.N(obj);
                if (!z7) {
                    do {
                        value = n5gVar4.getValue();
                    } while (!n5gVar4.i(value, d18.a((d18) value, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, true, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -136314881, -1, 7)));
                }
                d18 d18Var11 = (d18) n5gVar4.getValue();
                String strB = d28.B(d18Var11.o);
                String strZ = d28.z(d18Var11.r);
                String strA = d28.A(d18Var11.s);
                az3 az3VarC3 = null;
                az3 az3VarC4 = i53.c(hc3Var2, null, new j18(d28Var3, str5, az3VarC3, b2), 3);
                if (d18Var11.Y != null) {
                    n5gVar = n5gVar4;
                    hc3Var = hc3Var2;
                } else {
                    hc3Var = hc3Var2;
                    n5gVar = n5gVar4;
                    az3VarC3 = i53.c(hc3Var, null, new ha(d28Var3, this.B, strB, strZ, strA, null, (byte) 12), 3);
                }
                this.E = hc3Var;
                this.C = d18Var11;
                this.x = az3VarC3;
                this.z = (byte) 1;
                objC = az3VarC4.C(this);
                if (objC == jc3Var) {
                    return jc3Var;
                }
                az3 az3Var10 = az3VarC3;
                d18Var = d18Var11;
                az3Var = az3Var10;
                obj2 = ((dcd) objC).q;
                if (obj2 instanceof acd) {
                    z = z7;
                    az3Var2 = az3Var;
                    d18Var2 = d18Var;
                } else {
                    e28Var = (e28) obj2;
                    if (d28Var3.o == null && !e28Var.i && !e28Var.j) {
                        gw0 gw0Var = d28Var3.h;
                        wv0 wv0Var = d28Var3.b;
                        Set set2 = gw0.b;
                        if (gw0Var.b(wv0Var, ty1.M, null)) {
                            String str6 = e28Var.b;
                            if (str6 != null) {
                                this.E = hc3Var;
                                this.C = d18Var;
                                this.x = az3Var;
                                this.A = obj2;
                                this.D = obj2;
                                this.F = d28Var3;
                                this.H = e28Var;
                                this.z = (byte) 2;
                                objG = g38Var.g(str6, this);
                                if (objG == jc3Var) {
                                    return jc3Var;
                                }
                                d18 d18Var12 = d18Var;
                                az3Var3 = az3Var;
                                e28Var2 = e28Var;
                                d18Var3 = d18Var12;
                                obj4 = obj2;
                                d28Var = d28Var3;
                                if (((Boolean) objG).booleanValue()) {
                                    d18 d18Var13 = d18Var3;
                                    e28Var = e28Var2;
                                    az3Var = az3Var3;
                                    d18Var = d18Var13;
                                    obj3 = obj2;
                                    obj2 = obj4;
                                    z2 = true;
                                } else {
                                    d18 d18Var14 = d18Var3;
                                    e28Var = e28Var2;
                                    az3Var = az3Var3;
                                    d18Var = d18Var14;
                                    obj3 = obj2;
                                    obj2 = obj4;
                                }
                                z3 = z2;
                                az3Var4 = az3Var;
                                d18Var4 = d18Var;
                                e28Var3 = e28Var;
                                obj5 = obj3;
                                obj6 = obj2;
                                n5gVar2 = d28Var.s;
                                while (true) {
                                    value2 = n5gVar2.getValue();
                                    z = z7;
                                    if (n5gVar2.i(value2, d18.a((d18) value2, e28Var3, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, e28Var3.q, e28Var3.r, false, z3, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -2, -182273, 7))) {
                                        if (d28Var.u) {
                                            d28Var.u = true;
                                            g38 g38Var3 = d28Var.c;
                                            this.E = hc3Var;
                                            this.C = d18Var4;
                                            this.x = az3Var4;
                                            this.A = obj6;
                                            this.D = obj5;
                                            this.F = d28Var;
                                            this.H = e28Var3;
                                            this.z = (byte) 3;
                                            objL = g38Var3.l(this);
                                            if (objL == jc3Var) {
                                                return jc3Var;
                                            }
                                            d28Var2 = d28Var;
                                            az3Var6 = az3Var4;
                                            obj7 = obj6;
                                            d18Var5 = d18Var4;
                                            set = (Set) objL;
                                            set.getClass();
                                            List listT3 = wj7.t(false);
                                            arrayList = new ArrayList();
                                            it = listT3.iterator();
                                            while (true) {
                                                zHasNext = it.hasNext();
                                                obj8 = obj7;
                                                c18Var = c18.q;
                                                if (zHasNext) {
                                                    next = it.next();
                                                    Iterator it5 = it;
                                                    c18Var3 = (c18) next;
                                                    if (c18Var3 != c18Var) {
                                                        d28Var2.getClass();
                                                        if (!set.contains(d28.z(c18Var3))) {
                                                            arrayList.add(next);
                                                        }
                                                    } else {
                                                        arrayList.add(next);
                                                    }
                                                    obj7 = obj8;
                                                    it = it5;
                                                } else {
                                                    str = e28Var3.u;
                                                    if (str == null) {
                                                        str = "rank";
                                                    }
                                                    d28Var2.getClass();
                                                    c18VarC = d28.C(str);
                                                    if (!arrayList.contains(c18VarC)) {
                                                        c18VarC = null;
                                                    }
                                                    if (c18VarC == null) {
                                                        c18Var2 = c18Var;
                                                    } else {
                                                        c18Var2 = c18VarC;
                                                    }
                                                    str2 = e28Var3.v;
                                                    if (str2 == null) {
                                                        str2 = "asc";
                                                    }
                                                    if (e77.i(str2, "asc")) {
                                                        b18Var = b18.q;
                                                    } else {
                                                        b18Var = b18.t;
                                                    }
                                                    b18Var2 = b18Var;
                                                    n5gVar3 = d28Var2.s;
                                                    do {
                                                        value5 = n5gVar3.getValue();
                                                    } while (!n5gVar3.i(value5, d18.a((d18) value5, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, c18Var2, b18Var2, ayc.h0(arrayList), false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -917505, -1, 7)));
                                                    obj2 = obj8;
                                                    az3Var5 = az3Var6;
                                                    d18Var4 = d18Var5;
                                                }
                                            }
                                        } else {
                                            obj2 = obj6;
                                            az3Var5 = az3Var4;
                                        }
                                        az3Var2 = az3Var5;
                                        d18Var2 = d18Var4;
                                    } else {
                                        z7 = z;
                                    }
                                }
                            } else {
                                obj3 = obj2;
                                d28Var = d28Var3;
                            }
                            z2 = false;
                            if (z2) {
                            }
                            az3Var4 = az3Var;
                            d18Var4 = d18Var;
                            e28Var3 = e28Var;
                            obj5 = obj3;
                            obj6 = obj2;
                            n5gVar2 = d28Var.s;
                            while (true) {
                                value2 = n5gVar2.getValue();
                                z = z7;
                                if (n5gVar2.i(value2, d18.a((d18) value2, e28Var3, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, e28Var3.q, e28Var3.r, false, z3, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -2, -182273, 7))) {
                                    if (d28Var.u) {
                                        d28Var.u = true;
                                        g38 g38Var4 = d28Var.c;
                                        this.E = hc3Var;
                                        this.C = d18Var4;
                                        this.x = az3Var4;
                                        this.A = obj6;
                                        this.D = obj5;
                                        this.F = d28Var;
                                        this.H = e28Var3;
                                        this.z = (byte) 3;
                                        objL = g38Var4.l(this);
                                        if (objL == jc3Var) {
                                            return jc3Var;
                                        }
                                        d28Var2 = d28Var;
                                        az3Var6 = az3Var4;
                                        obj7 = obj6;
                                        d18Var5 = d18Var4;
                                        set = (Set) objL;
                                        set.getClass();
                                        List listT4 = wj7.t(false);
                                        arrayList = new ArrayList();
                                        it = listT4.iterator();
                                        while (true) {
                                            zHasNext = it.hasNext();
                                            obj8 = obj7;
                                            c18Var = c18.q;
                                            if (zHasNext) {
                                                next = it.next();
                                                Iterator it6 = it;
                                                c18Var3 = (c18) next;
                                                if (c18Var3 != c18Var) {
                                                    d28Var2.getClass();
                                                    if (!set.contains(d28.z(c18Var3))) {
                                                        arrayList.add(next);
                                                    }
                                                } else {
                                                    arrayList.add(next);
                                                }
                                                obj7 = obj8;
                                                it = it6;
                                            } else {
                                                str = e28Var3.u;
                                                if (str == null) {
                                                    str = "rank";
                                                }
                                                d28Var2.getClass();
                                                c18VarC = d28.C(str);
                                                if (!arrayList.contains(c18VarC)) {
                                                    c18VarC = null;
                                                }
                                                if (c18VarC == null) {
                                                    c18Var2 = c18Var;
                                                } else {
                                                    c18Var2 = c18VarC;
                                                }
                                                str2 = e28Var3.v;
                                                if (str2 == null) {
                                                    str2 = "asc";
                                                }
                                                if (e77.i(str2, "asc")) {
                                                    b18Var = b18.q;
                                                } else {
                                                    b18Var = b18.t;
                                                }
                                                b18Var2 = b18Var;
                                                n5gVar3 = d28Var2.s;
                                                do {
                                                    value5 = n5gVar3.getValue();
                                                } while (!n5gVar3.i(value5, d18.a((d18) value5, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, c18Var2, b18Var2, ayc.h0(arrayList), false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -917505, -1, 7)));
                                                obj2 = obj8;
                                                az3Var5 = az3Var6;
                                                d18Var4 = d18Var5;
                                            }
                                        }
                                    } else {
                                        obj2 = obj6;
                                        az3Var5 = az3Var4;
                                    }
                                    az3Var2 = az3Var5;
                                    d18Var2 = d18Var4;
                                } else {
                                    z7 = z;
                                }
                            }
                        }
                        az3Var4 = az3Var;
                        d18Var4 = d18Var;
                        e28Var3 = e28Var;
                        obj5 = obj3;
                        obj6 = obj2;
                        n5gVar2 = d28Var.s;
                        while (true) {
                            value2 = n5gVar2.getValue();
                            z = z7;
                            if (n5gVar2.i(value2, d18.a((d18) value2, e28Var3, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, e28Var3.q, e28Var3.r, false, z3, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -2, -182273, 7))) {
                                if (d28Var.u) {
                                    d28Var.u = true;
                                    g38 g38Var5 = d28Var.c;
                                    this.E = hc3Var;
                                    this.C = d18Var4;
                                    this.x = az3Var4;
                                    this.A = obj6;
                                    this.D = obj5;
                                    this.F = d28Var;
                                    this.H = e28Var3;
                                    this.z = (byte) 3;
                                    objL = g38Var5.l(this);
                                    if (objL == jc3Var) {
                                        return jc3Var;
                                    }
                                    d28Var2 = d28Var;
                                    az3Var6 = az3Var4;
                                    obj7 = obj6;
                                    d18Var5 = d18Var4;
                                    set = (Set) objL;
                                    set.getClass();
                                    List listT5 = wj7.t(false);
                                    arrayList = new ArrayList();
                                    it = listT5.iterator();
                                    while (true) {
                                        zHasNext = it.hasNext();
                                        obj8 = obj7;
                                        c18Var = c18.q;
                                        if (zHasNext) {
                                            next = it.next();
                                            Iterator it7 = it;
                                            c18Var3 = (c18) next;
                                            if (c18Var3 != c18Var) {
                                                d28Var2.getClass();
                                                if (!set.contains(d28.z(c18Var3))) {
                                                    arrayList.add(next);
                                                }
                                            } else {
                                                arrayList.add(next);
                                            }
                                            obj7 = obj8;
                                            it = it7;
                                        } else {
                                            str = e28Var3.u;
                                            if (str == null) {
                                                str = "rank";
                                            }
                                            d28Var2.getClass();
                                            c18VarC = d28.C(str);
                                            if (!arrayList.contains(c18VarC)) {
                                                c18VarC = null;
                                            }
                                            if (c18VarC == null) {
                                                c18Var2 = c18Var;
                                            } else {
                                                c18Var2 = c18VarC;
                                            }
                                            str2 = e28Var3.v;
                                            if (str2 == null) {
                                                str2 = "asc";
                                            }
                                            if (e77.i(str2, "asc")) {
                                                b18Var = b18.q;
                                            } else {
                                                b18Var = b18.t;
                                            }
                                            b18Var2 = b18Var;
                                            n5gVar3 = d28Var2.s;
                                            do {
                                                value5 = n5gVar3.getValue();
                                            } while (!n5gVar3.i(value5, d18.a((d18) value5, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, c18Var2, b18Var2, ayc.h0(arrayList), false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -917505, -1, 7)));
                                            obj2 = obj8;
                                            az3Var5 = az3Var6;
                                            d18Var4 = d18Var5;
                                        }
                                    }
                                } else {
                                    obj2 = obj6;
                                    az3Var5 = az3Var4;
                                }
                                az3Var2 = az3Var5;
                                d18Var2 = d18Var4;
                            } else {
                                z7 = z;
                            }
                        }
                    }
                    obj3 = obj2;
                    d28Var = d28Var3;
                    az3Var4 = az3Var;
                    d18Var4 = d18Var;
                    e28Var3 = e28Var;
                    obj5 = obj3;
                    obj6 = obj2;
                    n5gVar2 = d28Var.s;
                    while (true) {
                        value2 = n5gVar2.getValue();
                        z = z7;
                        if (n5gVar2.i(value2, d18.a((d18) value2, e28Var3, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, e28Var3.q, e28Var3.r, false, z3, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -2, -182273, 7))) {
                            if (d28Var.u) {
                                d28Var.u = true;
                                g38 g38Var6 = d28Var.c;
                                this.E = hc3Var;
                                this.C = d18Var4;
                                this.x = az3Var4;
                                this.A = obj6;
                                this.D = obj5;
                                this.F = d28Var;
                                this.H = e28Var3;
                                this.z = (byte) 3;
                                objL = g38Var6.l(this);
                                if (objL == jc3Var) {
                                    return jc3Var;
                                }
                                d28Var2 = d28Var;
                                az3Var6 = az3Var4;
                                obj7 = obj6;
                                d18Var5 = d18Var4;
                                set = (Set) objL;
                                set.getClass();
                                List listT6 = wj7.t(false);
                                arrayList = new ArrayList();
                                it = listT6.iterator();
                                while (true) {
                                    zHasNext = it.hasNext();
                                    obj8 = obj7;
                                    c18Var = c18.q;
                                    if (zHasNext) {
                                        next = it.next();
                                        Iterator it8 = it;
                                        c18Var3 = (c18) next;
                                        if (c18Var3 != c18Var) {
                                            d28Var2.getClass();
                                            if (!set.contains(d28.z(c18Var3))) {
                                                arrayList.add(next);
                                            }
                                        } else {
                                            arrayList.add(next);
                                        }
                                        obj7 = obj8;
                                        it = it8;
                                    } else {
                                        str = e28Var3.u;
                                        if (str == null) {
                                            str = "rank";
                                        }
                                        d28Var2.getClass();
                                        c18VarC = d28.C(str);
                                        if (!arrayList.contains(c18VarC)) {
                                            c18VarC = null;
                                        }
                                        if (c18VarC == null) {
                                            c18Var2 = c18Var;
                                        } else {
                                            c18Var2 = c18VarC;
                                        }
                                        str2 = e28Var3.v;
                                        if (str2 == null) {
                                            str2 = "asc";
                                        }
                                        if (e77.i(str2, "asc")) {
                                            b18Var = b18.q;
                                        } else {
                                            b18Var = b18.t;
                                        }
                                        b18Var2 = b18Var;
                                        n5gVar3 = d28Var2.s;
                                        do {
                                            value5 = n5gVar3.getValue();
                                        } while (!n5gVar3.i(value5, d18.a((d18) value5, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, c18Var2, b18Var2, ayc.h0(arrayList), false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -917505, -1, 7)));
                                        obj2 = obj8;
                                        az3Var5 = az3Var6;
                                        d18Var4 = d18Var5;
                                    }
                                }
                            } else {
                                obj2 = obj6;
                                az3Var5 = az3Var4;
                            }
                            az3Var2 = az3Var5;
                            d18Var2 = d18Var4;
                        } else {
                            z7 = z;
                        }
                    }
                }
                if (dcd.a(obj2) != null) {
                    do {
                        value4 = n5gVar.getValue();
                    } while (!n5gVar.i(value4, d18.a((d18) value4, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, true, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1, -2049, 7)));
                }
                if (az3Var2 == null) {
                    do {
                        value3 = n5gVar.getValue();
                    } while (!n5gVar.i(value3, d18.a((d18) value3, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -140509185, -1, 7)));
                } else {
                    this.E = hc3Var;
                    this.C = d18Var2;
                    this.x = null;
                    this.A = null;
                    this.D = null;
                    this.F = null;
                    this.H = null;
                    this.z = (byte) 4;
                    objT = az3Var2.T(this);
                    if (objT == jc3Var) {
                        return jc3Var;
                    }
                    obj9 = ((dcd) objT).q;
                    ick.O(hc3Var.i());
                    thA = dcd.a(obj9);
                    if (thA == null) {
                        m48Var = (m48) obj9;
                        LinkedHashMap linkedHashMap5 = d28Var3.v;
                        it2 = linkedHashMap.values().iterator();
                        while (it2.hasNext()) {
                            ((u97) it2.next()).l(null);
                        }
                        linkedHashMap.clear();
                        linkedHashMap5.clear();
                        z68 z68Var4 = d18Var2.o;
                        List list9 = m48Var.a;
                        b3b b3bVar5 = m48Var.b;
                        linkedHashMap5.put(z68Var4, new g18(b3bVar5.a, list9, b3bVar5.b()));
                        do {
                            value7 = n5gVar.getValue();
                            debVar = deb.v;
                        } while (!n5gVar.i(value7, d18.a((d18) value7, null, null, null, null, null, null, null, debVar, debVar, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -140509569, -1, 7)));
                        d28Var3.n(d18Var2.o);
                        if (!z) {
                            list = m48Var.a;
                            this.E = null;
                            this.C = null;
                            this.x = null;
                            this.A = null;
                            this.D = null;
                            this.F = null;
                            this.z = (byte) 5;
                            if (g38Var.t(this, str3, list) == jc3Var) {
                                return jc3Var;
                            }
                        }
                    } else {
                        if (!z) {
                        }
                        do {
                            value6 = n5gVar.getValue();
                            d18Var6 = (d18) value6;
                            if (z4) {
                                message = d18Var6.B;
                            } else {
                                message = thA.getMessage();
                                if (message == null) {
                                    message = "Failed to load list";
                                }
                            }
                        } while (!n5gVar.i(value6, d18.a(d18Var6, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, message, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -140509185, -1, 7)));
                    }
                }
                return woiVar;
            default:
                itd itdVar = (itd) obj10;
                j8i j8iVar = (j8i) this.H;
                hc3 hc3Var3 = (hc3) this.A;
                byte b4 = this.z;
                if (b4 == 0) {
                    d26.N(obj);
                    itd itdVar2 = (itd) obj10;
                    z5 = (itdVar2 == itd.y || itdVar2 == itd.z) ? false : true;
                    az3VarC = i53.c(hc3Var3, null, new s6c(z5, j8iVar, itdVar2, this.B, (ja3) null), 3);
                    az3VarC2 = i53.c(hc3Var3, null, new h8i(j8iVar, str5, itdVar, (ja3) null), 3);
                    az3 az3VarC5 = i53.c(hc3Var3, null, new h8i(j8iVar, itdVar, str5, (ja3) null), 3);
                    this.A = null;
                    this.x = az3VarC;
                    this.C = az3VarC2;
                    this.y = z5;
                    this.z = (byte) 1;
                    objC2 = az3VarC5.C(this);
                    if (objC2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (b4 != 1) {
                        if (b4 == 2) {
                            z6 = this.y;
                            b3bVar = (b3b) this.E;
                            List list10 = (List) this.D;
                            az3Var7 = (az3) this.C;
                            d26.N(obj);
                            list2 = list10;
                            objT2 = obj;
                            list3 = (List) objT2;
                            this.A = null;
                            this.x = null;
                            this.C = null;
                            this.D = list2;
                            this.E = b3bVar;
                            this.F = list3;
                            this.y = z6;
                            this.z = (byte) 3;
                            objT3 = az3Var7.T(this);
                            if (objT3 != jc3Var) {
                                return jc3Var;
                            }
                            list4 = list3;
                        } else {
                            if (b4 != 3) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            list4 = (List) this.F;
                            b3bVar = (b3b) this.E;
                            List list11 = (List) this.D;
                            d26.N(obj);
                            list2 = list11;
                            objT3 = obj;
                        }
                        list5 = (List) objT3;
                        if (!list4.isEmpty() && list5.isEmpty()) {
                            return new z2b(list2, b3bVar);
                        }
                        arrayList2 = new ArrayList();
                        arrayList3 = new ArrayList();
                        for (Object obj12 : list4) {
                            m8iVar = (m8i) obj12;
                            l1iVar = m8iVar.c;
                            if (l1iVar != null || (str4 = l1iVar.a) == null) {
                                haiVar = m8iVar.d;
                                if (haiVar != null) {
                                    str4 = haiVar.a;
                                } else {
                                    str4 = null;
                                }
                            }
                            if (str4 != null) {
                                string = xcg.y1(str4).toString();
                            } else {
                                string = null;
                            }
                            if (edg.x0(string, xcg.y1(str5).toString(), true)) {
                                arrayList2.add(obj12);
                            } else {
                                arrayList3.add(obj12);
                            }
                        }
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        pw7Var = new pw7(list2.size() + list5.size() + list4.size());
                        arrayListF1 = ql2.f1(ql2.f1(arrayList2, list5), arrayList3);
                        size = arrayListF1.size();
                        i = 0;
                        while (i < size) {
                            Object obj13 = arrayListF1.get(i);
                            i++;
                            m8i m8iVar2 = (m8i) obj13;
                            strK2 = sqh.k(m8iVar2);
                            if (strK2 == null && linkedHashSet.add(strK2)) {
                                pw7Var.add(m8iVar2);
                            }
                        }
                        for (m8i m8iVar3 : list2) {
                            strK = sqh.k(m8iVar3);
                            if (strK != null || linkedHashSet.add(strK)) {
                                pw7Var.add(m8iVar3);
                            }
                        }
                        return new z2b(bn1.n(pw7Var), b3bVar);
                    }
                    boolean z8 = this.y;
                    az3VarC2 = (az3) this.C;
                    az3VarC = this.x;
                    d26.N(obj);
                    z5 = z8;
                    objC2 = obj;
                }
                pbd pbdVar = (pbd) objC2;
                list2 = (List) pbdVar.d;
                if (list2 != null) {
                    b3b b3bVarZ = ayc.z(pbdVar);
                    this.A = null;
                    this.x = null;
                    this.C = az3VarC2;
                    this.D = list2;
                    this.E = b3bVarZ;
                    this.y = z5;
                    this.z = (byte) 2;
                    objT2 = az3VarC.T(this);
                    if (objT2 == jc3Var) {
                        return jc3Var;
                    }
                    az3Var7 = az3VarC2;
                    b3bVar = b3bVarZ;
                    z6 = z5;
                    list3 = (List) objT2;
                    this.A = null;
                    this.x = null;
                    this.C = null;
                    this.D = list2;
                    this.E = b3bVar;
                    this.F = list3;
                    this.y = z6;
                    this.z = (byte) 3;
                    objT3 = az3Var7.T(this);
                    if (objT3 != jc3Var) {
                        return jc3Var;
                    }
                    list4 = list3;
                    list5 = (List) objT3;
                    if (!list4.isEmpty()) {
                    }
                    arrayList2 = new ArrayList();
                    arrayList3 = new ArrayList();
                    while (r8.hasNext()) {
                        m8iVar = (m8i) obj12;
                        l1iVar = m8iVar.c;
                        if (l1iVar != null) {
                            haiVar = m8iVar.d;
                            if (haiVar != null) {
                                str4 = haiVar.a;
                            } else {
                                str4 = null;
                            }
                        } else {
                            haiVar = m8iVar.d;
                            if (haiVar != null) {
                                str4 = haiVar.a;
                            } else {
                                str4 = null;
                            }
                        }
                        if (str4 != null) {
                            string = xcg.y1(str4).toString();
                        } else {
                            string = null;
                        }
                        if (edg.x0(string, xcg.y1(str5).toString(), true)) {
                            arrayList2.add(obj12);
                        } else {
                            arrayList3.add(obj12);
                        }
                    }
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    pw7Var = new pw7(list2.size() + list5.size() + list4.size());
                    arrayListF1 = ql2.f1(ql2.f1(arrayList2, list5), arrayList3);
                    size = arrayListF1.size();
                    i = 0;
                    while (i < size) {
                        Object obj14 = arrayListF1.get(i);
                        i++;
                        m8i m8iVar4 = (m8i) obj14;
                        strK2 = sqh.k(m8iVar4);
                        if (strK2 == null) {
                        }
                    }
                    while (r0.hasNext()) {
                        strK = sqh.k(m8iVar3);
                        if (strK != null) {
                        }
                        pw7Var.add(m8iVar3);
                    }
                    return new z2b(bn1.n(pw7Var), b3bVar);
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l18(boolean z, d28 d28Var, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = z;
        this.G = d28Var;
        this.B = str;
    }
}
