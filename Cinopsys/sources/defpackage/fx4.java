package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class fx4 {
    public final wv0 a;
    public final Map b;
    public final w6j c;
    public final lxc d;
    public final kfa e;
    public final obi f;
    public final zsg g;
    public final ce5 h;
    public final fpc i;
    public final m62 j;
    public final n5g k;
    public final oyc l;
    public ri2 m;
    public iqh n;
    public eb1 o;
    public p4g p;

    public fx4(wv0 wv0Var, Map map, w6j w6jVar, lxc lxcVar, kfa kfaVar, obi obiVar, zsg zsgVar, ce5 ce5Var, fpc fpcVar, m62 m62Var) {
        wv0Var.getClass();
        map.getClass();
        w6jVar.getClass();
        lxcVar.getClass();
        kfaVar.getClass();
        obiVar.getClass();
        zsgVar.getClass();
        ce5Var.getClass();
        fpcVar.getClass();
        m62Var.getClass();
        this.a = wv0Var;
        this.b = map;
        this.c = w6jVar;
        this.d = lxcVar;
        this.e = kfaVar;
        this.f = obiVar;
        this.g = zsgVar;
        this.h = ce5Var;
        this.i = fpcVar;
        this.j = m62Var;
        vdb vdbVar = vdb.v;
        vdbVar.getClass();
        n5g n5gVarA = o5g.a(new ix4(null, vdbVar, deb.v, false, null, false, false, false, null, false, null, false, null));
        this.k = n5gVarA;
        this.l = rn3.s(n5gVarA);
    }

    public final void a(hx4 hx4Var, zwh zwhVar, String str) {
        ri2 ri2Var = this.m;
        if (ri2Var != null) {
            i53.A(ri2Var, null, null, new kd(this, hx4Var, zwhVar, str, (ja3) null), 3);
        } else {
            e77.X("scope");
            throw null;
        }
    }

    public final void b(ri2 ri2Var, eb1 eb1Var) {
        this.m = ri2Var;
        this.o = eb1Var;
        ja3 ja3Var = null;
        this.n = new iqh(ri2Var, this.g, new or4(this, (byte) 3), new yw4(this, ja3Var, (byte) 0), new yw4(this, ja3Var, (byte) 1), new yw4(this, ja3Var, (byte) 2));
    }

    public final void c() {
        iqh iqhVar = this.n;
        ja3 ja3Var = null;
        if (iqhVar == null) {
            e77.X("unwatchConfirmation");
            throw null;
        }
        tx4 tx4Var = (tx4) iqhVar.g;
        if (tx4Var == null) {
            return;
        }
        iqhVar.g = null;
        ((gt5) iqhVar.c).j(null);
        i53.A((ri2) iqhVar.a, null, null, new sj2(false, (Object) iqhVar, (Object) tx4Var, ja3Var, (byte) 2), 3);
    }

    public final void d() {
        iqh iqhVar = this.n;
        ja3 ja3Var = null;
        if (iqhVar == null) {
            e77.X("unwatchConfirmation");
            throw null;
        }
        tx4 tx4Var = (tx4) iqhVar.g;
        if (tx4Var == null) {
            return;
        }
        iqhVar.g = null;
        ((gt5) iqhVar.c).j(null);
        i53.A((ri2) iqhVar.a, null, null, new sj2(true, (Object) iqhVar, (Object) tx4Var, ja3Var, (byte) 2), 3);
    }

    public final void e() {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.k;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, ix4.a((ix4) value, null, null, null, false, null, false, false, false, null, false, null, false, null, 6143)));
    }

    public final void f(int i) {
        hx4 hx4Var = ((ix4) this.k.getValue()).a;
        if (hx4Var == null) {
            return;
        }
        ri2 ri2Var = this.m;
        ja3 ja3Var = null;
        if (ri2Var != null) {
            i53.A(ri2Var, null, null, new zw4(this, hx4Var, i, ja3Var, (byte) 0), 3);
        } else {
            e77.X("scope");
            throw null;
        }
    }

    public final void g() {
        n5g n5gVar;
        Object value;
        vdb vdbVar;
        p4g p4gVar = this.p;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.p = null;
        do {
            n5gVar = this.k;
            value = n5gVar.getValue();
            vdbVar = vdb.v;
            vdbVar.getClass();
        } while (!n5gVar.i(value, ix4.a((ix4) value, null, vdbVar, deb.v, false, null, false, false, false, null, false, null, false, null, 8184)));
    }

    public final void h() {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.k;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, ix4.a((ix4) value, null, null, null, false, null, false, false, false, null, false, null, false, null, 7807)));
    }

    public final void i() {
        iqh iqhVar = this.n;
        if (iqhVar == null) {
            e77.X("unwatchConfirmation");
            throw null;
        }
        iqhVar.g = null;
        ((gt5) iqhVar.c).j(null);
    }

    public final oyc j() {
        return this.l;
    }

    public final void k() {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.k;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, ix4.a((ix4) value, null, null, null, false, null, false, false, false, null, false, null, false, null, 8167)));
    }

    public final void l(int i) {
        Object next;
        hx4 hx4Var = ((ix4) this.k.getValue()).a;
        if (hx4Var != null) {
            Iterator<E> it = hx4Var.d.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((zwh) next).b != i);
            zwh zwhVar = (zwh) next;
            if (zwhVar == null) {
                return;
            }
            q52 q52Var = new q52(new s82(hx4Var.c, i, zwhVar.h, hx4Var.m, String.valueOf(zwhVar.f.a), hx4Var.a, cg5.m(hx4Var.b, " - ", lt4.x(hx4Var.c, i)), hx4Var.f, null));
            ri2 ri2Var = this.m;
            if (ri2Var != null) {
                this.j.a(q52Var, ri2Var);
            } else {
                e77.X("scope");
                throw null;
            }
        }
    }

    public final void m(int i) {
        Integer num;
        n5g n5gVar = this.k;
        hx4 hx4Var = ((ix4) n5gVar.getValue()).a;
        if (hx4Var == null || (num = hx4Var.m) == null) {
            return;
        }
        int iIntValue = num.intValue();
        ix4 ix4Var = (ix4) n5gVar.getValue();
        if (ix4Var.b.containsKey(Integer.valueOf(i)) || ix4Var.c.contains(Integer.valueOf(i))) {
            return;
        }
        ri2 ri2Var = this.m;
        if (ri2Var != null) {
            i53.A(ri2Var, null, null, new k44(this, iIntValue, hx4Var, i, (ja3) null), 3);
        } else {
            e77.X("scope");
            throw null;
        }
    }

    public final void n(int i, int i2, String str, String str2) {
        str.getClass();
        str2.getClass();
        w(new xw4(str, i, i2, str2));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0105  */
    /* JADX WARN: Code duplicated, block: B:31:0x0125  */
    /* JADX WARN: Code duplicated, block: B:32:0x012c  */
    /* JADX WARN: Code duplicated, block: B:35:0x014b  */
    /* JADX WARN: Code duplicated, block: B:36:0x015f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0165  */
    /* JADX WARN: Code duplicated, block: B:41:0x017e  */
    /* JADX WARN: Code duplicated, block: B:45:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:47:0x01a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:50:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:53:0x01c5 A[LOOP:2: B:49:0x01b1->B:53:0x01c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:57:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:60:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:63:0x021a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0243 A[PHI: r1 r2 r4 r5 r9 r10 r11 r13 r14
      0x0243: PHI (r1v8 int) = (r1v6 int), (r1v9 int) binds: [B:65:0x0241, B:15:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0243: PHI (r2v41 java.lang.Object) = (r2v40 java.lang.Object), (r2v1 java.lang.Object) binds: [B:65:0x0241, B:15:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0243: PHI (r4v9 int) = (r4v7 int), (r4v10 int) binds: [B:65:0x0241, B:15:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0243: PHI (r5v12 int) = (r5v10 int), (r5v14 int) binds: [B:65:0x0241, B:15:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0243: PHI (r9v23 java.util.Map) = (r9v21 java.util.Map), (r9v25 java.util.Map) binds: [B:65:0x0241, B:15:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0243: PHI (r10v18 java.util.Map) = (r10v15 java.util.Map), (r10v20 java.util.Map) binds: [B:65:0x0241, B:15:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0243: PHI (r11v11 java.util.ArrayList) = (r11v8 java.util.ArrayList), (r11v13 java.util.ArrayList) binds: [B:65:0x0241, B:15:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0243: PHI (r13v9 java.lang.String) = (r13v6 java.lang.String), (r13v11 java.lang.String) binds: [B:65:0x0241, B:15:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0243: PHI (r14v15 hx4) = (r14v13 hx4), (r14v20 hx4) binds: [B:65:0x0241, B:15:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x0269  */
    /* JADX WARN: Code duplicated, block: B:72:0x029f  */
    /* JADX WARN: Code duplicated, block: B:78:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x0333  */
    /* JADX WARN: Code duplicated, block: B:83:0x033c  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x01c3 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x014b, please report this as an issue */
    public final Object o(hx4 hx4Var, Integer num, int i, la3 la3Var) {
        bx4 bx4Var;
        int i2;
        int i3;
        String str;
        Integer num2;
        hx4 hx4Var2;
        ArrayList arrayList;
        Iterator it;
        Integer num3;
        int iU;
        Object objV;
        ArrayList arrayList2;
        int i4;
        String str2;
        int i5;
        int size;
        int i6;
        int i7;
        Object obj;
        Integer numH0;
        int iIntValue;
        ea8 ea8Var;
        String str3;
        String str4;
        bzh bzhVar;
        Map map;
        Object objV2;
        Map map2;
        String str5;
        hx4 hx4Var3;
        ArrayList arrayList3;
        Map map3;
        Map map4;
        hx4 hx4Var4;
        Object objV3;
        Map map5;
        Map map6;
        int i8;
        String str6;
        Map map7;
        ArrayList arrayList4;
        hx4 hx4Var5;
        Map map8;
        hx4 hx4Var6;
        Object objV4;
        Map map9;
        hx4 hx4Var7;
        Map map10;
        int i9;
        Map map11;
        n5g n5gVar;
        Object value;
        hx4 hx4VarA;
        vdb vdbVar;
        p4g p4gVar;
        kh5 kh5Var;
        ri2 ri2Var;
        if (la3Var instanceof bx4) {
            bx4Var = (bx4) la3Var;
            int i10 = bx4Var.I;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bx4Var.I = i10 - Integer.MIN_VALUE;
            } else {
                bx4Var = new bx4(this, la3Var);
            }
        } else {
            bx4Var = new bx4(this, la3Var);
        }
        Object objV5 = bx4Var.G;
        int i11 = bx4Var.I;
        kfa kfaVar = this.e;
        lxc lxcVar = this.d;
        w6j w6jVar = this.c;
        boolean z = true;
        jc3 jc3Var = jc3.q;
        switch (i11) {
            case 0:
                d26.N(objV5);
                String str7 = hx4Var.a;
                i2 = hx4Var.c;
                w73 w73Var = (w73) this.b.get(this.a);
                if (w73Var == null) {
                    return Boolean.FALSE;
                }
                Integer num4 = hx4Var.m;
                bx4Var.v = hx4Var;
                bx4Var.w = num;
                bx4Var.x = str7;
                i3 = i;
                bx4Var.D = i3;
                bx4Var.E = i2;
                bx4Var.I = 1;
                Object objW = w73Var.w(i2, bx4Var, num4, str7);
                if (objW != jc3Var) {
                    str = str7;
                    objV5 = objW;
                    num2 = num;
                    hx4Var2 = hx4Var;
                    Iterable iterable = (Iterable) objV5;
                    arrayList = new ArrayList(rl2.t0(iterable, 10));
                    it = iterable.iterator();
                    while (it.hasNext()) {
                        nx4 nx4Var = (nx4) it.next();
                        int i12 = nx4Var.e;
                        boolean z2 = z;
                        int i13 = nx4Var.a;
                        Iterator it2 = it;
                        String str8 = nx4Var.b;
                        String str9 = nx4Var.h;
                        numH0 = edg.H0(nx4Var.f);
                        if (numH0 != null) {
                            iIntValue = numH0.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        yyh yyhVar = new yyh(iIntValue, 126, null, null, null);
                        Integer num5 = nx4Var.g;
                        Double d = nx4Var.i;
                        Integer num6 = nx4Var.j;
                        ea8Var = nx4Var.c;
                        Integer num7 = num2;
                        if (ea8Var != null) {
                            str3 = ea8Var + "T00:00:00.000Z";
                        } else {
                            str3 = null;
                        }
                        str4 = nx4Var.d;
                        if (str4 != null) {
                            bzhVar = new bzh(63, null, null, bn1.N(xcg.f1(str4, "https://")));
                        } else {
                            bzhVar = null;
                        }
                        arrayList.add(new zwh(i12, i13, str8, yyhVar, str9, num5, d, num6, str3, null, bzhVar, 128020));
                        it = it2;
                        num2 = num7;
                        z = z2;
                    }
                    num3 = num2;
                    if (arrayList.isEmpty()) {
                        return Boolean.FALSE;
                    }
                    if (num3 != null) {
                        size = arrayList.size();
                        i6 = 0;
                        i7 = 0;
                        while (true) {
                            if (i7 < size) {
                                obj = arrayList.get(i7);
                                i7++;
                                if (((zwh) obj).b == num3.intValue()) {
                                    iU = i6;
                                } else {
                                    i6++;
                                }
                            } else {
                                iU = -1;
                            }
                        }
                        if (iU < 0) {
                            iU = 0;
                        }
                    } else {
                        iU = zsk.u(i3, 0, arrayList.size() - 1);
                    }
                    f42 f42VarV = w6jVar.v(i2, str);
                    bx4Var.v = hx4Var2;
                    bx4Var.w = null;
                    bx4Var.x = str;
                    bx4Var.y = arrayList;
                    bx4Var.D = i3;
                    bx4Var.E = i2;
                    bx4Var.F = iU;
                    bx4Var.I = 2;
                    objV = bf3.v(f42VarV, bx4Var);
                    if (objV != jc3Var) {
                        arrayList2 = arrayList;
                        i4 = iU;
                        objV5 = objV;
                        str2 = str;
                        i5 = i3;
                        map = (Map) objV5;
                        f42 f42VarU = lxcVar.u(i2, str2);
                        bx4Var.v = hx4Var2;
                        bx4Var.w = null;
                        bx4Var.x = str2;
                        bx4Var.y = arrayList2;
                        bx4Var.z = map;
                        bx4Var.D = i5;
                        bx4Var.E = i2;
                        bx4Var.F = i4;
                        bx4Var.I = 3;
                        objV2 = bf3.v(f42VarU, bx4Var);
                        if (objV2 != jc3Var) {
                            String str10 = str2;
                            map2 = map;
                            objV5 = objV2;
                            str5 = str10;
                            hx4Var3 = hx4Var2;
                            arrayList3 = arrayList2;
                            map3 = (Map) objV5;
                            f42 f42VarW = w6jVar.w(i2, str5);
                            bx4Var.v = hx4Var3;
                            bx4Var.w = null;
                            bx4Var.x = str5;
                            bx4Var.y = arrayList3;
                            bx4Var.z = map2;
                            bx4Var.A = map3;
                            bx4Var.D = i5;
                            bx4Var.E = i2;
                            bx4Var.F = i4;
                            bx4Var.I = 4;
                            objV5 = bf3.v(f42VarW, bx4Var);
                            if (objV5 != jc3Var) {
                                map4 = (Map) objV5;
                                f42 f42VarX = w6jVar.x(i2, str5);
                                bx4Var.v = hx4Var3;
                                hx4Var4 = hx4Var3;
                                bx4Var.w = null;
                                bx4Var.x = str5;
                                bx4Var.y = arrayList3;
                                bx4Var.z = map2;
                                bx4Var.A = map3;
                                bx4Var.B = map4;
                                bx4Var.D = i5;
                                bx4Var.E = i2;
                                bx4Var.F = i4;
                                bx4Var.I = 5;
                                objV3 = bf3.v(f42VarX, bx4Var);
                                if (objV3 != jc3Var) {
                                    Map map12 = map2;
                                    map5 = map4;
                                    objV5 = objV3;
                                    map6 = map12;
                                    Map map13 = map3;
                                    i8 = i5;
                                    str6 = str5;
                                    map7 = map13;
                                    arrayList4 = arrayList3;
                                    hx4Var5 = hx4Var4;
                                    map8 = (Map) objV5;
                                    f42 f42VarU2 = kfaVar.u(i2, str6);
                                    bx4Var.v = hx4Var5;
                                    hx4Var6 = hx4Var5;
                                    bx4Var.w = null;
                                    bx4Var.x = str6;
                                    bx4Var.y = arrayList4;
                                    bx4Var.z = map6;
                                    bx4Var.A = map7;
                                    bx4Var.B = map5;
                                    bx4Var.C = map8;
                                    bx4Var.D = i8;
                                    bx4Var.E = i2;
                                    bx4Var.F = i4;
                                    bx4Var.I = 6;
                                    objV4 = bf3.v(f42VarU2, bx4Var);
                                    if (objV4 != jc3Var) {
                                        map9 = map5;
                                        hx4Var7 = hx4Var6;
                                        map10 = map8;
                                        objV5 = objV4;
                                        i9 = i4;
                                        map11 = (Map) objV5;
                                        do {
                                            n5gVar = this.k;
                                            value = n5gVar.getValue();
                                            hx4VarA = hx4.a(hx4Var7, ayc.h0(arrayList4), i9, ayc.l0(map7), ayc.l0(map6), ayc.l0(map9), ayc.l0(map10), ayc.l0(map11), 30759);
                                            vdbVar = vdb.v;
                                            vdbVar.getClass();
                                        } while (!n5gVar.i(value, ix4.a((ix4) value, hx4VarA, vdbVar, deb.v, false, null, false, false, false, null, false, null, false, null, 8184)));
                                        p4gVar = this.p;
                                        ja3 ja3Var = null;
                                        if (p4gVar != null) {
                                            p4gVar.l(null);
                                        }
                                        kh5Var = new kh5(bv3.n(w6jVar.v(i2, str6), lxcVar.u(i2, str6), w6jVar.w(i2, str6), w6jVar.x(i2, str6), kfaVar.u(i2, str6), new ax4(ja3Var, (byte) 0)), new p6(this, ja3Var, (byte) 19), (byte) 2);
                                        ri2Var = this.m;
                                        if (ri2Var != null) {
                                            this.p = ual.Q(kh5Var, ri2Var);
                                            return Boolean.TRUE;
                                        }
                                        e77.X("scope");
                                        throw null;
                                    }
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 1:
                int i14 = bx4Var.E;
                int i15 = bx4Var.D;
                str = bx4Var.x;
                num2 = bx4Var.w;
                hx4Var2 = bx4Var.v;
                d26.N(objV5);
                i3 = i15;
                i2 = i14;
                Iterable iterable2 = (Iterable) objV5;
                arrayList = new ArrayList(rl2.t0(iterable2, 10));
                it = iterable2.iterator();
                while (it.hasNext()) {
                    nx4 nx4Var2 = (nx4) it.next();
                    int i16 = nx4Var2.e;
                    boolean z3 = z;
                    int i17 = nx4Var2.a;
                    Iterator it3 = it;
                    String str11 = nx4Var2.b;
                    String str12 = nx4Var2.h;
                    numH0 = edg.H0(nx4Var2.f);
                    if (numH0 != null) {
                        iIntValue = numH0.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    yyh yyhVar2 = new yyh(iIntValue, 126, null, null, null);
                    Integer num8 = nx4Var2.g;
                    Double d2 = nx4Var2.i;
                    Integer num9 = nx4Var2.j;
                    ea8Var = nx4Var2.c;
                    Integer num10 = num2;
                    if (ea8Var != null) {
                        str3 = ea8Var + "T00:00:00.000Z";
                    } else {
                        str3 = null;
                    }
                    str4 = nx4Var2.d;
                    if (str4 != null) {
                        bzhVar = new bzh(63, null, null, bn1.N(xcg.f1(str4, "https://")));
                    } else {
                        bzhVar = null;
                    }
                    arrayList.add(new zwh(i16, i17, str11, yyhVar2, str12, num8, d2, num9, str3, null, bzhVar, 128020));
                    it = it3;
                    num2 = num10;
                    z = z3;
                }
                num3 = num2;
                if (arrayList.isEmpty()) {
                    return Boolean.FALSE;
                }
                if (num3 != null) {
                    size = arrayList.size();
                    i6 = 0;
                    i7 = 0;
                    while (true) {
                        if (i7 < size) {
                            obj = arrayList.get(i7);
                            i7++;
                            if (((zwh) obj).b == num3.intValue()) {
                                iU = i6;
                            } else {
                                i6++;
                            }
                        } else {
                            iU = -1;
                        }
                    }
                    if (iU < 0) {
                        iU = 0;
                    }
                } else {
                    iU = zsk.u(i3, 0, arrayList.size() - 1);
                }
                f42 f42VarV2 = w6jVar.v(i2, str);
                bx4Var.v = hx4Var2;
                bx4Var.w = null;
                bx4Var.x = str;
                bx4Var.y = arrayList;
                bx4Var.D = i3;
                bx4Var.E = i2;
                bx4Var.F = iU;
                bx4Var.I = 2;
                objV = bf3.v(f42VarV2, bx4Var);
                if (objV != jc3Var) {
                    arrayList2 = arrayList;
                    i4 = iU;
                    objV5 = objV;
                    str2 = str;
                    i5 = i3;
                    map = (Map) objV5;
                    f42 f42VarU3 = lxcVar.u(i2, str2);
                    bx4Var.v = hx4Var2;
                    bx4Var.w = null;
                    bx4Var.x = str2;
                    bx4Var.y = arrayList2;
                    bx4Var.z = map;
                    bx4Var.D = i5;
                    bx4Var.E = i2;
                    bx4Var.F = i4;
                    bx4Var.I = 3;
                    objV2 = bf3.v(f42VarU3, bx4Var);
                    if (objV2 != jc3Var) {
                        String str13 = str2;
                        map2 = map;
                        objV5 = objV2;
                        str5 = str13;
                        hx4Var3 = hx4Var2;
                        arrayList3 = arrayList2;
                        map3 = (Map) objV5;
                        f42 f42VarW2 = w6jVar.w(i2, str5);
                        bx4Var.v = hx4Var3;
                        bx4Var.w = null;
                        bx4Var.x = str5;
                        bx4Var.y = arrayList3;
                        bx4Var.z = map2;
                        bx4Var.A = map3;
                        bx4Var.D = i5;
                        bx4Var.E = i2;
                        bx4Var.F = i4;
                        bx4Var.I = 4;
                        objV5 = bf3.v(f42VarW2, bx4Var);
                        if (objV5 != jc3Var) {
                            map4 = (Map) objV5;
                            f42 f42VarX2 = w6jVar.x(i2, str5);
                            bx4Var.v = hx4Var3;
                            hx4Var4 = hx4Var3;
                            bx4Var.w = null;
                            bx4Var.x = str5;
                            bx4Var.y = arrayList3;
                            bx4Var.z = map2;
                            bx4Var.A = map3;
                            bx4Var.B = map4;
                            bx4Var.D = i5;
                            bx4Var.E = i2;
                            bx4Var.F = i4;
                            bx4Var.I = 5;
                            objV3 = bf3.v(f42VarX2, bx4Var);
                            if (objV3 != jc3Var) {
                                Map map14 = map2;
                                map5 = map4;
                                objV5 = objV3;
                                map6 = map14;
                                Map map15 = map3;
                                i8 = i5;
                                str6 = str5;
                                map7 = map15;
                                arrayList4 = arrayList3;
                                hx4Var5 = hx4Var4;
                                map8 = (Map) objV5;
                                f42 f42VarU4 = kfaVar.u(i2, str6);
                                bx4Var.v = hx4Var5;
                                hx4Var6 = hx4Var5;
                                bx4Var.w = null;
                                bx4Var.x = str6;
                                bx4Var.y = arrayList4;
                                bx4Var.z = map6;
                                bx4Var.A = map7;
                                bx4Var.B = map5;
                                bx4Var.C = map8;
                                bx4Var.D = i8;
                                bx4Var.E = i2;
                                bx4Var.F = i4;
                                bx4Var.I = 6;
                                objV4 = bf3.v(f42VarU4, bx4Var);
                                if (objV4 != jc3Var) {
                                    map9 = map5;
                                    hx4Var7 = hx4Var6;
                                    map10 = map8;
                                    objV5 = objV4;
                                    i9 = i4;
                                    map11 = (Map) objV5;
                                    do {
                                        n5gVar = this.k;
                                        value = n5gVar.getValue();
                                        hx4VarA = hx4.a(hx4Var7, ayc.h0(arrayList4), i9, ayc.l0(map7), ayc.l0(map6), ayc.l0(map9), ayc.l0(map10), ayc.l0(map11), 30759);
                                        vdbVar = vdb.v;
                                        vdbVar.getClass();
                                    } while (!n5gVar.i(value, ix4.a((ix4) value, hx4VarA, vdbVar, deb.v, false, null, false, false, false, null, false, null, false, null, 8184)));
                                    p4gVar = this.p;
                                    ja3 ja3Var2 = null;
                                    if (p4gVar != null) {
                                        p4gVar.l(null);
                                    }
                                    kh5Var = new kh5(bv3.n(w6jVar.v(i2, str6), lxcVar.u(i2, str6), w6jVar.w(i2, str6), w6jVar.x(i2, str6), kfaVar.u(i2, str6), new ax4(ja3Var2, (byte) 0)), new p6(this, ja3Var2, (byte) 19), (byte) 2);
                                    ri2Var = this.m;
                                    if (ri2Var != null) {
                                        this.p = ual.Q(kh5Var, ri2Var);
                                        return Boolean.TRUE;
                                    }
                                    e77.X("scope");
                                    throw null;
                                }
                            }
                        }
                    }
                }
                return jc3Var;
            case 2:
                i4 = bx4Var.F;
                i2 = bx4Var.E;
                i5 = bx4Var.D;
                arrayList2 = bx4Var.y;
                str2 = bx4Var.x;
                hx4Var2 = bx4Var.v;
                d26.N(objV5);
                map = (Map) objV5;
                f42 f42VarU5 = lxcVar.u(i2, str2);
                bx4Var.v = hx4Var2;
                bx4Var.w = null;
                bx4Var.x = str2;
                bx4Var.y = arrayList2;
                bx4Var.z = map;
                bx4Var.D = i5;
                bx4Var.E = i2;
                bx4Var.F = i4;
                bx4Var.I = 3;
                objV2 = bf3.v(f42VarU5, bx4Var);
                if (objV2 != jc3Var) {
                    String str14 = str2;
                    map2 = map;
                    objV5 = objV2;
                    str5 = str14;
                    hx4Var3 = hx4Var2;
                    arrayList3 = arrayList2;
                    map3 = (Map) objV5;
                    f42 f42VarW3 = w6jVar.w(i2, str5);
                    bx4Var.v = hx4Var3;
                    bx4Var.w = null;
                    bx4Var.x = str5;
                    bx4Var.y = arrayList3;
                    bx4Var.z = map2;
                    bx4Var.A = map3;
                    bx4Var.D = i5;
                    bx4Var.E = i2;
                    bx4Var.F = i4;
                    bx4Var.I = 4;
                    objV5 = bf3.v(f42VarW3, bx4Var);
                    if (objV5 != jc3Var) {
                        map4 = (Map) objV5;
                        f42 f42VarX3 = w6jVar.x(i2, str5);
                        bx4Var.v = hx4Var3;
                        hx4Var4 = hx4Var3;
                        bx4Var.w = null;
                        bx4Var.x = str5;
                        bx4Var.y = arrayList3;
                        bx4Var.z = map2;
                        bx4Var.A = map3;
                        bx4Var.B = map4;
                        bx4Var.D = i5;
                        bx4Var.E = i2;
                        bx4Var.F = i4;
                        bx4Var.I = 5;
                        objV3 = bf3.v(f42VarX3, bx4Var);
                        if (objV3 != jc3Var) {
                            Map map16 = map2;
                            map5 = map4;
                            objV5 = objV3;
                            map6 = map16;
                            Map map17 = map3;
                            i8 = i5;
                            str6 = str5;
                            map7 = map17;
                            arrayList4 = arrayList3;
                            hx4Var5 = hx4Var4;
                            map8 = (Map) objV5;
                            f42 f42VarU6 = kfaVar.u(i2, str6);
                            bx4Var.v = hx4Var5;
                            hx4Var6 = hx4Var5;
                            bx4Var.w = null;
                            bx4Var.x = str6;
                            bx4Var.y = arrayList4;
                            bx4Var.z = map6;
                            bx4Var.A = map7;
                            bx4Var.B = map5;
                            bx4Var.C = map8;
                            bx4Var.D = i8;
                            bx4Var.E = i2;
                            bx4Var.F = i4;
                            bx4Var.I = 6;
                            objV4 = bf3.v(f42VarU6, bx4Var);
                            if (objV4 != jc3Var) {
                                map9 = map5;
                                hx4Var7 = hx4Var6;
                                map10 = map8;
                                objV5 = objV4;
                                i9 = i4;
                                map11 = (Map) objV5;
                                do {
                                    n5gVar = this.k;
                                    value = n5gVar.getValue();
                                    hx4VarA = hx4.a(hx4Var7, ayc.h0(arrayList4), i9, ayc.l0(map7), ayc.l0(map6), ayc.l0(map9), ayc.l0(map10), ayc.l0(map11), 30759);
                                    vdbVar = vdb.v;
                                    vdbVar.getClass();
                                } while (!n5gVar.i(value, ix4.a((ix4) value, hx4VarA, vdbVar, deb.v, false, null, false, false, false, null, false, null, false, null, 8184)));
                                p4gVar = this.p;
                                ja3 ja3Var3 = null;
                                if (p4gVar != null) {
                                    p4gVar.l(null);
                                }
                                kh5Var = new kh5(bv3.n(w6jVar.v(i2, str6), lxcVar.u(i2, str6), w6jVar.w(i2, str6), w6jVar.x(i2, str6), kfaVar.u(i2, str6), new ax4(ja3Var3, (byte) 0)), new p6(this, ja3Var3, (byte) 19), (byte) 2);
                                ri2Var = this.m;
                                if (ri2Var != null) {
                                    this.p = ual.Q(kh5Var, ri2Var);
                                    return Boolean.TRUE;
                                }
                                e77.X("scope");
                                throw null;
                            }
                        }
                    }
                }
                return jc3Var;
            case 3:
                i4 = bx4Var.F;
                i2 = bx4Var.E;
                i5 = bx4Var.D;
                Map map18 = bx4Var.z;
                ArrayList arrayList5 = bx4Var.y;
                String str15 = bx4Var.x;
                hx4 hx4Var8 = bx4Var.v;
                d26.N(objV5);
                hx4Var3 = hx4Var8;
                str5 = str15;
                arrayList3 = arrayList5;
                map2 = map18;
                map3 = (Map) objV5;
                f42 f42VarW4 = w6jVar.w(i2, str5);
                bx4Var.v = hx4Var3;
                bx4Var.w = null;
                bx4Var.x = str5;
                bx4Var.y = arrayList3;
                bx4Var.z = map2;
                bx4Var.A = map3;
                bx4Var.D = i5;
                bx4Var.E = i2;
                bx4Var.F = i4;
                bx4Var.I = 4;
                objV5 = bf3.v(f42VarW4, bx4Var);
                if (objV5 != jc3Var) {
                    map4 = (Map) objV5;
                    f42 f42VarX4 = w6jVar.x(i2, str5);
                    bx4Var.v = hx4Var3;
                    hx4Var4 = hx4Var3;
                    bx4Var.w = null;
                    bx4Var.x = str5;
                    bx4Var.y = arrayList3;
                    bx4Var.z = map2;
                    bx4Var.A = map3;
                    bx4Var.B = map4;
                    bx4Var.D = i5;
                    bx4Var.E = i2;
                    bx4Var.F = i4;
                    bx4Var.I = 5;
                    objV3 = bf3.v(f42VarX4, bx4Var);
                    if (objV3 != jc3Var) {
                        Map map19 = map2;
                        map5 = map4;
                        objV5 = objV3;
                        map6 = map19;
                        Map map110 = map3;
                        i8 = i5;
                        str6 = str5;
                        map7 = map110;
                        arrayList4 = arrayList3;
                        hx4Var5 = hx4Var4;
                        map8 = (Map) objV5;
                        f42 f42VarU7 = kfaVar.u(i2, str6);
                        bx4Var.v = hx4Var5;
                        hx4Var6 = hx4Var5;
                        bx4Var.w = null;
                        bx4Var.x = str6;
                        bx4Var.y = arrayList4;
                        bx4Var.z = map6;
                        bx4Var.A = map7;
                        bx4Var.B = map5;
                        bx4Var.C = map8;
                        bx4Var.D = i8;
                        bx4Var.E = i2;
                        bx4Var.F = i4;
                        bx4Var.I = 6;
                        objV4 = bf3.v(f42VarU7, bx4Var);
                        if (objV4 != jc3Var) {
                            map9 = map5;
                            hx4Var7 = hx4Var6;
                            map10 = map8;
                            objV5 = objV4;
                            i9 = i4;
                            map11 = (Map) objV5;
                            do {
                                n5gVar = this.k;
                                value = n5gVar.getValue();
                                hx4VarA = hx4.a(hx4Var7, ayc.h0(arrayList4), i9, ayc.l0(map7), ayc.l0(map6), ayc.l0(map9), ayc.l0(map10), ayc.l0(map11), 30759);
                                vdbVar = vdb.v;
                                vdbVar.getClass();
                            } while (!n5gVar.i(value, ix4.a((ix4) value, hx4VarA, vdbVar, deb.v, false, null, false, false, false, null, false, null, false, null, 8184)));
                            p4gVar = this.p;
                            ja3 ja3Var4 = null;
                            if (p4gVar != null) {
                                p4gVar.l(null);
                            }
                            kh5Var = new kh5(bv3.n(w6jVar.v(i2, str6), lxcVar.u(i2, str6), w6jVar.w(i2, str6), w6jVar.x(i2, str6), kfaVar.u(i2, str6), new ax4(ja3Var4, (byte) 0)), new p6(this, ja3Var4, (byte) 19), (byte) 2);
                            ri2Var = this.m;
                            if (ri2Var != null) {
                                this.p = ual.Q(kh5Var, ri2Var);
                                return Boolean.TRUE;
                            }
                            e77.X("scope");
                            throw null;
                        }
                    }
                }
                return jc3Var;
            case 4:
                i4 = bx4Var.F;
                i2 = bx4Var.E;
                i5 = bx4Var.D;
                map3 = bx4Var.A;
                map2 = bx4Var.z;
                arrayList3 = bx4Var.y;
                str5 = bx4Var.x;
                hx4Var3 = bx4Var.v;
                d26.N(objV5);
                map4 = (Map) objV5;
                f42 f42VarX5 = w6jVar.x(i2, str5);
                bx4Var.v = hx4Var3;
                hx4Var4 = hx4Var3;
                bx4Var.w = null;
                bx4Var.x = str5;
                bx4Var.y = arrayList3;
                bx4Var.z = map2;
                bx4Var.A = map3;
                bx4Var.B = map4;
                bx4Var.D = i5;
                bx4Var.E = i2;
                bx4Var.F = i4;
                bx4Var.I = 5;
                objV3 = bf3.v(f42VarX5, bx4Var);
                if (objV3 != jc3Var) {
                    Map map111 = map2;
                    map5 = map4;
                    objV5 = objV3;
                    map6 = map111;
                    Map map112 = map3;
                    i8 = i5;
                    str6 = str5;
                    map7 = map112;
                    arrayList4 = arrayList3;
                    hx4Var5 = hx4Var4;
                    map8 = (Map) objV5;
                    f42 f42VarU8 = kfaVar.u(i2, str6);
                    bx4Var.v = hx4Var5;
                    hx4Var6 = hx4Var5;
                    bx4Var.w = null;
                    bx4Var.x = str6;
                    bx4Var.y = arrayList4;
                    bx4Var.z = map6;
                    bx4Var.A = map7;
                    bx4Var.B = map5;
                    bx4Var.C = map8;
                    bx4Var.D = i8;
                    bx4Var.E = i2;
                    bx4Var.F = i4;
                    bx4Var.I = 6;
                    objV4 = bf3.v(f42VarU8, bx4Var);
                    if (objV4 != jc3Var) {
                        map9 = map5;
                        hx4Var7 = hx4Var6;
                        map10 = map8;
                        objV5 = objV4;
                        i9 = i4;
                        map11 = (Map) objV5;
                        do {
                            n5gVar = this.k;
                            value = n5gVar.getValue();
                            hx4VarA = hx4.a(hx4Var7, ayc.h0(arrayList4), i9, ayc.l0(map7), ayc.l0(map6), ayc.l0(map9), ayc.l0(map10), ayc.l0(map11), 30759);
                            vdbVar = vdb.v;
                            vdbVar.getClass();
                        } while (!n5gVar.i(value, ix4.a((ix4) value, hx4VarA, vdbVar, deb.v, false, null, false, false, false, null, false, null, false, null, 8184)));
                        p4gVar = this.p;
                        ja3 ja3Var5 = null;
                        if (p4gVar != null) {
                            p4gVar.l(null);
                        }
                        kh5Var = new kh5(bv3.n(w6jVar.v(i2, str6), lxcVar.u(i2, str6), w6jVar.w(i2, str6), w6jVar.x(i2, str6), kfaVar.u(i2, str6), new ax4(ja3Var5, (byte) 0)), new p6(this, ja3Var5, (byte) 19), (byte) 2);
                        ri2Var = this.m;
                        if (ri2Var != null) {
                            this.p = ual.Q(kh5Var, ri2Var);
                            return Boolean.TRUE;
                        }
                        e77.X("scope");
                        throw null;
                    }
                }
                return jc3Var;
            case 5:
                i4 = bx4Var.F;
                i2 = bx4Var.E;
                int i18 = bx4Var.D;
                map5 = bx4Var.B;
                map7 = bx4Var.A;
                map6 = bx4Var.z;
                arrayList4 = bx4Var.y;
                String str16 = bx4Var.x;
                hx4Var5 = bx4Var.v;
                d26.N(objV5);
                i8 = i18;
                str6 = str16;
                map8 = (Map) objV5;
                f42 f42VarU9 = kfaVar.u(i2, str6);
                bx4Var.v = hx4Var5;
                hx4Var6 = hx4Var5;
                bx4Var.w = null;
                bx4Var.x = str6;
                bx4Var.y = arrayList4;
                bx4Var.z = map6;
                bx4Var.A = map7;
                bx4Var.B = map5;
                bx4Var.C = map8;
                bx4Var.D = i8;
                bx4Var.E = i2;
                bx4Var.F = i4;
                bx4Var.I = 6;
                objV4 = bf3.v(f42VarU9, bx4Var);
                if (objV4 != jc3Var) {
                    map9 = map5;
                    hx4Var7 = hx4Var6;
                    map10 = map8;
                    objV5 = objV4;
                    i9 = i4;
                    map11 = (Map) objV5;
                    do {
                        n5gVar = this.k;
                        value = n5gVar.getValue();
                        hx4VarA = hx4.a(hx4Var7, ayc.h0(arrayList4), i9, ayc.l0(map7), ayc.l0(map6), ayc.l0(map9), ayc.l0(map10), ayc.l0(map11), 30759);
                        vdbVar = vdb.v;
                        vdbVar.getClass();
                    } while (!n5gVar.i(value, ix4.a((ix4) value, hx4VarA, vdbVar, deb.v, false, null, false, false, false, null, false, null, false, null, 8184)));
                    p4gVar = this.p;
                    ja3 ja3Var6 = null;
                    if (p4gVar != null) {
                        p4gVar.l(null);
                    }
                    kh5Var = new kh5(bv3.n(w6jVar.v(i2, str6), lxcVar.u(i2, str6), w6jVar.w(i2, str6), w6jVar.x(i2, str6), kfaVar.u(i2, str6), new ax4(ja3Var6, (byte) 0)), new p6(this, ja3Var6, (byte) 19), (byte) 2);
                    ri2Var = this.m;
                    if (ri2Var != null) {
                        this.p = ual.Q(kh5Var, ri2Var);
                        return Boolean.TRUE;
                    }
                    e77.X("scope");
                    throw null;
                }
                return jc3Var;
            case 6:
                i4 = bx4Var.F;
                i2 = bx4Var.E;
                map10 = bx4Var.C;
                map9 = bx4Var.B;
                map7 = bx4Var.A;
                map6 = bx4Var.z;
                arrayList4 = bx4Var.y;
                str6 = bx4Var.x;
                hx4 hx4Var9 = bx4Var.v;
                d26.N(objV5);
                hx4Var7 = hx4Var9;
                i9 = i4;
                map11 = (Map) objV5;
                do {
                    n5gVar = this.k;
                    value = n5gVar.getValue();
                    hx4VarA = hx4.a(hx4Var7, ayc.h0(arrayList4), i9, ayc.l0(map7), ayc.l0(map6), ayc.l0(map9), ayc.l0(map10), ayc.l0(map11), 30759);
                    vdbVar = vdb.v;
                    vdbVar.getClass();
                } while (!n5gVar.i(value, ix4.a((ix4) value, hx4VarA, vdbVar, deb.v, false, null, false, false, false, null, false, null, false, null, 8184)));
                p4gVar = this.p;
                ja3 ja3Var7 = null;
                if (p4gVar != null) {
                    p4gVar.l(null);
                }
                kh5Var = new kh5(bv3.n(w6jVar.v(i2, str6), lxcVar.u(i2, str6), w6jVar.w(i2, str6), w6jVar.x(i2, str6), kfaVar.u(i2, str6), new ax4(ja3Var7, (byte) 0)), new p6(this, ja3Var7, (byte) 19), (byte) 2);
                ri2Var = this.m;
                if (ri2Var != null) {
                    this.p = ual.Q(kh5Var, ri2Var);
                    return Boolean.TRUE;
                }
                e77.X("scope");
                throw null;
            default:
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    public final void p(double d, int i) {
        hx4 hx4Var = ((ix4) this.k.getValue()).a;
        if (hx4Var == null) {
            return;
        }
        int iQ = ul8.Q(d);
        ri2 ri2Var = this.m;
        if (ri2Var != null) {
            i53.A(ri2Var, null, null, new dx4(this, hx4Var, i, iQ, d, null), 3);
        } else {
            e77.X("scope");
            throw null;
        }
    }

    public final void q(int i) {
        hx4 hx4Var = ((ix4) this.k.getValue()).a;
        if (hx4Var == null) {
            return;
        }
        ri2 ri2Var = this.m;
        ja3 ja3Var = null;
        if (ri2Var != null) {
            i53.A(ri2Var, null, null, new p12((Object) this, (Object) hx4Var, i, ja3Var, (byte) 4), 3);
        } else {
            e77.X("scope");
            throw null;
        }
    }

    public final void r(int i, String str) {
        int i2;
        Object next;
        fx4 fx4Var = this;
        str.getClass();
        n5g n5gVar = fx4Var.k;
        hx4 hx4Var = ((ix4) n5gVar.getValue()).a;
        if (hx4Var != null) {
            Iterator<E> it = hx4Var.d.iterator();
            do {
                if (!it.hasNext()) {
                    i2 = i;
                    next = null;
                    break;
                } else {
                    next = it.next();
                    i2 = i;
                }
            } while (((zwh) next).b != i2);
            zwh zwhVar = (zwh) next;
            if (zwhVar == null) {
                return;
            }
            while (true) {
                Object value = n5gVar.getValue();
                if (n5gVar.i(value, ix4.a((ix4) value, null, null, null, false, null, false, false, false, null, true, Integer.valueOf(i2), false, null, 6271))) {
                    break;
                }
                fx4Var = this;
                i2 = i;
            }
            ri2 ri2Var = fx4Var.m;
            if (ri2Var != null) {
                i53.A(ri2Var, null, null, new ex4(fx4Var, hx4Var, i, str, zwhVar, null), 3);
            } else {
                e77.X("scope");
                throw null;
            }
        }
    }

    public final void s(int i, String str) {
        str.getClass();
        hx4 hx4Var = ((ix4) this.k.getValue()).a;
        if (hx4Var == null) {
            return;
        }
        ri2 ri2Var = this.m;
        if (ri2Var != null) {
            i53.A(ri2Var, null, null, new ps3((Object) this, (Object) hx4Var, i, (Object) str, (ja3) null, (byte) 1), 3);
        } else {
            e77.X("scope");
            throw null;
        }
    }

    public final void t(int i) {
        n5g n5gVar;
        Object value;
        do {
            n5gVar = this.k;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, ix4.a((ix4) value, null, null, null, true, Integer.valueOf(i), false, false, false, null, false, null, false, null, 8167)));
    }

    public final void u(int i) {
        if (((ix4) this.k.getValue()).a == null) {
            return;
        }
        ri2 ri2Var = this.m;
        ja3 ja3Var = null;
        if (ri2Var != null) {
            i53.A(ri2Var, null, null, new fl0(this, i, ja3Var, (byte) 2), 3);
        } else {
            e77.X("scope");
            throw null;
        }
    }

    public final void v(int i) {
        Object next;
        hx4 hx4Var = ((ix4) this.k.getValue()).a;
        if (hx4Var != null) {
            ja3 ja3Var = null;
            if (e77.i(hx4Var.h.get(Integer.valueOf(i)), Boolean.TRUE)) {
                iqh iqhVar = this.n;
                if (iqhVar == null) {
                    e77.X("unwatchConfirmation");
                    throw null;
                }
                iqhVar.b(new tx4(hx4Var.c, i, hx4Var.a));
                return;
            }
            Iterator<E> it = hx4Var.d.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((zwh) next).b != i);
            zwh zwhVar = (zwh) next;
            if (zwhVar == null) {
                return;
            }
            ri2 ri2Var = this.m;
            if (ri2Var != null) {
                i53.A(ri2Var, null, null, new xg3(this, zwhVar, hx4Var, ja3Var, (byte) 8), 3);
            } else {
                e77.X("scope");
                throw null;
            }
        }
    }

    public final void w(gt5 gt5Var) {
        n5g n5gVar;
        Object value;
        ix4 ix4VarA;
        hx4 hx4Var;
        do {
            n5gVar = this.k;
            value = n5gVar.getValue();
            ix4VarA = (ix4) value;
            hx4 hx4Var2 = ix4VarA.a;
            if (hx4Var2 != null && (hx4Var = (hx4) gt5Var.j(hx4Var2)) != null) {
                ix4VarA = ix4.a(ix4VarA, hx4Var, null, null, false, null, false, false, false, null, false, null, false, null, 8190);
            }
        } while (!n5gVar.i(value, ix4VarA));
    }
}
