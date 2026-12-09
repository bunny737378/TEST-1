package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class av2 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ long y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av2(cv2 cv2Var, long j, iyc iycVar, iyc iycVar2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.z = cv2Var;
        this.y = j;
        this.A = iycVar;
        this.B = iycVar2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((av2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((av2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((av2) v((ja3) obj2, (List) obj)).x(woiVar);
            case 3:
                return ((av2) v((ja3) obj2, (krd) obj)).x(woiVar);
            case 4:
                return ((av2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                ((av2) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 6:
                return ((av2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((av2) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((av2) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.B;
        Object obj3 = this.A;
        switch (b) {
            case 0:
                return new av2((cv2) this.z, this.y, (iyc) obj3, (iyc) obj2, ja3Var);
            case 1:
                return new av2((byte) 1, this.y, ja3Var, obj3, obj2);
            case 2:
                av2 av2Var = new av2((byte) 2, this.y, ja3Var, (cd9) obj3, (wh9) obj2);
                av2Var.z = obj;
                return av2Var;
            case 3:
                av2 av2Var2 = new av2((nrd) obj3, this.y, (l1d) obj2, ja3Var);
                av2Var2.z = obj;
                return av2Var2;
            case 4:
                return new av2((tjb) this.z, (CharSequence) obj3, this.y, (s3h) obj2, ja3Var);
            case 5:
                av2 av2Var3 = new av2((String) obj3, this.x, (String) obj2, this.y, ja3Var);
                av2Var3.z = obj;
                return av2Var3;
            case 6:
                return new av2((byte) 6, this.y, ja3Var, obj3, obj2);
            case 7:
                av2 av2Var4 = new av2((byte) 7, this.y, ja3Var, (List) obj3, (h1k) obj2);
                av2Var4.z = obj;
                return av2Var4;
            default:
                return new av2(this.y, (v2k) obj3, (String) obj2, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x028c  */
    /* JADX WARN: Code duplicated, block: B:111:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:118:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:141:0x02b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x02a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        iyc iycVar;
        Object objP;
        Object value;
        jl5 jl5Var;
        ml5 ml5Var;
        Object objM;
        Object objG;
        n5g n5gVar;
        Object value2;
        jl5 jl5Var2;
        n5g n5gVar2;
        Object value3;
        jl5 jl5Var3;
        ArrayList arrayList;
        Object objC;
        Object objT;
        lzj lzjVar;
        Object objC2;
        Long l;
        Object objA;
        byte b = this.w;
        byte b2 = 3;
        woi woiVar = woi.a;
        long j = this.y;
        jc3 jc3Var = jc3.q;
        Object obj2 = this.B;
        Object obj3 = this.A;
        dcd dcdVar = null;
        switch (b) {
            case 0:
                iyc iycVar2 = (iyc) obj3;
                cv2 cv2Var = (cv2) this.z;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    cv2Var.f(j);
                    xq2 xq2VarK = cv2Var.k();
                    mr2 mr2Var = cv2Var.m;
                    this.x = true;
                    iycVar = iycVar2;
                    objP = ((xq2) ((w1) xq2VarK).t).P(mr2Var, this.y, iycVar, this);
                    if (objP == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objP = obj;
                    iycVar = iycVar2;
                }
                iyc iycVar3 = (iyc) obj2;
                if (!((Boolean) objP).booleanValue()) {
                    iycVar = iycVar3;
                }
                cv2Var.j(j, iycVar3, iycVar);
                return woiVar;
            case 1:
                ml5 ml5Var2 = (ml5) obj3;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    n5g n5gVar3 = ml5Var2.d;
                    do {
                        value = n5gVar3.getValue();
                        jl5Var = (jl5) value;
                    } while (!n5gVar3.i(value, jl5.a(jl5Var, false, null, null, ayc.m0(cce.o0(jl5Var.d, new Long(j))), null, null, 55)));
                    y0g y0gVar = (y0g) ml5Var2.c.get(ml5Var2.b);
                    if (y0gVar != null) {
                        this.z = ml5Var2;
                        this.x = true;
                        objM = y0gVar.m((String) obj2, this);
                        if (objM == jc3Var) {
                            return jc3Var;
                        }
                        ml5Var = ml5Var2;
                    } else {
                        ml5Var = ml5Var2;
                    }
                    ml5Var.getClass();
                    objG = ml5.g(dcdVar);
                    if (!(objG instanceof acd)) {
                        n5gVar2 = ml5Var2.d;
                        do {
                            value3 = n5gVar2.getValue();
                            jl5Var3 = (jl5) value3;
                            mx6 mx6Var = jl5Var3.c;
                            arrayList = new ArrayList();
                            for (Object obj4 : mx6Var) {
                                if (((sk5) obj4).a != j) {
                                    arrayList.add(obj4);
                                }
                            }
                        } while (!n5gVar2.i(value3, jl5.a(jl5Var3, false, null, ayc.h0(arrayList), ayc.m0(cce.k0(jl5Var3.d, new Long(j))), null, null, 51)));
                    }
                    if (dcd.a(objG) != null) {
                        return woiVar;
                    }
                    n5gVar = ml5Var2.d;
                    do {
                        value2 = n5gVar.getValue();
                        jl5Var2 = (jl5) value2;
                    } while (!n5gVar.i(value2, jl5.a(jl5Var2, false, null, null, ayc.m0(cce.k0(jl5Var2.d, new Long(j))), null, "Failed to cancel request", 23)));
                    return woiVar;
                }
                if (!z2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ml5Var = (ml5) this.z;
                d26.N(obj);
                objM = ((dcd) obj).q;
                dcdVar = new dcd(objM);
                ml5Var.getClass();
                objG = ml5.g(dcdVar);
                if (!(objG instanceof acd)) {
                    n5gVar2 = ml5Var2.d;
                    do {
                        value3 = n5gVar2.getValue();
                        jl5Var3 = (jl5) value3;
                        mx6 mx6Var2 = jl5Var3.c;
                        arrayList = new ArrayList();
                        while (r4.hasNext()) {
                            if (((sk5) obj4).a != j) {
                                arrayList.add(obj4);
                            }
                        }
                    } while (!n5gVar2.i(value3, jl5.a(jl5Var3, false, null, ayc.h0(arrayList), ayc.m0(cce.k0(jl5Var3.d, new Long(j))), null, null, 51)));
                }
                if (dcd.a(objG) != null) {
                    return woiVar;
                }
                n5gVar = ml5Var2.d;
                do {
                    value2 = n5gVar.getValue();
                    jl5Var2 = (jl5) value2;
                } while (!n5gVar.i(value2, jl5.a(jl5Var2, false, null, null, ayc.m0(cce.k0(jl5Var2.d, new Long(j))), null, "Failed to cancel request", 23)));
                return woiVar;
            case 2:
                List list = (List) this.z;
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.z = null;
                    this.x = true;
                    objC = ((cd9) obj3).b.c(list, (wh9) obj2, this.y, this);
                    if (objC == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objC = obj;
                }
                Iterable iterable = (Iterable) objC;
                int iQ = kk8.Q(rl2.t0(iterable, 10));
                if (iQ < 16) {
                    iQ = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
                for (Object obj5 : iterable) {
                    linkedHashMap.put(((rb9) obj5).b, obj5);
                }
                return linkedHashMap;
            case 3:
                nrd nrdVar = (nrd) obj3;
                krd krdVar = (krd) this.z;
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                float fH = nrdVar.h(j);
                hed hedVar = new hed((l1d) obj2, nrdVar, krdVar, b2);
                this.z = null;
                this.x = true;
                return v76.r(0.0f, fH, null, hedVar, this, 12) == jc3Var ? jc3Var : woiVar;
            case 4:
                CharSequence charSequence = (CharSequence) obj3;
                egi egiVar = ((s3h) obj2).a;
                boolean z5 = this.x;
                long j2 = this.y;
                if (!z5) {
                    d26.N(obj);
                    tjb tjbVar = (tjb) this.z;
                    this.x = true;
                    bkb bkbVar = (bkb) tjbVar;
                    bkbVar.getClass();
                    objT = (charSequence.length() == 0 || h5h.d(j2)) ? null : i53.T(bkbVar.a, new zjb(bkbVar, new akb(j2, null, bkbVar, charSequence), null), this);
                    if (objT == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z5) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objT = obj;
                    charSequence = charSequence;
                }
                h5h h5hVar = (h5h) objT;
                if (h5hVar == null) {
                    return woiVar;
                }
                long j3 = h5hVar.a;
                if (!e77.i(egiVar.f().u, charSequence) || !h5h.c(egiVar.f().v, j2) || h5h.c(j3, egiVar.f().v)) {
                    return woiVar;
                }
                egiVar.m(j3);
                return woiVar;
            case 5:
                bjd bjdVar = (bjd) this.z;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        UPDATE user_comments SET comment_text = ?, spoiler = ?, updated_at = ?\n        WHERE comment_id = ?\n        ");
                try {
                    jjdVarF0.A(1, (String) obj3);
                    jjdVarF0.e(2, this.x ? 1L : 0L);
                    jjdVarF0.A(3, (String) obj2);
                    jjdVarF0.e(4, j);
                    jjdVarF0.Z();
                    return woiVar;
                } finally {
                    jjdVarF0.close();
                }
            case 6:
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    lzjVar = (lzj) obj3;
                    this.z = lzjVar;
                    this.x = true;
                    objC2 = ((h1k) obj2).c(j, lzjVar, this);
                    if (objC2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z6) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    lzjVar = (lzj) this.z;
                    d26.N(obj);
                    objC2 = obj;
                }
                return new y0k(lzjVar, (List) objC2);
            case 7:
                hc3 hc3Var = (hc3) this.z;
                boolean z7 = this.x;
                if (z7) {
                    if (z7) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                List list2 = (List) obj3;
                h1k h1kVar = (h1k) obj2;
                ArrayList arrayList2 = new ArrayList(rl2.t0(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(i53.c(hc3Var, null, new av2((byte) 6, this.y, (ja3) null, it.next(), (Object) h1kVar), 3));
                }
                this.z = null;
                this.x = true;
                Object objT2 = jn4.t(arrayList2, this);
                return objT2 == jc3Var ? jc3Var : objT2;
            default:
                boolean z8 = this.x;
                if (!z8) {
                    d26.N(obj);
                    l = new Long(j);
                    this.z = l;
                    this.x = true;
                    objA = ((v2k) obj3).a(j, this, (String) obj2);
                    if (objA == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z8) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l = (Long) this.z;
                    d26.N(obj);
                    objA = obj;
                }
                return new k3b(l, objA);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av2(long j, v2k v2kVar, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 8;
        this.y = j;
        this.A = v2kVar;
        this.B = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ av2(byte b, long j, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.A = obj;
        this.B = obj2;
        this.y = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av2(tjb tjbVar, CharSequence charSequence, long j, s3h s3hVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 4;
        this.z = tjbVar;
        this.A = charSequence;
        this.y = j;
        this.B = s3hVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av2(nrd nrdVar, long j, l1d l1dVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 3;
        this.A = nrdVar;
        this.y = j;
        this.B = l1dVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av2(String str, boolean z, String str2, long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 5;
        this.A = str;
        this.x = z;
        this.B = str2;
        this.y = j;
    }
}
