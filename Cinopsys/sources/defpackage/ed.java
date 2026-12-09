package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ed implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sg5 t;

    public /* synthetic */ ed(sg5 sg5Var, byte b) {
        this.q = b;
        this.t = sg5Var;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:137:0x0232  */
    /* JADX WARN: Code duplicated, block: B:155:0x027c  */
    /* JADX WARN: Code duplicated, block: B:173:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:191:0x0311  */
    /* JADX WARN: Code duplicated, block: B:209:0x035c  */
    /* JADX WARN: Code duplicated, block: B:227:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:252:0x041f  */
    /* JADX WARN: Code duplicated, block: B:270:0x0469  */
    /* JADX WARN: Code duplicated, block: B:285:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:303:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:321:0x053c  */
    /* JADX WARN: Code duplicated, block: B:339:0x0586  */
    /* JADX WARN: Code duplicated, block: B:354:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:369:0x0641  */
    /* JADX WARN: Code duplicated, block: B:387:0x068b  */
    /* JADX WARN: Code duplicated, block: B:405:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:420:0x070e  */
    /* JADX WARN: Code duplicated, block: B:456:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:475:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:494:0x084a  */
    /* JADX WARN: Code duplicated, block: B:513:0x0896  */
    /* JADX WARN: Code duplicated, block: B:532:0x08e2  */
    /* JADX WARN: Code duplicated, block: B:551:0x0949  */
    /* JADX WARN: Code duplicated, block: B:66:0x0111  */
    /* JADX WARN: Code duplicated, block: B:85:0x015d  */
    /* JADX WARN: Code duplicated, block: B:9:0x002d  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) throws Exception {
        dd ddVar;
        Object objF1;
        hd hdVar;
        pj pjVar;
        rj rjVar;
        tj tjVar;
        vj vjVar;
        v90 v90Var;
        x90 x90Var;
        aa0 aa0Var;
        xa0 xa0Var;
        qy0 qy0Var;
        ty0 ty0Var;
        m51 m51Var;
        o51 o51Var;
        q51 q51Var;
        u51 u51Var;
        w51 w51Var;
        y51 y51Var;
        a61 a61Var;
        String str;
        c61 c61Var;
        e61 e61Var;
        g61 g61Var;
        i61 i61Var;
        k61 k61Var;
        m61 m61Var;
        j91 j91Var;
        l91 l91Var;
        n91 n91Var;
        p91 p91Var;
        r91 r91Var;
        byte b = this.q;
        akd akdVar = i41.u;
        woi woiVar = woi.a;
        sg5 sg5Var = this.t;
        Object obj2 = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof dd) {
                    ddVar = (dd) ja3Var;
                    int i = ddVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        ddVar.w = i - Integer.MIN_VALUE;
                    } else {
                        ddVar = new dd(this, ja3Var);
                    }
                } else {
                    ddVar = new dd(this, ja3Var);
                }
                Object obj3 = ddVar.v;
                int i2 = ddVar.w;
                if (i2 != 0) {
                    if (i2 == 1) {
                        d26.N(obj3);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj3);
                t3a t3aVar = (t3a) obj;
                String str2 = (String) t3aVar.c(id.d);
                if (str2 == null && (str2 = (String) t3aVar.c(id.f)) == null) {
                    str2 = (String) t3aVar.c(id.g);
                }
                if (str2 == null || xcg.X0(str2)) {
                    objF1 = vc.a;
                } else {
                    List<String> listM1 = xcg.m1(str2, new String[]{","}, 6);
                    ArrayList arrayList = new ArrayList();
                    for (String str3 : listM1) {
                        pp6 pp6Var = uc.t;
                        String string = xcg.y1(str3).toString();
                        pp6Var.getClass();
                        string.getClass();
                        uc ucVar = (uc) uc.u.get(string);
                        if (ucVar != null) {
                            arrayList.add(ucVar);
                        }
                    }
                    List listY1 = ql2.y1(ql2.C1(arrayList));
                    Set setD1 = ql2.D1(listY1);
                    List list = vc.a;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj4 : list) {
                        if (!setD1.contains((uc) obj4)) {
                            arrayList2.add(obj4);
                        }
                    }
                    objF1 = ql2.f1(listY1, arrayList2);
                }
                ddVar.w = 1;
                return sg5Var.m(objF1, ddVar) == obj2 ? obj2 : woiVar;
            case 1:
                if (ja3Var instanceof hd) {
                    hdVar = (hd) ja3Var;
                    int i3 = hdVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        hdVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        hdVar = new hd(this, ja3Var);
                    }
                } else {
                    hdVar = new hd(this, ja3Var);
                }
                Object obj5 = hdVar.v;
                int i4 = hdVar.w;
                if (i4 != 0) {
                    if (i4 == 1) {
                        d26.N(obj5);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj5);
                t3a t3aVar2 = (t3a) obj;
                String str4 = (String) t3aVar2.c(id.e);
                Object objA = str4 != null ? id.a(str4) : ql2.O0(id.a((String) t3aVar2.c(id.h)), id.a((String) t3aVar2.c(id.i)));
                hdVar.w = 1;
                return sg5Var.m(objA, hdVar) == obj2 ? obj2 : woiVar;
            case 2:
                if (ja3Var instanceof pj) {
                    pjVar = (pj) ja3Var;
                    int i5 = pjVar.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        pjVar.w = i5 - Integer.MIN_VALUE;
                    } else {
                        pjVar = new pj(this, ja3Var);
                    }
                } else {
                    pjVar = new pj(this, ja3Var);
                }
                Object obj6 = pjVar.v;
                int i6 = pjVar.w;
                if (i6 != 0) {
                    if (i6 == 1) {
                        d26.N(obj6);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj6);
                Boolean bool = (Boolean) ((t3a) obj).c(zj.i);
                Object objValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : true);
                pjVar.w = 1;
                return sg5Var.m(objValueOf, pjVar) == obj2 ? obj2 : woiVar;
            case 3:
                if (ja3Var instanceof rj) {
                    rjVar = (rj) ja3Var;
                    int i7 = rjVar.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        rjVar.w = i7 - Integer.MIN_VALUE;
                    } else {
                        rjVar = new rj(this, ja3Var);
                    }
                } else {
                    rjVar = new rj(this, ja3Var);
                }
                Object obj7 = rjVar.v;
                int i8 = rjVar.w;
                if (i8 != 0) {
                    if (i8 == 1) {
                        d26.N(obj7);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj7);
                Boolean bool2 = (Boolean) ((t3a) obj).c(zj.j);
                Object objValueOf2 = Boolean.valueOf(bool2 != null ? bool2.booleanValue() : true);
                rjVar.w = 1;
                return sg5Var.m(objValueOf2, rjVar) == obj2 ? obj2 : woiVar;
            case 4:
                if (ja3Var instanceof tj) {
                    tjVar = (tj) ja3Var;
                    int i9 = tjVar.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        tjVar.w = i9 - Integer.MIN_VALUE;
                    } else {
                        tjVar = new tj(this, ja3Var);
                    }
                } else {
                    tjVar = new tj(this, ja3Var);
                }
                Object obj8 = tjVar.v;
                int i10 = tjVar.w;
                if (i10 != 0) {
                    if (i10 == 1) {
                        d26.N(obj8);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj8);
                Boolean bool3 = (Boolean) ((t3a) obj).c(zj.k);
                Object objValueOf3 = Boolean.valueOf(bool3 != null ? bool3.booleanValue() : true);
                tjVar.w = 1;
                return sg5Var.m(objValueOf3, tjVar) == obj2 ? obj2 : woiVar;
            case 5:
                if (ja3Var instanceof vj) {
                    vjVar = (vj) ja3Var;
                    int i11 = vjVar.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        vjVar.w = i11 - Integer.MIN_VALUE;
                    } else {
                        vjVar = new vj(this, ja3Var);
                    }
                } else {
                    vjVar = new vj(this, ja3Var);
                }
                Object obj9 = vjVar.v;
                int i12 = vjVar.w;
                if (i12 != 0) {
                    if (i12 == 1) {
                        d26.N(obj9);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj9);
                Boolean bool4 = (Boolean) ((t3a) obj).c(zj.l);
                Object objValueOf4 = Boolean.valueOf(bool4 != null ? bool4.booleanValue() : true);
                vjVar.w = 1;
                return sg5Var.m(objValueOf4, vjVar) == obj2 ? obj2 : woiVar;
            case 6:
                if (ja3Var instanceof v90) {
                    v90Var = (v90) ja3Var;
                    int i13 = v90Var.w;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        v90Var.w = i13 - Integer.MIN_VALUE;
                    } else {
                        v90Var = new v90(this, ja3Var);
                    }
                } else {
                    v90Var = new v90(this, ja3Var);
                }
                Object obj10 = v90Var.v;
                int i14 = v90Var.w;
                if (i14 != 0) {
                    if (i14 == 1) {
                        d26.N(obj10);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj10);
                t3a t3aVar3 = (t3a) obj;
                Long l = (Long) t3aVar3.c(y90.d);
                long jLongValue = l != null ? l.longValue() : 0L;
                Integer num = (Integer) t3aVar3.c(y90.e);
                int iIntValue = num != null ? num.intValue() : 0;
                Integer num2 = (Integer) t3aVar3.c(y90.f);
                int iIntValue2 = num2 != null ? num2.intValue() : 0;
                Long l2 = (Long) t3aVar3.c(y90.g);
                long jLongValue2 = l2 != null ? l2.longValue() : 0L;
                String str5 = (String) t3aVar3.c(y90.h);
                if (str5 == null) {
                    str5 = "";
                }
                String str6 = str5;
                Long l3 = (Long) t3aVar3.c(y90.i);
                Object rq4Var = new rq4(jLongValue, iIntValue, iIntValue2, jLongValue2, str6, l3 != null ? l3.longValue() : 0L);
                v90Var.w = 1;
                return sg5Var.m(rq4Var, v90Var) == obj2 ? obj2 : woiVar;
            case 7:
                if (ja3Var instanceof x90) {
                    x90Var = (x90) ja3Var;
                    int i15 = x90Var.w;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        x90Var.w = i15 - Integer.MIN_VALUE;
                    } else {
                        x90Var = new x90(this, ja3Var);
                    }
                } else {
                    x90Var = new x90(this, ja3Var);
                }
                Object obj11 = x90Var.v;
                int i16 = x90Var.w;
                if (i16 == 0) {
                    d26.N(obj11);
                    Object objC = ((t3a) obj).c(y90.j);
                    x90Var.w = 1;
                    return sg5Var.m(objC, x90Var) == obj2 ? obj2 : woiVar;
                }
                if (i16 == 1) {
                    d26.N(obj11);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 8:
                if (ja3Var instanceof aa0) {
                    aa0Var = (aa0) ja3Var;
                    int i17 = aa0Var.w;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        aa0Var.w = i17 - Integer.MIN_VALUE;
                    } else {
                        aa0Var = new aa0(this, ja3Var);
                    }
                } else {
                    aa0Var = new aa0(this, ja3Var);
                }
                Object obj12 = aa0Var.v;
                int i18 = aa0Var.w;
                if (i18 == 0) {
                    d26.N(obj12);
                    Object objValueOf5 = Boolean.valueOf(((ds7) obj).compareTo(ds7.v) >= 0);
                    aa0Var.w = 1;
                    return sg5Var.m(objValueOf5, aa0Var) == obj2 ? obj2 : woiVar;
                }
                if (i18 == 1) {
                    d26.N(obj12);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                if (ja3Var instanceof xa0) {
                    xa0Var = (xa0) ja3Var;
                    int i19 = xa0Var.w;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        xa0Var.w = i19 - Integer.MIN_VALUE;
                    } else {
                        xa0Var = new xa0(this, ja3Var);
                    }
                } else {
                    xa0Var = new xa0(this, ja3Var);
                }
                Object obj13 = xa0Var.v;
                int i20 = xa0Var.w;
                if (i20 != 0) {
                    if (i20 == 1) {
                        d26.N(obj13);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj13);
                Boolean bool5 = (Boolean) ((t3a) obj).c(ya0.c);
                Object objValueOf6 = Boolean.valueOf(bool5 != null ? bool5.booleanValue() : false);
                xa0Var.w = 1;
                return sg5Var.m(objValueOf6, xa0Var) == obj2 ? obj2 : woiVar;
            case 10:
                if (ja3Var instanceof qy0) {
                    qy0Var = (qy0) ja3Var;
                    int i21 = qy0Var.w;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        qy0Var.w = i21 - Integer.MIN_VALUE;
                    } else {
                        qy0Var = new qy0(this, ja3Var);
                    }
                } else {
                    qy0Var = new qy0(this, ja3Var);
                }
                Object obj14 = qy0Var.v;
                int i22 = qy0Var.w;
                if (i22 != 0) {
                    if (i22 == 1) {
                        d26.N(obj14);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj14);
                nkf nkfVar = (nkf) obj;
                int iB = nkfVar.b();
                int iA = nkfVar.a();
                gu3 gu3Var = gu3.a;
                long jA = gu3.A();
                of5 of5Var = vah.b;
                vah vahVarS = bf3.S("America/New_York");
                o37 o37Var = o37.u;
                ea8 ea8VarA = rn3.b0(rn3.z(jA), vahVarS).a();
                eu3.Companion.getClass();
                Object a3dVar = new a3d(iB, iA, rn3.t(tl8.I(ea8VarA, 1, eu3.a), vahVarS).q);
                qy0Var.w = 1;
                return sg5Var.m(a3dVar, qy0Var) == obj2 ? obj2 : woiVar;
            case 11:
                if (ja3Var instanceof ty0) {
                    ty0Var = (ty0) ja3Var;
                    int i23 = ty0Var.w;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        ty0Var.w = i23 - Integer.MIN_VALUE;
                    } else {
                        ty0Var = new ty0(this, ja3Var);
                    }
                } else {
                    ty0Var = new ty0(this, ja3Var);
                }
                Object obj15 = ty0Var.v;
                int i24 = ty0Var.w;
                if (i24 != 0) {
                    if (i24 == 1) {
                        d26.N(obj15);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj15);
                mxj mxjVar = (mxj) obj;
                Object a3dVar2 = new a3d(mxjVar.b(), mxjVar.a(), mxjVar.c());
                ty0Var.w = 1;
                return sg5Var.m(a3dVar2, ty0Var) == obj2 ? obj2 : woiVar;
            case 12:
                if (ja3Var instanceof m51) {
                    m51Var = (m51) ja3Var;
                    int i25 = m51Var.w;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        m51Var.w = i25 - Integer.MIN_VALUE;
                    } else {
                        m51Var = new m51(this, ja3Var);
                    }
                } else {
                    m51Var = new m51(this, ja3Var);
                }
                Object obj16 = m51Var.v;
                int i26 = m51Var.w;
                if (i26 != 0) {
                    if (i26 == 1) {
                        d26.N(obj16);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj16);
                Boolean bool6 = (Boolean) ((t3a) obj).c(n61.D);
                Object objValueOf7 = Boolean.valueOf(bool6 != null ? bool6.booleanValue() : false);
                m51Var.w = 1;
                return sg5Var.m(objValueOf7, m51Var) == obj2 ? obj2 : woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (ja3Var instanceof o51) {
                    o51Var = (o51) ja3Var;
                    int i27 = o51Var.w;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        o51Var.w = i27 - Integer.MIN_VALUE;
                    } else {
                        o51Var = new o51(this, ja3Var);
                    }
                } else {
                    o51Var = new o51(this, ja3Var);
                }
                Object obj17 = o51Var.v;
                int i28 = o51Var.w;
                if (i28 != 0) {
                    if (i28 == 1) {
                        d26.N(obj17);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj17);
                Long l4 = (Long) ((t3a) obj).c(n61.C);
                Object l5 = new Long(l4 != null ? l4.longValue() : 0L);
                o51Var.w = 1;
                return sg5Var.m(l5, o51Var) == obj2 ? obj2 : woiVar;
            case 14:
                if (ja3Var instanceof q51) {
                    q51Var = (q51) ja3Var;
                    int i29 = q51Var.w;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        q51Var.w = i29 - Integer.MIN_VALUE;
                    } else {
                        q51Var = new q51(this, ja3Var);
                    }
                } else {
                    q51Var = new q51(this, ja3Var);
                }
                Object obj18 = q51Var.v;
                int i30 = q51Var.w;
                if (i30 != 0) {
                    if (i30 == 1) {
                        d26.N(obj18);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj18);
                Boolean bool7 = (Boolean) ((t3a) obj).c(n61.E);
                Object objValueOf8 = Boolean.valueOf(bool7 != null ? bool7.booleanValue() : false);
                q51Var.w = 1;
                return sg5Var.m(objValueOf8, q51Var) == obj2 ? obj2 : woiVar;
            case 15:
                if (ja3Var instanceof u51) {
                    u51Var = (u51) ja3Var;
                    int i31 = u51Var.w;
                    if ((i31 & Integer.MIN_VALUE) != 0) {
                        u51Var.w = i31 - Integer.MIN_VALUE;
                    } else {
                        u51Var = new u51(this, ja3Var);
                    }
                } else {
                    u51Var = new u51(this, ja3Var);
                }
                Object obj19 = u51Var.v;
                int i32 = u51Var.w;
                if (i32 == 0) {
                    d26.N(obj19);
                    Object objC2 = ((t3a) obj).c(n61.t);
                    u51Var.w = 1;
                    return sg5Var.m(objC2, u51Var) == obj2 ? obj2 : woiVar;
                }
                if (i32 == 1) {
                    d26.N(obj19);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 16:
                if (ja3Var instanceof w51) {
                    w51Var = (w51) ja3Var;
                    int i33 = w51Var.w;
                    if ((i33 & Integer.MIN_VALUE) != 0) {
                        w51Var.w = i33 - Integer.MIN_VALUE;
                    } else {
                        w51Var = new w51(this, ja3Var);
                    }
                } else {
                    w51Var = new w51(this, ja3Var);
                }
                Object obj20 = w51Var.v;
                int i34 = w51Var.w;
                if (i34 != 0) {
                    if (i34 == 1) {
                        d26.N(obj20);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj20);
                Boolean bool8 = (Boolean) ((t3a) obj).c(n61.p);
                Object objValueOf9 = Boolean.valueOf(bool8 != null ? bool8.booleanValue() : false);
                w51Var.w = 1;
                return sg5Var.m(objValueOf9, w51Var) == obj2 ? obj2 : woiVar;
            case 17:
                if (ja3Var instanceof y51) {
                    y51Var = (y51) ja3Var;
                    int i35 = y51Var.w;
                    if ((i35 & Integer.MIN_VALUE) != 0) {
                        y51Var.w = i35 - Integer.MIN_VALUE;
                    } else {
                        y51Var = new y51(this, ja3Var);
                    }
                } else {
                    y51Var = new y51(this, ja3Var);
                }
                Object obj21 = y51Var.v;
                int i36 = y51Var.w;
                if (i36 != 0) {
                    if (i36 == 1) {
                        d26.N(obj21);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj21);
                t3a t3aVar4 = (t3a) obj;
                Long l6 = (Long) t3aVar4.c(n61.u);
                long jLongValue3 = l6 != null ? l6.longValue() : 0L;
                String str7 = (String) t3aVar4.c(n61.v);
                Integer num3 = (Integer) t3aVar4.c(n61.w);
                int iIntValue3 = num3 != null ? num3.intValue() : 0;
                Long l7 = (Long) t3aVar4.c(n61.x);
                Object hi4Var = new hi4(iIntValue3, jLongValue3, l7 != null ? l7.longValue() : 0L, str7);
                y51Var.w = 1;
                return sg5Var.m(hi4Var, y51Var) == obj2 ? obj2 : woiVar;
            case 18:
                if (ja3Var instanceof a61) {
                    a61Var = (a61) ja3Var;
                    int i37 = a61Var.w;
                    if ((i37 & Integer.MIN_VALUE) != 0) {
                        a61Var.w = i37 - Integer.MIN_VALUE;
                    } else {
                        a61Var = new a61(this, ja3Var);
                    }
                } else {
                    a61Var = new a61(this, ja3Var);
                }
                Object obj22 = a61Var.v;
                int i38 = a61Var.w;
                if (i38 != 0) {
                    if (i38 == 1) {
                        d26.N(obj22);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj22);
                String str8 = (String) ((t3a) obj).c(n61.q);
                str = str8 != null ? str8 : "weekly";
                akdVar.getClass();
                Object objM = akd.m(str);
                a61Var.w = 1;
                return sg5Var.m(objM, a61Var) == obj2 ? obj2 : woiVar;
            case 19:
                if (ja3Var instanceof c61) {
                    c61Var = (c61) ja3Var;
                    int i39 = c61Var.w;
                    if ((i39 & Integer.MIN_VALUE) != 0) {
                        c61Var.w = i39 - Integer.MIN_VALUE;
                    } else {
                        c61Var = new c61(this, ja3Var);
                    }
                } else {
                    c61Var = new c61(this, ja3Var);
                }
                Object obj23 = c61Var.v;
                int i40 = c61Var.w;
                if (i40 != 0) {
                    if (i40 == 1) {
                        d26.N(obj23);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj23);
                Long l8 = (Long) ((t3a) obj).c(n61.r);
                Object l9 = new Long(l8 != null ? l8.longValue() : 0L);
                c61Var.w = 1;
                return sg5Var.m(l9, c61Var) == obj2 ? obj2 : woiVar;
            case 20:
                if (ja3Var instanceof e61) {
                    e61Var = (e61) ja3Var;
                    int i41 = e61Var.w;
                    if ((i41 & Integer.MIN_VALUE) != 0) {
                        e61Var.w = i41 - Integer.MIN_VALUE;
                    } else {
                        e61Var = new e61(this, ja3Var);
                    }
                } else {
                    e61Var = new e61(this, ja3Var);
                }
                Object obj24 = e61Var.v;
                int i42 = e61Var.w;
                if (i42 != 0) {
                    if (i42 == 1) {
                        d26.N(obj24);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj24);
                Long l10 = (Long) ((t3a) obj).c(n61.s);
                Object l11 = new Long(l10 != null ? l10.longValue() : 0L);
                e61Var.w = 1;
                return sg5Var.m(l11, e61Var) == obj2 ? obj2 : woiVar;
            case 21:
                if (ja3Var instanceof g61) {
                    g61Var = (g61) ja3Var;
                    int i43 = g61Var.w;
                    if ((i43 & Integer.MIN_VALUE) != 0) {
                        g61Var.w = i43 - Integer.MIN_VALUE;
                    } else {
                        g61Var = new g61(this, ja3Var);
                    }
                } else {
                    g61Var = new g61(this, ja3Var);
                }
                Object obj25 = g61Var.v;
                int i44 = g61Var.w;
                if (i44 != 0) {
                    if (i44 == 1) {
                        d26.N(obj25);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj25);
                Boolean bool9 = (Boolean) ((t3a) obj).c(n61.y);
                Object objValueOf10 = Boolean.valueOf(bool9 != null ? bool9.booleanValue() : false);
                g61Var.w = 1;
                return sg5Var.m(objValueOf10, g61Var) == obj2 ? obj2 : woiVar;
            case 22:
                if (ja3Var instanceof i61) {
                    i61Var = (i61) ja3Var;
                    int i45 = i61Var.w;
                    if ((i45 & Integer.MIN_VALUE) != 0) {
                        i61Var.w = i45 - Integer.MIN_VALUE;
                    } else {
                        i61Var = new i61(this, ja3Var);
                    }
                } else {
                    i61Var = new i61(this, ja3Var);
                }
                Object obj26 = i61Var.v;
                int i46 = i61Var.w;
                if (i46 != 0) {
                    if (i46 == 1) {
                        d26.N(obj26);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj26);
                String str9 = (String) ((t3a) obj).c(n61.z);
                str = str9 != null ? str9 : "weekly";
                akdVar.getClass();
                Object objM2 = akd.m(str);
                i61Var.w = 1;
                return sg5Var.m(objM2, i61Var) == obj2 ? obj2 : woiVar;
            case 23:
                if (ja3Var instanceof k61) {
                    k61Var = (k61) ja3Var;
                    int i47 = k61Var.w;
                    if ((i47 & Integer.MIN_VALUE) != 0) {
                        k61Var.w = i47 - Integer.MIN_VALUE;
                    } else {
                        k61Var = new k61(this, ja3Var);
                    }
                } else {
                    k61Var = new k61(this, ja3Var);
                }
                Object obj27 = k61Var.v;
                int i48 = k61Var.w;
                if (i48 == 0) {
                    d26.N(obj27);
                    Object objC3 = ((t3a) obj).c(n61.A);
                    k61Var.w = 1;
                    return sg5Var.m(objC3, k61Var) == obj2 ? obj2 : woiVar;
                }
                if (i48 == 1) {
                    d26.N(obj27);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 24:
                if (ja3Var instanceof m61) {
                    m61Var = (m61) ja3Var;
                    int i49 = m61Var.w;
                    if ((i49 & Integer.MIN_VALUE) != 0) {
                        m61Var.w = i49 - Integer.MIN_VALUE;
                    } else {
                        m61Var = new m61(this, ja3Var);
                    }
                } else {
                    m61Var = new m61(this, ja3Var);
                }
                Object obj28 = m61Var.v;
                int i50 = m61Var.w;
                if (i50 != 0) {
                    if (i50 == 1) {
                        d26.N(obj28);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj28);
                Long l12 = (Long) ((t3a) obj).c(n61.B);
                Object l13 = new Long(l12 != null ? l12.longValue() : 0L);
                m61Var.w = 1;
                return sg5Var.m(l13, m61Var) == obj2 ? obj2 : woiVar;
            case 25:
                if (ja3Var instanceof j91) {
                    j91Var = (j91) ja3Var;
                    int i51 = j91Var.w;
                    if ((i51 & Integer.MIN_VALUE) != 0) {
                        j91Var.w = i51 - Integer.MIN_VALUE;
                    } else {
                        j91Var = new j91(this, ja3Var);
                    }
                } else {
                    j91Var = new j91(this, ja3Var);
                }
                Object obj29 = j91Var.v;
                int i52 = j91Var.w;
                if (i52 != 0) {
                    if (i52 == 1) {
                        d26.N(obj29);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj29);
                Boolean bool10 = (Boolean) ((t3a) obj).c(ca1.d);
                Object objValueOf11 = Boolean.valueOf(bool10 != null ? bool10.booleanValue() : true);
                j91Var.w = 1;
                return sg5Var.m(objValueOf11, j91Var) == obj2 ? obj2 : woiVar;
            case 26:
                if (ja3Var instanceof l91) {
                    l91Var = (l91) ja3Var;
                    int i53 = l91Var.w;
                    if ((i53 & Integer.MIN_VALUE) != 0) {
                        l91Var.w = i53 - Integer.MIN_VALUE;
                    } else {
                        l91Var = new l91(this, ja3Var);
                    }
                } else {
                    l91Var = new l91(this, ja3Var);
                }
                Object obj30 = l91Var.v;
                int i54 = l91Var.w;
                if (i54 != 0) {
                    if (i54 == 1) {
                        d26.N(obj30);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj30);
                Boolean bool11 = (Boolean) ((t3a) obj).c(ca1.e);
                Object objValueOf12 = Boolean.valueOf(bool11 != null ? bool11.booleanValue() : true);
                l91Var.w = 1;
                return sg5Var.m(objValueOf12, l91Var) == obj2 ? obj2 : woiVar;
            case 27:
                if (ja3Var instanceof n91) {
                    n91Var = (n91) ja3Var;
                    int i55 = n91Var.w;
                    if ((i55 & Integer.MIN_VALUE) != 0) {
                        n91Var.w = i55 - Integer.MIN_VALUE;
                    } else {
                        n91Var = new n91(this, ja3Var);
                    }
                } else {
                    n91Var = new n91(this, ja3Var);
                }
                Object obj31 = n91Var.v;
                int i56 = n91Var.w;
                if (i56 != 0) {
                    if (i56 == 1) {
                        d26.N(obj31);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj31);
                Boolean bool12 = (Boolean) ((t3a) obj).c(ca1.f);
                Object objValueOf13 = Boolean.valueOf(bool12 != null ? bool12.booleanValue() : true);
                n91Var.w = 1;
                return sg5Var.m(objValueOf13, n91Var) == obj2 ? obj2 : woiVar;
            case 28:
                if (ja3Var instanceof p91) {
                    p91Var = (p91) ja3Var;
                    int i57 = p91Var.w;
                    if ((i57 & Integer.MIN_VALUE) != 0) {
                        p91Var.w = i57 - Integer.MIN_VALUE;
                    } else {
                        p91Var = new p91(this, ja3Var);
                    }
                } else {
                    p91Var = new p91(this, ja3Var);
                }
                Object obj32 = p91Var.v;
                int i58 = p91Var.w;
                if (i58 != 0) {
                    if (i58 == 1) {
                        d26.N(obj32);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj32);
                Boolean bool13 = (Boolean) ((t3a) obj).c(ca1.g);
                Object objValueOf14 = Boolean.valueOf(bool13 != null ? bool13.booleanValue() : true);
                p91Var.w = 1;
                return sg5Var.m(objValueOf14, p91Var) == obj2 ? obj2 : woiVar;
            default:
                if (ja3Var instanceof r91) {
                    r91Var = (r91) ja3Var;
                    int i59 = r91Var.w;
                    if ((i59 & Integer.MIN_VALUE) != 0) {
                        r91Var.w = i59 - Integer.MIN_VALUE;
                    } else {
                        r91Var = new r91(this, ja3Var);
                    }
                } else {
                    r91Var = new r91(this, ja3Var);
                }
                Object obj33 = r91Var.v;
                int i60 = r91Var.w;
                if (i60 != 0) {
                    if (i60 == 1) {
                        d26.N(obj33);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj33);
                Boolean bool14 = (Boolean) ((t3a) obj).c(ca1.h);
                Object objValueOf15 = Boolean.valueOf(bool14 != null ? bool14.booleanValue() : true);
                r91Var.w = 1;
                return sg5Var.m(objValueOf15, r91Var) == obj2 ? obj2 : woiVar;
        }
    }

    public /* synthetic */ ed(sg5 sg5Var, id idVar, byte b) {
        this.q = b;
        this.t = sg5Var;
    }
}
