package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f83 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public f83(rd4 rd4Var, o1d o1dVar, sg5 sg5Var) {
        this.q = (byte) 1;
        this.u = rd4Var;
        this.v = o1dVar;
        this.t = sg5Var;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x023c  */
    /* JADX WARN: Code duplicated, block: B:126:0x028f  */
    /* JADX WARN: Code duplicated, block: B:172:0x013a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0135 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0137 A[LOOP:1: B:32:0x00ba->B:46:0x0137, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:59:0x0173  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:99:0x0219  */
    /* JADX WARN: Code duplicated, block: B:9:0x002d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [mp4] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        e83 e83Var;
        ?? arrayList;
        Object acdVar;
        qd4 qd4Var;
        rh5 rh5Var;
        xi5 xi5Var;
        sg5 sg5Var;
        sh9 sh9VarU;
        char c;
        rpg rpgVar;
        Object obj2 = obj;
        byte b = this.q;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        Object obj3 = this.v;
        Object obj4 = this.u;
        Object obj5 = this.t;
        switch (b) {
            case 0:
                if (ja3Var instanceof e83) {
                    e83Var = (e83) ja3Var;
                    int i = e83Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        e83Var.w = i - Integer.MIN_VALUE;
                    } else {
                        e83Var = new e83(this, ja3Var);
                    }
                } else {
                    e83Var = new e83(this, ja3Var);
                }
                Object obj6 = e83Var.v;
                int i2 = e83Var.w;
                if (i2 == 0) {
                    d26.N(obj6);
                    sg5 sg5Var2 = (sg5) obj5;
                    String str = (String) obj2;
                    if (str != null) {
                        List listM1 = xcg.m1(str, new String[]{","}, 6);
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = listM1.iterator();
                        while (it.hasNext()) {
                            try {
                                acdVar = x73.valueOf(xcg.y1((String) it.next()).toString());
                            } catch (Throwable th) {
                                acdVar = new acd(th);
                            }
                            if (acdVar instanceof acd) {
                                acdVar = null;
                            }
                            x73 x73Var = (x73) acdVar;
                            if (x73Var != null) {
                                arrayList2.add(x73Var);
                            }
                            break;
                        }
                        List listY1 = ql2.y1(ql2.C1(arrayList2));
                        arrayList = new ArrayList();
                        for (Object obj7 : listY1) {
                            if (((ybe) obj3).q.containsKey((x73) obj7)) {
                                arrayList.add(obj7);
                            }
                        }
                    } else {
                        arrayList = mp4.q;
                    }
                    ArrayList arrayList3 = (ArrayList) obj4;
                    ArrayList arrayList4 = new ArrayList();
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj8 = arrayList3.get(i3);
                        i3++;
                        if (!arrayList.contains((x73) obj8)) {
                            arrayList4.add(obj8);
                        }
                    }
                    ArrayList arrayListF1 = ql2.f1(arrayList, arrayList4);
                    e83Var.w = 1;
                    if (sg5Var2.m(arrayListF1, e83Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i2 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj6);
                }
                return woiVar;
            case 1:
                o1d o1dVar = (o1d) obj3;
                rd4 rd4Var = (rd4) obj4;
                if (ja3Var instanceof qd4) {
                    qd4Var = (qd4) ja3Var;
                    int i4 = qd4Var.x;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        qd4Var.x = i4 - Integer.MIN_VALUE;
                    } else {
                        qd4Var = new qd4(this, ja3Var);
                    }
                } else {
                    qd4Var = new qd4(this, ja3Var);
                }
                Object obj9 = qd4Var.v;
                int i5 = qd4Var.x;
                if (i5 == 0) {
                    d26.N(obj9);
                    Object objJ = rd4Var.t.j(obj2);
                    Object obj10 = o1dVar.q;
                    if (obj10 == aka.a || !((Boolean) rd4Var.u.p(obj10, objJ)).booleanValue()) {
                        o1dVar.q = objJ;
                        qd4Var.x = 1;
                        if (((sg5) obj5).m(obj2, qd4Var) == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else {
                    if (i5 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj9);
                }
                return woiVar;
            case 2:
                sg5 sg5Var3 = (sg5) obj5;
                j1d j1dVar = (j1d) obj4;
                if (ja3Var instanceof rh5) {
                    rh5Var = (rh5) ja3Var;
                    int i6 = rh5Var.y;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        rh5Var.y = i6 - Integer.MIN_VALUE;
                    } else {
                        rh5Var = new rh5(this, ja3Var);
                    }
                } else {
                    rh5Var = new rh5(this, ja3Var);
                }
                Object objP = rh5Var.w;
                int i7 = rh5Var.y;
                if (i7 != 0) {
                    if (i7 != 1) {
                        if (i7 == 2) {
                            obj2 = rh5Var.v;
                            d26.N(objP);
                            if (!((Boolean) objP).booleanValue()) {
                                j1dVar.q = true;
                                rh5Var.v = null;
                                rh5Var.y = 3;
                                if (sg5Var3.m(obj2, rh5Var) == jc3Var) {
                                    return jc3Var;
                                }
                            }
                        } else if (i7 != 3) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    d26.N(objP);
                } else {
                    d26.N(objP);
                    if (j1dVar.q) {
                        rh5Var.v = null;
                        rh5Var.y = 1;
                        if (sg5Var3.m(obj2, rh5Var) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        rh5Var.v = obj2;
                        rh5Var.y = 2;
                        objP = ((ut5) obj3).p(obj2, rh5Var);
                        if (objP == jc3Var) {
                            return jc3Var;
                        }
                        if (!((Boolean) objP).booleanValue()) {
                            j1dVar.q = true;
                            rh5Var.v = null;
                            rh5Var.y = 3;
                            if (sg5Var3.m(obj2, rh5Var) == jc3Var) {
                                return jc3Var;
                            }
                        }
                    }
                }
                return woiVar;
            case 3:
                if (ja3Var instanceof xi5) {
                    xi5Var = (xi5) ja3Var;
                    int i8 = xi5Var.w;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        xi5Var.w = i8 - Integer.MIN_VALUE;
                    } else {
                        xi5Var = new xi5(this, ja3Var);
                    }
                } else {
                    xi5Var = new xi5(this, ja3Var);
                }
                Object obj11 = xi5Var.v;
                int i9 = xi5Var.w;
                if (i9 != 0) {
                    if (i9 == 1) {
                        sg5Var = xi5Var.x;
                        d26.N(obj11);
                    } else {
                        if (i9 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj11);
                    }
                    return woiVar;
                }
                d26.N(obj11);
                sg5 sg5Var4 = (sg5) obj5;
                xi5Var.x = sg5Var4;
                xi5Var.w = 1;
                Object objM0 = leg.M0(xi5Var, (ut5) obj3, (tgd) obj4, true, false);
                if (objM0 == jc3Var) {
                    return jc3Var;
                }
                sg5Var = sg5Var4;
                obj11 = objM0;
                xi5Var.x = null;
                xi5Var.w = 2;
                if (sg5Var.m(obj11, xi5Var) == jc3Var) {
                    return jc3Var;
                }
                return woiVar;
            case 4:
                int iIntValue = ((Number) obj2).intValue();
                ((rk6) obj5).C(new zf6(iIntValue));
                tj6 tj6Var = (tj6) ql2.N0(iIntValue, (List) obj4);
                if (tj6Var != null && (sh9VarU = sj6.u(tj6Var)) != null) {
                    ((gt5) obj3).j(sh9VarU);
                }
                return woiVar;
            case 5:
                ((Boolean) obj2).getClass();
                e10 e10Var = new e10((fsf) ((qgi) obj5).c.getValue());
                mzf mzfVar = (mzf) obj4;
                for (e10 e10Var2 : ql2.y1(mzfVar.u)) {
                    if (!e77.i(e10Var2, e10Var)) {
                        mzfVar.remove(e10Var2);
                    }
                }
                k3a k3aVar = (k3a) obj3;
                long[] jArr = k3aVar.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j = jArr[i10];
                        char c2 = 7;
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            int i12 = 0;
                            while (i12 < i11) {
                                if ((j & 255) < 128) {
                                    int i13 = (i10 << 3) + i12;
                                    c = c2;
                                    Object obj12 = k3aVar.b[i13];
                                    float f = k3aVar.c[i13];
                                    if (!e77.i((e10) obj12, e10Var)) {
                                        k3aVar.e--;
                                        long[] jArr2 = k3aVar.a;
                                        int i14 = k3aVar.d;
                                        int i15 = i13 >> 3;
                                        int i16 = (i13 & 7) << 3;
                                        long j2 = (jArr2[i15] & (~(255 << i16))) | (254 << i16);
                                        jArr2[i15] = j2;
                                        jArr2[(((i13 - 7) & i14) + (i14 & 7)) >> 3] = j2;
                                        k3aVar.b[i13] = null;
                                    }
                                    j >>= 8;
                                    i12++;
                                    c2 = c;
                                } else {
                                    c = c2;
                                }
                                j >>= 8;
                                i12++;
                                c2 = c;
                            }
                            if (i11 == 8) {
                                if (i10 != length) {
                                    i10++;
                                }
                            }
                        } else if (i10 != length) {
                            i10++;
                        }
                    }
                }
                return woiVar;
            default:
                if (ja3Var instanceof rpg) {
                    rpgVar = (rpg) ja3Var;
                    int i17 = rpgVar.w;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        rpgVar.w = i17 - Integer.MIN_VALUE;
                    } else {
                        rpgVar = new rpg(this, ja3Var);
                    }
                } else {
                    rpgVar = new rpg(this, ja3Var);
                }
                Object obj13 = rpgVar.v;
                int i18 = rpgVar.w;
                if (i18 == 0) {
                    d26.N(obj13);
                    sg5 sg5Var5 = (sg5) obj5;
                    t3a t3aVar = (t3a) obj2;
                    qpb qpbVar = zsg.p;
                    ((zsg) obj4).getClass();
                    Boolean bool = (Boolean) tb2.j(t3aVar, bjb.p("library_confirmed_backfill_done_", ((wv0) obj3).name()));
                    Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
                    rpgVar.w = 1;
                    if (sg5Var5.m(boolValueOf, rpgVar) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i18 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj13);
                }
                return woiVar;
        }
    }

    public f83(sg5 sg5Var, i83 i83Var, ArrayList arrayList, ybe ybeVar) {
        this.q = (byte) 0;
        this.t = sg5Var;
        this.u = arrayList;
        this.v = ybeVar;
    }

    public f83(j1d j1dVar, sg5 sg5Var, ut5 ut5Var) {
        this.q = (byte) 2;
        this.u = j1dVar;
        this.t = sg5Var;
        this.v = ut5Var;
    }

    public /* synthetic */ f83(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
    }
}
