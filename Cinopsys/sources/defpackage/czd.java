package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class czd extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte w = 1;
    public int x;
    public int y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public czd(boolean z, wzd wzdVar, int i, int i2, nx4 nx4Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = z;
        this.B = wzdVar;
        this.x = i;
        this.y = i2;
        this.C = nx4Var;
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
        return ((czd) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.C;
        switch (b) {
            case 0:
                return new czd(this.A, (wzd) this.B, this.x, this.y, (nx4) obj2, ja3Var);
            default:
                return new czd(this.A, (fui) obj2, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0372  */
    /* JADX WARN: Code duplicated, block: B:101:0x0377  */
    /* JADX WARN: Code duplicated, block: B:106:0x0384  */
    /* JADX WARN: Code duplicated, block: B:108:0x038e  */
    /* JADX WARN: Code duplicated, block: B:119:0x017f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0165 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0136  */
    /* JADX WARN: Code duplicated, block: B:41:0x0138  */
    /* JADX WARN: Code duplicated, block: B:44:0x0149 A[LOOP:1: B:42:0x0143->B:44:0x0149, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x016b  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d8 A[LOOP:4: B:62:0x01d8->B:127:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:64:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:65:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:69:0x021f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0221 A[LOOP:5: B:70:0x0221->B:129:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:92:0x028b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x028d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x028f  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objV;
        ws3 ws3Var;
        int iOrdinal;
        nx4 nx4Var;
        String strB;
        ea8 ea8Var;
        Object objF;
        nk8 nk8Var;
        n5g n5gVar;
        Object value;
        Object value2;
        int i;
        int i2;
        Object objH;
        Object value3;
        Object value4;
        Object value5;
        aui auiVar;
        aui auiVarA;
        z2b z2bVar;
        Object objD;
        Object value6;
        List list;
        Object value7;
        aui auiVar2;
        LinkedHashSet linkedHashSet;
        Iterator<E> it;
        ArrayList arrayList;
        List listF1;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        Object obj2 = this.C;
        boolean z = this.A;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                int i3 = this.x;
                int i4 = this.y;
                wzd wzdVar = (wzd) this.B;
                byte b2 = this.z;
                if (b2 == 0) {
                    d26.N(obj);
                    if (z) {
                        ws3Var = ws3.v;
                    } else {
                        xrb xrbVar = wzdVar.q.c;
                        this.z = (byte) 1;
                        objV = bf3.v(xrbVar, this);
                        if (objV == jc3Var) {
                            return jc3Var;
                        }
                    }
                    iOrdinal = ws3Var.ordinal();
                    if (iOrdinal != 0) {
                        gu3 gu3Var = gu3.a;
                        wzdVar.f(i3, i4, gu3.B());
                    } else if (iOrdinal != 1) {
                        nx4Var = (nx4) obj2;
                        if (nx4Var != null || (ea8Var = nx4Var.c) == null) {
                            gu3 gu3Var2 = gu3.a;
                            strB = gu3.B();
                        } else {
                            strB = ea8Var.toString();
                        }
                        wzdVar.f(i3, i4, strB);
                    } else {
                        if (iOrdinal == 2) {
                            qp3.c();
                            return null;
                        }
                        w6j w6jVar = wzdVar.k;
                        String str = wzdVar.v;
                        this.z = (byte) 2;
                        objF = w6jVar.f(i3, i4, this, str);
                        if (objF == jc3Var) {
                            return jc3Var;
                        }
                        nk8Var = (nk8) objF;
                        n5gVar = wzdVar.z;
                        do {
                            value = n5gVar.getValue();
                        } while (!n5gVar.i(value, tyd.a((tyd) value, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, true, new Integer(i4), null, nk8Var, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -2817, 536870911)));
                    }
                    return woiVar;
                }
                if (b2 != 1) {
                    if (b2 != 2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objF = obj;
                    nk8Var = (nk8) objF;
                    n5gVar = wzdVar.z;
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, tyd.a((tyd) value, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, true, new Integer(i4), null, nk8Var, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -2817, 536870911)));
                    return woiVar;
                }
                d26.N(obj);
                objV = obj;
                ws3Var = (ws3) objV;
                iOrdinal = ws3Var.ordinal();
                if (iOrdinal != 0) {
                    gu3 gu3Var3 = gu3.a;
                    wzdVar.f(i3, i4, gu3.B());
                } else if (iOrdinal != 1) {
                    nx4Var = (nx4) obj2;
                    if (nx4Var != null) {
                        gu3 gu3Var4 = gu3.a;
                        strB = gu3.B();
                    } else {
                        gu3 gu3Var5 = gu3.a;
                        strB = gu3.B();
                    }
                    wzdVar.f(i3, i4, strB);
                } else {
                    if (iOrdinal == 2) {
                        qp3.c();
                        return null;
                    }
                    w6j w6jVar2 = wzdVar.k;
                    String str2 = wzdVar.v;
                    this.z = (byte) 2;
                    objF = w6jVar2.f(i3, i4, this, str2);
                    if (objF == jc3Var) {
                        return jc3Var;
                    }
                    nk8Var = (nk8) objF;
                    n5gVar = wzdVar.z;
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, tyd.a((tyd) value, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, true, new Integer(i4), null, nk8Var, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -2817, 536870911)));
                }
                return woiVar;
            default:
                fui fuiVar = (fui) obj2;
                String str3 = fuiVar.f;
                n5g n5gVar2 = fuiVar.i;
                byte b3 = this.z;
                try {
                    if (b3 != 0) {
                        if (b3 == 1) {
                            i = this.y;
                            i2 = this.x;
                            try {
                                d26.N(obj);
                                objH = obj;
                            } catch (Exception e) {
                                e = e;
                                leg.g0(fuiVar.h.a, "load failed for " + str3 + " page=" + i, e);
                                if (i2 == fuiVar.m) {
                                    do {
                                        value5 = n5gVar2.getValue();
                                        auiVar = (aui) value5;
                                        if (z) {
                                            auiVarA = aui.a(auiVar, null, false, false, false, null, null, null, null, false, true, false, 3069);
                                        } else {
                                            auiVarA = aui.a(auiVar, null, false, false, false, null, null, null, null, false, false, true, 2043);
                                        }
                                    } while (!n5gVar2.i(value5, auiVarA));
                                } else if (!z) {
                                    do {
                                        value4 = n5gVar2.getValue();
                                    } while (!n5gVar2.i(value4, aui.a((aui) value4, null, false, false, false, null, null, null, null, false, false, false, 4091)));
                                }
                            }
                        } else {
                            if (b3 != 2) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            z2bVar = (z2b) this.B;
                            d26.N(obj);
                            objD = obj;
                        }
                        list = (List) objD;
                        do {
                            value7 = n5gVar2.getValue();
                            auiVar2 = (aui) value7;
                            if (z) {
                                listF1 = list;
                            } else {
                                mx6 mx6Var = auiVar2.a;
                                linkedHashSet = new LinkedHashSet();
                                it = mx6Var.iterator();
                                while (it.hasNext()) {
                                    linkedHashSet.add(new Long(((qti) it.next()).a));
                                }
                                mx6 mx6Var2 = auiVar2.a;
                                arrayList = new ArrayList();
                                for (Object obj3 : list) {
                                    if (!linkedHashSet.contains(new Long(((qti) obj3).a))) {
                                        arrayList.add(obj3);
                                    }
                                }
                                listF1 = ql2.f1(mx6Var2, arrayList);
                            }
                        } while (!n5gVar2.i(value7, aui.a(auiVar2, ayc.h0(listF1), false, false, z2bVar.b.b(), null, null, null, null, false, false, false, 4080)));
                        return woiVar;
                    }
                    d26.N(obj);
                    int i5 = fuiVar.m;
                    if (z) {
                        i5++;
                        fuiVar.m = i5;
                    }
                    int i6 = i5;
                    if (z) {
                        fuiVar.k = 1;
                        do {
                            value3 = n5gVar2.getValue();
                        } while (!n5gVar2.i(value3, aui.a((aui) value3, dvf.t, true, false, true, null, null, null, null, false, false, false, 1012)));
                    } else {
                        do {
                            value2 = n5gVar2.getValue();
                        } while (!n5gVar2.i(value2, aui.a((aui) value2, null, false, true, false, null, null, null, null, false, false, false, 2043)));
                    }
                    i = fuiVar.k;
                    try {
                        ixb ixbVar = fuiVar.c;
                        String str4 = fuiVar.f;
                        String str5 = ((aui) n5gVar2.getValue()).f;
                        String str6 = ((aui) n5gVar2.getValue()).e;
                        this.x = i6;
                        this.y = i;
                        this.z = (byte) 1;
                        objH = ixbVar.f().h(i, 20, this, str4, str5, str6);
                        if (objH == jc3Var) {
                            return jc3Var;
                        }
                        i2 = i6;
                    } catch (Exception e2) {
                        e = e2;
                        i2 = i6;
                        leg.g0(fuiVar.h.a, "load failed for " + str3 + " page=" + i, e);
                        if (i2 == fuiVar.m) {
                            do {
                                value5 = n5gVar2.getValue();
                                auiVar = (aui) value5;
                                if (z) {
                                    auiVarA = aui.a(auiVar, null, false, false, false, null, null, null, null, false, true, false, 3069);
                                } else {
                                    auiVarA = aui.a(auiVar, null, false, false, false, null, null, null, null, false, false, true, 2043);
                                }
                            } while (!n5gVar2.i(value5, auiVarA));
                        } else if (!z) {
                            do {
                                value4 = n5gVar2.getValue();
                            } while (!n5gVar2.i(value4, aui.a((aui) value4, null, false, false, false, null, null, null, null, false, false, false, 4091)));
                        }
                    }
                    z2bVar = (z2b) objH;
                    if (i2 == fuiVar.m) {
                        fuiVar.k = i + 1;
                        bq2 bq2Var = fuiVar.e;
                        String strName = fuiVar.d.a.name();
                        List listM0 = ze0.M0(new String[]{str3, fuiVar.b.b});
                        List list2 = (List) z2bVar.a;
                        this.B = z2bVar;
                        this.x = i2;
                        this.y = i;
                        this.z = (byte) 2;
                        objD = bq2Var.d(this, strName, listM0, list2);
                        if (objD == jc3Var) {
                            return jc3Var;
                        }
                        list = (List) objD;
                        do {
                            value7 = n5gVar2.getValue();
                            auiVar2 = (aui) value7;
                            if (z) {
                                listF1 = list;
                            } else {
                                mx6 mx6Var3 = auiVar2.a;
                                linkedHashSet = new LinkedHashSet();
                                it = mx6Var3.iterator();
                                while (it.hasNext()) {
                                    linkedHashSet.add(new Long(((qti) it.next()).a));
                                }
                                mx6 mx6Var4 = auiVar2.a;
                                arrayList = new ArrayList();
                                while (r6.hasNext()) {
                                    if (!linkedHashSet.contains(new Long(((qti) obj3).a))) {
                                        arrayList.add(obj3);
                                    }
                                }
                                listF1 = ql2.f1(mx6Var4, arrayList);
                            }
                        } while (!n5gVar2.i(value7, aui.a(auiVar2, ayc.h0(listF1), false, false, z2bVar.b.b(), null, null, null, null, false, false, false, 4080)));
                    } else if (!z) {
                        do {
                            value6 = n5gVar2.getValue();
                        } while (!n5gVar2.i(value6, aui.a((aui) value6, null, false, false, false, null, null, null, null, false, false, false, 4091)));
                    }
                    return woiVar;
                } catch (CancellationException e3) {
                    throw e3;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public czd(boolean z, fui fuiVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = z;
        this.C = fuiVar;
    }
}
