package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class utj {
    public final n2k a;
    public final yy0 b;
    public final zsg c;
    public final pti d;

    public utj(n2k n2kVar, yy0 yy0Var, zsg zsgVar, pti ptiVar) {
        n2kVar.getClass();
        yy0Var.getClass();
        zsgVar.getClass();
        ptiVar.getClass();
        this.a = n2kVar;
        this.b = yy0Var;
        this.c = zsgVar;
        this.d = ptiVar;
        new ef8("WetrakrOwnComments");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:28:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:32:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:35:0x0107  */
    /* JADX WARN: Code duplicated, block: B:37:0x010b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0113  */
    /* JADX WARN: Code duplicated, block: B:40:0x0118  */
    /* JADX WARN: Code duplicated, block: B:43:0x011f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0128  */
    /* JADX WARN: Code duplicated, block: B:50:0x0133  */
    /* JADX WARN: Code duplicated, block: B:54:0x0142  */
    /* JADX WARN: Code duplicated, block: B:58:0x0152  */
    /* JADX WARN: Code duplicated, block: B:64:0x0171  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:79:0x0211  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x021a  */
    /* JADX WARN: Code duplicated, block: B:84:0x023e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0242  */
    /* JADX WARN: Code duplicated, block: B:89:0x025e  */
    /* JADX WARN: Code duplicated, block: B:92:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x014c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x017d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x016b A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00d6 -> B:26:0x00d8). Please report as a decompilation issue!!! */
    public final Object a(la3 la3Var) throws xvj {
        ttj ttjVar;
        ArrayList arrayListV;
        int i;
        int i2;
        Integer numG0;
        int i3;
        ttj ttjVar2;
        pbd pbdVar;
        boolean zA;
        ubd ubdVar;
        String strA;
        int iIntValue;
        Iterable iterable;
        boolean z;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        Iterator it2;
        Set setD1;
        Object objV;
        ttj ttjVar3;
        ArrayList arrayList3;
        Set set;
        int i4;
        int i5;
        boolean z2;
        Long lA;
        rti rtiVarW;
        String strA2;
        Integer numG1;
        boolean zBooleanValue;
        j1d j1dVar;
        ArrayList arrayList4;
        ArrayList arrayList5;
        boolean z3;
        j1d j1dVar2;
        ArrayList arrayList6;
        int i6;
        int i7;
        boolean z4;
        int i8;
        int i9;
        boolean z5;
        ttj ttjVar4;
        boolean z6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        wv0 wv0Var;
        String strB;
        ArrayList arrayList9;
        if (la3Var instanceof ttj) {
            ttjVar = (ttj) la3Var;
            int i10 = ttjVar.G;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                ttjVar.G = i10 - Integer.MIN_VALUE;
            } else {
                ttjVar = new ttj(this, la3Var);
            }
        } else {
            ttjVar = new ttj(this, la3Var);
        }
        Object objE = ttjVar.E;
        int i11 = ttjVar.G;
        byte b = 5;
        zsg zsgVar = this.c;
        int i12 = 1;
        jc3 jc3Var = jc3.q;
        if (i11 == 0) {
            arrayListV = tb2.v(objE);
            i = 1;
            i2 = 1;
            numG0 = null;
            ttjVar.v = arrayListV;
            ttjVar.w = numG0;
            ttjVar.A = i2;
            ttjVar.B = i;
            ttjVar.G = i12;
            bm2 bm2Var = this.a.a;
            i3 = i12;
            ttjVar2 = ttjVar;
            objE = bm2Var.e(qo6.b, "sync/comments/all", new r0f(i2, (byte) 17), new m2k(bm2Var, b), ttjVar2);
            if (objE != jc3Var) {
                ttjVar = ttjVar2;
                pbdVar = (pbd) objE;
                zA = pbdVar.a();
                ubdVar = pbdVar.c;
                if (!zA) {
                    return new wbj(tb2.k(pbdVar.a, "HTTP ", " reading comments"));
                }
                strA = ubdVar.a("X-Pagination-Page-Count");
                if (strA != null) {
                    iIntValue = i3;
                } else {
                    iIntValue = i3;
                }
                if (numG0 == null) {
                    strA2 = ubdVar.a("X-Pagination-Item-Count");
                    if (strA2 != null) {
                        numG0 = edg.G0(10, strA2);
                    } else {
                        numG0 = null;
                    }
                }
                iterable = (List) pbdVar.d;
                if (iterable == null) {
                    iterable = mp4.q;
                }
                vl2.x0(arrayListV, iterable);
                i2++;
                if (i2 <= iIntValue) {
                }
                if (numG0 == null) {
                    z = 0;
                } else {
                    z = 0;
                }
                arrayList = new ArrayList();
                it = arrayListV.iterator();
                while (it.hasNext()) {
                    rtiVarW = qqh.w((ddj) it.next());
                    if (rtiVarW != null) {
                        arrayList.add(rtiVarW);
                    }
                }
                arrayList2 = new ArrayList();
                it2 = arrayListV.iterator();
                while (it2.hasNext()) {
                    lA = ((ddj) it2.next()).a();
                    if (lA != null) {
                        arrayList2.add(lA);
                    }
                }
                setD1 = ql2.D1(arrayList2);
                jog jogVarY0 = zsgVar.y0(wv0.x);
                ttjVar.v = arrayListV;
                ttjVar.w = null;
                ttjVar.x = arrayList;
                ttjVar.y = setD1;
                ttjVar.A = i2;
                ttjVar.B = iIntValue;
                ttjVar.C = z;
                ttjVar.G = 2;
                objV = bf3.v(jogVarY0, ttjVar);
                if (objV != jc3Var) {
                    ttjVar3 = ttjVar;
                    arrayList3 = arrayList;
                    set = setD1;
                    i4 = i2;
                    i5 = iIntValue;
                    z2 = z;
                    objE = objV;
                    zBooleanValue = ((Boolean) objE).booleanValue();
                    j1dVar = new j1d();
                    wv0 wv0Var2 = wv0.x;
                    arrayList4 = arrayListV;
                    h6i h6iVar = new h6i(this, arrayList3, z2, zBooleanValue, j1dVar, set, null);
                    ttjVar3.v = arrayList4;
                    ttjVar3.w = null;
                    ttjVar3.x = arrayList3;
                    ttjVar3.y = null;
                    ttjVar3.z = j1dVar;
                    ttjVar3.A = i4;
                    ttjVar3.B = i5;
                    ttjVar3.C = z2;
                    ttjVar3.D = zBooleanValue;
                    ttjVar3.G = 3;
                    objE = this.b.b(wv0Var2, h6iVar, ttjVar3);
                    if (objE != jc3Var) {
                        arrayList5 = arrayList3;
                        z3 = zBooleanValue;
                        j1dVar2 = j1dVar;
                        ttjVar = ttjVar3;
                        arrayList6 = arrayList4;
                        i6 = i5;
                        i7 = i4;
                        z4 = z2;
                        if (((woi) objE) == null) {
                            throw new xvj("Active backend changed mid-pull");
                        }
                        if (j1dVar2.q) {
                            wv0 wv0Var3 = wv0.x;
                            ttjVar.v = arrayList6;
                            ttjVar.w = null;
                            ttjVar.x = arrayList5;
                            ttjVar.y = null;
                            ttjVar.z = null;
                            ttjVar.A = i7;
                            ttjVar.B = i6;
                            ttjVar.C = z4;
                            ttjVar.D = z3;
                            ttjVar.G = 4;
                            objE = zsgVar.r(wv0Var3, ttjVar);
                            if (objE != jc3Var) {
                                i8 = i7;
                                i9 = i6;
                                z5 = z4;
                                ttjVar4 = ttjVar;
                                z6 = z3;
                                arrayList7 = arrayList5;
                                arrayList8 = arrayList6;
                                if (objE == null) {
                                    wv0Var = wv0.x;
                                    gu3 gu3Var = gu3.a;
                                    strB = gu3.B();
                                    ttjVar4.v = arrayList8;
                                    ttjVar4.w = null;
                                    ttjVar4.x = arrayList7;
                                    ttjVar4.y = null;
                                    ttjVar4.z = null;
                                    ttjVar4.A = i8;
                                    ttjVar4.B = i9;
                                    ttjVar4.C = z5;
                                    ttjVar4.D = z6;
                                    ttjVar4.G = 5;
                                    if (zsgVar.a0(wv0Var, strB, ttjVar4) != jc3Var) {
                                        arrayList9 = arrayList8;
                                    }
                                } else {
                                    arrayList6 = arrayList8;
                                    arrayList5 = arrayList7;
                                }
                            }
                        }
                        arrayList5.size();
                        arrayList6.size();
                        return new xbj(arrayList6.size(), arrayList6.size() - arrayList5.size(), 4);
                    }
                }
            }
            return jc3Var;
        }
        if (i11 == 1) {
            i2 = ttjVar.A;
            numG0 = ttjVar.w;
            arrayListV = ttjVar.v;
            d26.N(objE);
            i3 = 1;
            pbdVar = (pbd) objE;
            zA = pbdVar.a();
            ubdVar = pbdVar.c;
            if (!zA) {
                return new wbj(tb2.k(pbdVar.a, "HTTP ", " reading comments"));
            }
            strA = ubdVar.a("X-Pagination-Page-Count");
            if (strA != null || (numG1 = edg.G0(10, strA)) == null) {
                iIntValue = i3;
            } else {
                iIntValue = numG1.intValue();
            }
            if (numG0 == null) {
                strA2 = ubdVar.a("X-Pagination-Item-Count");
                if (strA2 != null) {
                    numG0 = edg.G0(10, strA2);
                } else {
                    numG0 = null;
                }
            }
            iterable = (List) pbdVar.d;
            if (iterable == null) {
                iterable = mp4.q;
            }
            vl2.x0(arrayListV, iterable);
            i2++;
            if (i2 <= iIntValue || i2 > 100) {
                if (numG0 == null && arrayListV.size() == numG0.intValue() && i2 > iIntValue) {
                    z = i3;
                } else {
                    z = 0;
                }
                arrayList = new ArrayList();
                it = arrayListV.iterator();
                while (it.hasNext()) {
                    rtiVarW = qqh.w((ddj) it.next());
                    if (rtiVarW != null) {
                        arrayList.add(rtiVarW);
                    }
                }
                arrayList2 = new ArrayList();
                it2 = arrayListV.iterator();
                while (it2.hasNext()) {
                    lA = ((ddj) it2.next()).a();
                    if (lA != null) {
                        arrayList2.add(lA);
                    }
                }
                setD1 = ql2.D1(arrayList2);
                jog jogVarY1 = zsgVar.y0(wv0.x);
                ttjVar.v = arrayListV;
                ttjVar.w = null;
                ttjVar.x = arrayList;
                ttjVar.y = setD1;
                ttjVar.A = i2;
                ttjVar.B = iIntValue;
                ttjVar.C = z;
                ttjVar.G = 2;
                objV = bf3.v(jogVarY1, ttjVar);
                if (objV != jc3Var) {
                    ttjVar3 = ttjVar;
                    arrayList3 = arrayList;
                    set = setD1;
                    i4 = i2;
                    i5 = iIntValue;
                    z2 = z;
                    objE = objV;
                    zBooleanValue = ((Boolean) objE).booleanValue();
                    j1dVar = new j1d();
                    wv0 wv0Var4 = wv0.x;
                    arrayList4 = arrayListV;
                    h6i h6iVar2 = new h6i(this, arrayList3, z2, zBooleanValue, j1dVar, set, null);
                    ttjVar3.v = arrayList4;
                    ttjVar3.w = null;
                    ttjVar3.x = arrayList3;
                    ttjVar3.y = null;
                    ttjVar3.z = j1dVar;
                    ttjVar3.A = i4;
                    ttjVar3.B = i5;
                    ttjVar3.C = z2;
                    ttjVar3.D = zBooleanValue;
                    ttjVar3.G = 3;
                    objE = this.b.b(wv0Var4, h6iVar2, ttjVar3);
                    if (objE != jc3Var) {
                        arrayList5 = arrayList3;
                        z3 = zBooleanValue;
                        j1dVar2 = j1dVar;
                        ttjVar = ttjVar3;
                        arrayList6 = arrayList4;
                        i6 = i5;
                        i7 = i4;
                        z4 = z2;
                        if (((woi) objE) == null) {
                            throw new xvj("Active backend changed mid-pull");
                        }
                        if (j1dVar2.q) {
                            wv0 wv0Var5 = wv0.x;
                            ttjVar.v = arrayList6;
                            ttjVar.w = null;
                            ttjVar.x = arrayList5;
                            ttjVar.y = null;
                            ttjVar.z = null;
                            ttjVar.A = i7;
                            ttjVar.B = i6;
                            ttjVar.C = z4;
                            ttjVar.D = z3;
                            ttjVar.G = 4;
                            objE = zsgVar.r(wv0Var5, ttjVar);
                            if (objE != jc3Var) {
                                i8 = i7;
                                i9 = i6;
                                z5 = z4;
                                ttjVar4 = ttjVar;
                                z6 = z3;
                                arrayList7 = arrayList5;
                                arrayList8 = arrayList6;
                                if (objE == null) {
                                    wv0Var = wv0.x;
                                    gu3 gu3Var2 = gu3.a;
                                    strB = gu3.B();
                                    ttjVar4.v = arrayList8;
                                    ttjVar4.w = null;
                                    ttjVar4.x = arrayList7;
                                    ttjVar4.y = null;
                                    ttjVar4.z = null;
                                    ttjVar4.A = i8;
                                    ttjVar4.B = i9;
                                    ttjVar4.C = z5;
                                    ttjVar4.D = z6;
                                    ttjVar4.G = 5;
                                    if (zsgVar.a0(wv0Var, strB, ttjVar4) != jc3Var) {
                                        arrayList9 = arrayList8;
                                    }
                                } else {
                                    arrayList6 = arrayList8;
                                    arrayList5 = arrayList7;
                                }
                            }
                        }
                        arrayList5.size();
                        arrayList6.size();
                        return new xbj(arrayList6.size(), arrayList6.size() - arrayList5.size(), 4);
                    }
                }
            } else {
                i = iIntValue;
                i12 = i3;
                ttjVar.v = arrayListV;
                ttjVar.w = numG0;
                ttjVar.A = i2;
                ttjVar.B = i;
                ttjVar.G = i12;
                bm2 bm2Var2 = this.a.a;
                i3 = i12;
                ttjVar2 = ttjVar;
                objE = bm2Var2.e(qo6.b, "sync/comments/all", new r0f(i2, (byte) 17), new m2k(bm2Var2, b), ttjVar2);
                if (objE != jc3Var) {
                    ttjVar = ttjVar2;
                    pbdVar = (pbd) objE;
                    zA = pbdVar.a();
                    ubdVar = pbdVar.c;
                    if (!zA) {
                        return new wbj(tb2.k(pbdVar.a, "HTTP ", " reading comments"));
                    }
                    strA = ubdVar.a("X-Pagination-Page-Count");
                    if (strA != null) {
                        iIntValue = i3;
                    } else {
                        iIntValue = i3;
                    }
                    if (numG0 == null) {
                        strA2 = ubdVar.a("X-Pagination-Item-Count");
                        if (strA2 != null) {
                            numG0 = edg.G0(10, strA2);
                        } else {
                            numG0 = null;
                        }
                    }
                    iterable = (List) pbdVar.d;
                    if (iterable == null) {
                        iterable = mp4.q;
                    }
                    vl2.x0(arrayListV, iterable);
                    i2++;
                    if (i2 <= iIntValue) {
                    }
                    if (numG0 == null) {
                        z = 0;
                    } else {
                        z = 0;
                    }
                    arrayList = new ArrayList();
                    it = arrayListV.iterator();
                    while (it.hasNext()) {
                        rtiVarW = qqh.w((ddj) it.next());
                        if (rtiVarW != null) {
                            arrayList.add(rtiVarW);
                        }
                    }
                    arrayList2 = new ArrayList();
                    it2 = arrayListV.iterator();
                    while (it2.hasNext()) {
                        lA = ((ddj) it2.next()).a();
                        if (lA != null) {
                            arrayList2.add(lA);
                        }
                    }
                    setD1 = ql2.D1(arrayList2);
                    jog jogVarY2 = zsgVar.y0(wv0.x);
                    ttjVar.v = arrayListV;
                    ttjVar.w = null;
                    ttjVar.x = arrayList;
                    ttjVar.y = setD1;
                    ttjVar.A = i2;
                    ttjVar.B = iIntValue;
                    ttjVar.C = z;
                    ttjVar.G = 2;
                    objV = bf3.v(jogVarY2, ttjVar);
                    if (objV != jc3Var) {
                        ttjVar3 = ttjVar;
                        arrayList3 = arrayList;
                        set = setD1;
                        i4 = i2;
                        i5 = iIntValue;
                        z2 = z;
                        objE = objV;
                        zBooleanValue = ((Boolean) objE).booleanValue();
                        j1dVar = new j1d();
                        wv0 wv0Var6 = wv0.x;
                        arrayList4 = arrayListV;
                        h6i h6iVar3 = new h6i(this, arrayList3, z2, zBooleanValue, j1dVar, set, null);
                        ttjVar3.v = arrayList4;
                        ttjVar3.w = null;
                        ttjVar3.x = arrayList3;
                        ttjVar3.y = null;
                        ttjVar3.z = j1dVar;
                        ttjVar3.A = i4;
                        ttjVar3.B = i5;
                        ttjVar3.C = z2;
                        ttjVar3.D = zBooleanValue;
                        ttjVar3.G = 3;
                        objE = this.b.b(wv0Var6, h6iVar3, ttjVar3);
                        if (objE != jc3Var) {
                            arrayList5 = arrayList3;
                            z3 = zBooleanValue;
                            j1dVar2 = j1dVar;
                            ttjVar = ttjVar3;
                            arrayList6 = arrayList4;
                            i6 = i5;
                            i7 = i4;
                            z4 = z2;
                            if (((woi) objE) == null) {
                                throw new xvj("Active backend changed mid-pull");
                            }
                            if (j1dVar2.q) {
                                wv0 wv0Var7 = wv0.x;
                                ttjVar.v = arrayList6;
                                ttjVar.w = null;
                                ttjVar.x = arrayList5;
                                ttjVar.y = null;
                                ttjVar.z = null;
                                ttjVar.A = i7;
                                ttjVar.B = i6;
                                ttjVar.C = z4;
                                ttjVar.D = z3;
                                ttjVar.G = 4;
                                objE = zsgVar.r(wv0Var7, ttjVar);
                                if (objE != jc3Var) {
                                    i8 = i7;
                                    i9 = i6;
                                    z5 = z4;
                                    ttjVar4 = ttjVar;
                                    z6 = z3;
                                    arrayList7 = arrayList5;
                                    arrayList8 = arrayList6;
                                    if (objE == null) {
                                        wv0Var = wv0.x;
                                        gu3 gu3Var3 = gu3.a;
                                        strB = gu3.B();
                                        ttjVar4.v = arrayList8;
                                        ttjVar4.w = null;
                                        ttjVar4.x = arrayList7;
                                        ttjVar4.y = null;
                                        ttjVar4.z = null;
                                        ttjVar4.A = i8;
                                        ttjVar4.B = i9;
                                        ttjVar4.C = z5;
                                        ttjVar4.D = z6;
                                        ttjVar4.G = 5;
                                        if (zsgVar.a0(wv0Var, strB, ttjVar4) != jc3Var) {
                                            arrayList9 = arrayList8;
                                        }
                                    } else {
                                        arrayList6 = arrayList8;
                                        arrayList5 = arrayList7;
                                    }
                                }
                            }
                            arrayList5.size();
                            arrayList6.size();
                            return new xbj(arrayList6.size(), arrayList6.size() - arrayList5.size(), 4);
                        }
                    }
                }
            }
            return jc3Var;
        }
        if (i11 == 2) {
            boolean z7 = ttjVar.C;
            int i13 = ttjVar.B;
            int i14 = ttjVar.A;
            set = ttjVar.y;
            ArrayList arrayList10 = ttjVar.x;
            ArrayList arrayList11 = ttjVar.v;
            d26.N(objE);
            ttjVar3 = ttjVar;
            i4 = i14;
            arrayList3 = arrayList10;
            arrayListV = arrayList11;
            i5 = i13;
            z2 = z7;
            zBooleanValue = ((Boolean) objE).booleanValue();
            j1dVar = new j1d();
            wv0 wv0Var8 = wv0.x;
            arrayList4 = arrayListV;
            h6i h6iVar4 = new h6i(this, arrayList3, z2, zBooleanValue, j1dVar, set, null);
            ttjVar3.v = arrayList4;
            ttjVar3.w = null;
            ttjVar3.x = arrayList3;
            ttjVar3.y = null;
            ttjVar3.z = j1dVar;
            ttjVar3.A = i4;
            ttjVar3.B = i5;
            ttjVar3.C = z2;
            ttjVar3.D = zBooleanValue;
            ttjVar3.G = 3;
            objE = this.b.b(wv0Var8, h6iVar4, ttjVar3);
            if (objE != jc3Var) {
                arrayList5 = arrayList3;
                z3 = zBooleanValue;
                j1dVar2 = j1dVar;
                ttjVar = ttjVar3;
                arrayList6 = arrayList4;
                i6 = i5;
                i7 = i4;
                z4 = z2;
                if (((woi) objE) == null) {
                    throw new xvj("Active backend changed mid-pull");
                }
                if (j1dVar2.q) {
                    wv0 wv0Var9 = wv0.x;
                    ttjVar.v = arrayList6;
                    ttjVar.w = null;
                    ttjVar.x = arrayList5;
                    ttjVar.y = null;
                    ttjVar.z = null;
                    ttjVar.A = i7;
                    ttjVar.B = i6;
                    ttjVar.C = z4;
                    ttjVar.D = z3;
                    ttjVar.G = 4;
                    objE = zsgVar.r(wv0Var9, ttjVar);
                    if (objE != jc3Var) {
                        i8 = i7;
                        i9 = i6;
                        z5 = z4;
                        ttjVar4 = ttjVar;
                        z6 = z3;
                        arrayList7 = arrayList5;
                        arrayList8 = arrayList6;
                        if (objE == null) {
                            wv0Var = wv0.x;
                            gu3 gu3Var4 = gu3.a;
                            strB = gu3.B();
                            ttjVar4.v = arrayList8;
                            ttjVar4.w = null;
                            ttjVar4.x = arrayList7;
                            ttjVar4.y = null;
                            ttjVar4.z = null;
                            ttjVar4.A = i8;
                            ttjVar4.B = i9;
                            ttjVar4.C = z5;
                            ttjVar4.D = z6;
                            ttjVar4.G = 5;
                            if (zsgVar.a0(wv0Var, strB, ttjVar4) != jc3Var) {
                                arrayList9 = arrayList8;
                            }
                        } else {
                            arrayList6 = arrayList8;
                            arrayList5 = arrayList7;
                        }
                    }
                }
                arrayList5.size();
                arrayList6.size();
                return new xbj(arrayList6.size(), arrayList6.size() - arrayList5.size(), 4);
            }
            return jc3Var;
        }
        if (i11 == 3) {
            z3 = ttjVar.D;
            boolean z8 = ttjVar.C;
            i6 = ttjVar.B;
            i7 = ttjVar.A;
            j1dVar2 = ttjVar.z;
            Set set2 = ttjVar.y;
            arrayList5 = ttjVar.x;
            arrayList6 = ttjVar.v;
            d26.N(objE);
            z4 = z8;
            if (((woi) objE) == null) {
                throw new xvj("Active backend changed mid-pull");
            }
            if (j1dVar2.q) {
                wv0 wv0Var10 = wv0.x;
                ttjVar.v = arrayList6;
                ttjVar.w = null;
                ttjVar.x = arrayList5;
                ttjVar.y = null;
                ttjVar.z = null;
                ttjVar.A = i7;
                ttjVar.B = i6;
                ttjVar.C = z4;
                ttjVar.D = z3;
                ttjVar.G = 4;
                objE = zsgVar.r(wv0Var10, ttjVar);
                if (objE != jc3Var) {
                    i8 = i7;
                    i9 = i6;
                    z5 = z4;
                    ttjVar4 = ttjVar;
                    z6 = z3;
                    arrayList7 = arrayList5;
                    arrayList8 = arrayList6;
                    if (objE == null) {
                        wv0Var = wv0.x;
                        gu3 gu3Var5 = gu3.a;
                        strB = gu3.B();
                        ttjVar4.v = arrayList8;
                        ttjVar4.w = null;
                        ttjVar4.x = arrayList7;
                        ttjVar4.y = null;
                        ttjVar4.z = null;
                        ttjVar4.A = i8;
                        ttjVar4.B = i9;
                        ttjVar4.C = z5;
                        ttjVar4.D = z6;
                        ttjVar4.G = 5;
                        if (zsgVar.a0(wv0Var, strB, ttjVar4) != jc3Var) {
                            arrayList9 = arrayList8;
                        }
                    } else {
                        arrayList6 = arrayList8;
                        arrayList5 = arrayList7;
                    }
                }
                return jc3Var;
            }
            arrayList5.size();
            arrayList6.size();
            return new xbj(arrayList6.size(), arrayList6.size() - arrayList5.size(), 4);
        }
        if (i11 == 4) {
            boolean z9 = ttjVar.D;
            boolean z10 = ttjVar.C;
            int i15 = ttjVar.B;
            int i16 = ttjVar.A;
            Set set3 = ttjVar.y;
            ArrayList arrayList12 = ttjVar.x;
            arrayList8 = ttjVar.v;
            d26.N(objE);
            ttj ttjVar5 = ttjVar;
            z6 = z9;
            arrayList7 = arrayList12;
            i8 = i16;
            i9 = i15;
            z5 = z10;
            ttjVar4 = ttjVar5;
            if (objE == null) {
                wv0Var = wv0.x;
                gu3 gu3Var6 = gu3.a;
                strB = gu3.B();
                ttjVar4.v = arrayList8;
                ttjVar4.w = null;
                ttjVar4.x = arrayList7;
                ttjVar4.y = null;
                ttjVar4.z = null;
                ttjVar4.A = i8;
                ttjVar4.B = i9;
                ttjVar4.C = z5;
                ttjVar4.D = z6;
                ttjVar4.G = 5;
                if (zsgVar.a0(wv0Var, strB, ttjVar4) != jc3Var) {
                    arrayList9 = arrayList8;
                }
                return jc3Var;
            }
            arrayList6 = arrayList8;
            arrayList5 = arrayList7;
            arrayList5.size();
            arrayList6.size();
            return new xbj(arrayList6.size(), arrayList6.size() - arrayList5.size(), 4);
        }
        if (i11 != 5) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        Set set4 = ttjVar.y;
        arrayList7 = ttjVar.x;
        arrayList9 = ttjVar.v;
        d26.N(objE);
        arrayList5 = arrayList7;
        arrayList6 = arrayList9;
        arrayList5.size();
        arrayList6.size();
        return new xbj(arrayList6.size(), arrayList6.size() - arrayList5.size(), 4);
    }
}
