package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class u91 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sg5 t;

    public /* synthetic */ u91(sg5 sg5Var, byte b) {
        this.q = b;
        this.t = sg5Var;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x023a  */
    /* JADX WARN: Code duplicated, block: B:145:0x0271  */
    /* JADX WARN: Code duplicated, block: B:165:0x02be  */
    /* JADX WARN: Code duplicated, block: B:185:0x030b  */
    /* JADX WARN: Code duplicated, block: B:205:0x0358  */
    /* JADX WARN: Code duplicated, block: B:225:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:245:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:265:0x043f  */
    /* JADX WARN: Code duplicated, block: B:285:0x048c  */
    /* JADX WARN: Code duplicated, block: B:305:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:30:0x006b  */
    /* JADX WARN: Code duplicated, block: B:325:0x0526  */
    /* JADX WARN: Code duplicated, block: B:345:0x0573  */
    /* JADX WARN: Code duplicated, block: B:365:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:396:0x0621  */
    /* JADX WARN: Code duplicated, block: B:411:0x065d  */
    /* JADX WARN: Code duplicated, block: B:426:0x0699  */
    /* JADX WARN: Code duplicated, block: B:441:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:456:0x0715  */
    /* JADX WARN: Code duplicated, block: B:473:0x0753  */
    /* JADX WARN: Code duplicated, block: B:490:0x0791  */
    /* JADX WARN: Code duplicated, block: B:505:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:522:0x0807  */
    /* JADX WARN: Code duplicated, block: B:537:0x0843  */
    /* JADX WARN: Code duplicated, block: B:557:0x0890  */
    /* JADX WARN: Code duplicated, block: B:577:0x08cf  */
    /* JADX WARN: Code duplicated, block: B:597:0x091c  */
    /* JADX WARN: Code duplicated, block: B:617:0x0969  */
    /* JADX WARN: Code duplicated, block: B:637:0x09b6  */
    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v138 */
    /* JADX WARN: Type inference failed for: r4v139 */
    /* JADX WARN: Type inference failed for: r4v141, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v1, types: [mp4] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.ArrayList] */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) throws Throwable {
        t91 t91Var;
        w91 w91Var;
        y91 y91Var;
        aa1 aa1Var;
        h62 h62Var;
        m72 m72Var;
        jb2 jb2Var;
        nb2 nb2Var;
        qb2 qb2Var;
        zb2 zb2Var;
        dc2 dc2Var;
        kd3 kd3Var;
        md3 md3Var;
        oi3 oi3Var;
        ti3 ti3Var;
        oo3 oo3Var;
        db4 db4Var;
        fb4 fb4Var;
        hb4 hb4Var;
        jb4 jb4Var;
        lb4 lb4Var;
        nb4 nb4Var;
        pb4 pb4Var;
        rb4 rb4Var;
        tb4 tb4Var;
        vb4 vb4Var;
        xb4 xb4Var;
        ki5 ki5Var;
        xh6 xh6Var;
        ?? arrayList;
        ?? r17;
        y37 y37Var;
        byte b = this.q;
        woi woiVar = woi.a;
        sg5 sg5Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof t91) {
                    t91Var = (t91) ja3Var;
                    int i = t91Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        t91Var.w = i - Integer.MIN_VALUE;
                    } else {
                        t91Var = new t91(this, ja3Var);
                    }
                } else {
                    t91Var = new t91(this, ja3Var);
                }
                Object obj2 = t91Var.v;
                int i2 = t91Var.w;
                if (i2 != 0) {
                    if (i2 == 1) {
                        d26.N(obj2);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj2);
                Boolean bool = (Boolean) ((t3a) obj).c(ca1.i);
                Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : true);
                t91Var.w = 1;
                return sg5Var.m(boolValueOf, t91Var) == jc3Var ? jc3Var : woiVar;
            case 1:
                if (ja3Var instanceof w91) {
                    w91Var = (w91) ja3Var;
                    int i3 = w91Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        w91Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        w91Var = new w91(this, ja3Var);
                    }
                } else {
                    w91Var = new w91(this, ja3Var);
                }
                Object obj3 = w91Var.v;
                int i4 = w91Var.w;
                if (i4 != 0) {
                    if (i4 == 1) {
                        d26.N(obj3);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj3);
                Boolean bool2 = (Boolean) ((t3a) obj).c(ca1.j);
                Boolean boolValueOf2 = Boolean.valueOf(bool2 != null ? bool2.booleanValue() : true);
                w91Var.w = 1;
                return sg5Var.m(boolValueOf2, w91Var) == jc3Var ? jc3Var : woiVar;
            case 2:
                if (ja3Var instanceof y91) {
                    y91Var = (y91) ja3Var;
                    int i5 = y91Var.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        y91Var.w = i5 - Integer.MIN_VALUE;
                    } else {
                        y91Var = new y91(this, ja3Var);
                    }
                } else {
                    y91Var = new y91(this, ja3Var);
                }
                Object obj4 = y91Var.v;
                int i6 = y91Var.w;
                if (i6 != 0) {
                    if (i6 == 1) {
                        d26.N(obj4);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj4);
                Boolean bool3 = (Boolean) ((t3a) obj).c(ca1.k);
                Boolean boolValueOf3 = Boolean.valueOf(bool3 != null ? bool3.booleanValue() : true);
                y91Var.w = 1;
                return sg5Var.m(boolValueOf3, y91Var) == jc3Var ? jc3Var : woiVar;
            case 3:
                if (ja3Var instanceof aa1) {
                    aa1Var = (aa1) ja3Var;
                    int i7 = aa1Var.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        aa1Var.w = i7 - Integer.MIN_VALUE;
                    } else {
                        aa1Var = new aa1(this, ja3Var);
                    }
                } else {
                    aa1Var = new aa1(this, ja3Var);
                }
                Object obj5 = aa1Var.v;
                int i8 = aa1Var.w;
                if (i8 != 0) {
                    if (i8 == 1) {
                        d26.N(obj5);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj5);
                Boolean bool4 = (Boolean) ((t3a) obj).c(ca1.l);
                Boolean boolValueOf4 = Boolean.valueOf(bool4 != null ? bool4.booleanValue() : false);
                aa1Var.w = 1;
                return sg5Var.m(boolValueOf4, aa1Var) == jc3Var ? jc3Var : woiVar;
            case 4:
                if (ja3Var instanceof h62) {
                    h62Var = (h62) ja3Var;
                    int i9 = h62Var.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        h62Var.w = i9 - Integer.MIN_VALUE;
                    } else {
                        h62Var = new h62(this, ja3Var);
                    }
                } else {
                    h62Var = new h62(this, ja3Var);
                }
                Object obj6 = h62Var.v;
                int i10 = h62Var.w;
                if (i10 != 0) {
                    if (i10 == 1) {
                        d26.N(obj6);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj6);
                tui tuiVar = (tui) obj;
                String str = tuiVar != null ? tuiVar.j : null;
                if (str == null) {
                    return woiVar;
                }
                h62Var.w = 1;
                return sg5Var.m(str, h62Var) == jc3Var ? jc3Var : woiVar;
            case 5:
                if (ja3Var instanceof m72) {
                    m72Var = (m72) ja3Var;
                    int i11 = m72Var.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        m72Var.w = i11 - Integer.MIN_VALUE;
                    } else {
                        m72Var = new m72(this, ja3Var);
                    }
                } else {
                    m72Var = new m72(this, ja3Var);
                }
                Object obj7 = m72Var.v;
                int i12 = m72Var.w;
                if (i12 != 0) {
                    if (i12 == 1) {
                        d26.N(obj7);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj7);
                Boolean bool5 = (Boolean) ((t3a) obj).c(o72.u);
                Boolean boolValueOf5 = Boolean.valueOf(bool5 != null ? bool5.booleanValue() : true);
                m72Var.w = 1;
                return sg5Var.m(boolValueOf5, m72Var) == jc3Var ? jc3Var : woiVar;
            case 6:
                if (ja3Var instanceof jb2) {
                    jb2Var = (jb2) ja3Var;
                    int i13 = jb2Var.w;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        jb2Var.w = i13 - Integer.MIN_VALUE;
                    } else {
                        jb2Var = new jb2(this, ja3Var);
                    }
                } else {
                    jb2Var = new jb2(this, ja3Var);
                }
                Object obj8 = jb2Var.v;
                int i14 = jb2Var.w;
                if (i14 == 0) {
                    d26.N(obj8);
                    Set setKeySet = ((Map) obj).keySet();
                    jb2Var.w = 1;
                    return sg5Var.m(setKeySet, jb2Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i14 == 1) {
                    d26.N(obj8);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 7:
                if (ja3Var instanceof nb2) {
                    nb2Var = (nb2) ja3Var;
                    int i15 = nb2Var.w;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        nb2Var.w = i15 - Integer.MIN_VALUE;
                    } else {
                        nb2Var = new nb2(this, ja3Var);
                    }
                } else {
                    nb2Var = new nb2(this, ja3Var);
                }
                Object obj9 = nb2Var.v;
                int i16 = nb2Var.w;
                if (i16 != 0) {
                    if (i16 == 1) {
                        d26.N(obj9);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj9);
                if (!((m7h) obj).g) {
                    return woiVar;
                }
                nb2Var.w = 1;
                return sg5Var.m(obj, nb2Var) == jc3Var ? jc3Var : woiVar;
            case 8:
                if (ja3Var instanceof qb2) {
                    qb2Var = (qb2) ja3Var;
                    int i17 = qb2Var.w;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        qb2Var.w = i17 - Integer.MIN_VALUE;
                    } else {
                        qb2Var = new qb2(this, ja3Var);
                    }
                } else {
                    qb2Var = new qb2(this, ja3Var);
                }
                Object obj10 = qb2Var.v;
                int i18 = qb2Var.w;
                if (i18 == 0) {
                    d26.N(obj10);
                    q6h q6hVar = ((m7h) obj).a;
                    qb2Var.w = 1;
                    return sg5Var.m(q6hVar, qb2Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i18 == 1) {
                    d26.N(obj10);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                if (ja3Var instanceof zb2) {
                    zb2Var = (zb2) ja3Var;
                    int i19 = zb2Var.w;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        zb2Var.w = i19 - Integer.MIN_VALUE;
                    } else {
                        zb2Var = new zb2(this, ja3Var);
                    }
                } else {
                    zb2Var = new zb2(this, ja3Var);
                }
                Object obj11 = zb2Var.v;
                int i20 = zb2Var.w;
                if (i20 != 0) {
                    if (i20 == 1) {
                        d26.N(obj11);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj11);
                if (!((Boolean) obj).booleanValue()) {
                    return woiVar;
                }
                zb2Var.w = 1;
                return sg5Var.m(obj, zb2Var) == jc3Var ? jc3Var : woiVar;
            case 10:
                if (ja3Var instanceof dc2) {
                    dc2Var = (dc2) ja3Var;
                    int i21 = dc2Var.w;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        dc2Var.w = i21 - Integer.MIN_VALUE;
                    } else {
                        dc2Var = new dc2(this, ja3Var);
                    }
                } else {
                    dc2Var = new dc2(this, ja3Var);
                }
                Object obj12 = dc2Var.v;
                int i22 = dc2Var.w;
                if (i22 != 0) {
                    if (i22 == 1) {
                        d26.N(obj12);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj12);
                if (!((Boolean) obj).booleanValue()) {
                    return woiVar;
                }
                dc2Var.w = 1;
                return sg5Var.m(obj, dc2Var) == jc3Var ? jc3Var : woiVar;
            case 11:
                if (ja3Var instanceof kd3) {
                    kd3Var = (kd3) ja3Var;
                    int i23 = kd3Var.w;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        kd3Var.w = i23 - Integer.MIN_VALUE;
                    } else {
                        kd3Var = new kd3(this, ja3Var);
                    }
                } else {
                    kd3Var = new kd3(this, ja3Var);
                }
                Object obj13 = kd3Var.v;
                int i24 = kd3Var.w;
                if (i24 == 0) {
                    d26.N(obj13);
                    Object objC = ((t3a) obj).c(nd3.d);
                    kd3Var.w = 1;
                    return sg5Var.m(objC, kd3Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i24 == 1) {
                    d26.N(obj13);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 12:
                if (ja3Var instanceof md3) {
                    md3Var = (md3) ja3Var;
                    int i25 = md3Var.w;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        md3Var.w = i25 - Integer.MIN_VALUE;
                    } else {
                        md3Var = new md3(this, ja3Var);
                    }
                } else {
                    md3Var = new md3(this, ja3Var);
                }
                Object obj14 = md3Var.v;
                int i26 = md3Var.w;
                if (i26 == 0) {
                    d26.N(obj14);
                    Object objC2 = ((t3a) obj).c(nd3.d);
                    md3Var.w = 1;
                    return sg5Var.m(objC2, md3Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i26 == 1) {
                    d26.N(obj14);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (ja3Var instanceof oi3) {
                    oi3Var = (oi3) ja3Var;
                    int i27 = oi3Var.w;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        oi3Var.w = i27 - Integer.MIN_VALUE;
                    } else {
                        oi3Var = new oi3(this, ja3Var);
                    }
                } else {
                    oi3Var = new oi3(this, ja3Var);
                }
                Object obj15 = oi3Var.v;
                int i28 = oi3Var.w;
                if (i28 == 0) {
                    d26.N(obj15);
                    Set setD1 = ql2.D1((List) obj);
                    oi3Var.w = 1;
                    return sg5Var.m(setD1, oi3Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i28 == 1) {
                    d26.N(obj15);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 14:
                if (ja3Var instanceof ti3) {
                    ti3Var = (ti3) ja3Var;
                    int i29 = ti3Var.w;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        ti3Var.w = i29 - Integer.MIN_VALUE;
                    } else {
                        ti3Var = new ti3(this, ja3Var);
                    }
                } else {
                    ti3Var = new ti3(this, ja3Var);
                }
                Object obj16 = ti3Var.v;
                int i30 = ti3Var.w;
                if (i30 == 0) {
                    d26.N(obj16);
                    tdb tdbVarL0 = ayc.l0((Map) obj);
                    ti3Var.w = 1;
                    return sg5Var.m(tdbVarL0, ti3Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i30 == 1) {
                    d26.N(obj16);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 15:
                if (ja3Var instanceof oo3) {
                    oo3Var = (oo3) ja3Var;
                    int i31 = oo3Var.w;
                    if ((i31 & Integer.MIN_VALUE) != 0) {
                        oo3Var.w = i31 - Integer.MIN_VALUE;
                    } else {
                        oo3Var = new oo3(this, ja3Var);
                    }
                } else {
                    oo3Var = new oo3(this, ja3Var);
                }
                Object obj17 = oo3Var.v;
                int i32 = oo3Var.w;
                if (i32 == 0) {
                    d26.N(obj17);
                    c5g c5gVar = (c5g) obj;
                    if (c5gVar instanceof jyc) {
                        throw ((jyc) c5gVar).b;
                    }
                    if (c5gVar instanceof nn3) {
                        Object obj18 = ((nn3) c5gVar).b;
                        oo3Var.w = 1;
                        return sg5Var.m(obj18, oo3Var) == jc3Var ? jc3Var : woiVar;
                    }
                    if ((c5gVar instanceof gd5) || (c5gVar instanceof coi) || (c5gVar instanceof wba)) {
                        ds.r("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                    } else {
                        qp3.c();
                    }
                } else {
                    if (i32 == 1) {
                        d26.N(obj17);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            case 16:
                if (ja3Var instanceof db4) {
                    db4Var = (db4) ja3Var;
                    int i33 = db4Var.w;
                    if ((i33 & Integer.MIN_VALUE) != 0) {
                        db4Var.w = i33 - Integer.MIN_VALUE;
                    } else {
                        db4Var = new db4(this, ja3Var);
                    }
                } else {
                    db4Var = new db4(this, ja3Var);
                }
                Object obj19 = db4Var.v;
                int i34 = db4Var.w;
                if (i34 != 0) {
                    if (i34 == 1) {
                        d26.N(obj19);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj19);
                Boolean bool6 = (Boolean) ((t3a) obj).c(yb4.m);
                Boolean boolValueOf6 = Boolean.valueOf(bool6 != null ? bool6.booleanValue() : false);
                db4Var.w = 1;
                return sg5Var.m(boolValueOf6, db4Var) == jc3Var ? jc3Var : woiVar;
            case 17:
                if (ja3Var instanceof fb4) {
                    fb4Var = (fb4) ja3Var;
                    int i35 = fb4Var.w;
                    if ((i35 & Integer.MIN_VALUE) != 0) {
                        fb4Var.w = i35 - Integer.MIN_VALUE;
                    } else {
                        fb4Var = new fb4(this, ja3Var);
                    }
                } else {
                    fb4Var = new fb4(this, ja3Var);
                }
                Object obj20 = fb4Var.v;
                int i36 = fb4Var.w;
                if (i36 != 0) {
                    if (i36 == 1) {
                        d26.N(obj20);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj20);
                Boolean bool7 = (Boolean) ((t3a) obj).c(yb4.v);
                Boolean boolValueOf7 = Boolean.valueOf(bool7 != null ? bool7.booleanValue() : false);
                fb4Var.w = 1;
                return sg5Var.m(boolValueOf7, fb4Var) == jc3Var ? jc3Var : woiVar;
            case 18:
                if (ja3Var instanceof hb4) {
                    hb4Var = (hb4) ja3Var;
                    int i37 = hb4Var.w;
                    if ((i37 & Integer.MIN_VALUE) != 0) {
                        hb4Var.w = i37 - Integer.MIN_VALUE;
                    } else {
                        hb4Var = new hb4(this, ja3Var);
                    }
                } else {
                    hb4Var = new hb4(this, ja3Var);
                }
                Object obj21 = hb4Var.v;
                int i38 = hb4Var.w;
                if (i38 != 0) {
                    if (i38 == 1) {
                        d26.N(obj21);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj21);
                Boolean bool8 = (Boolean) ((t3a) obj).c(yb4.w);
                Boolean boolValueOf8 = Boolean.valueOf(bool8 != null ? bool8.booleanValue() : false);
                hb4Var.w = 1;
                return sg5Var.m(boolValueOf8, hb4Var) == jc3Var ? jc3Var : woiVar;
            case 19:
                if (ja3Var instanceof jb4) {
                    jb4Var = (jb4) ja3Var;
                    int i39 = jb4Var.w;
                    if ((i39 & Integer.MIN_VALUE) != 0) {
                        jb4Var.w = i39 - Integer.MIN_VALUE;
                    } else {
                        jb4Var = new jb4(this, ja3Var);
                    }
                } else {
                    jb4Var = new jb4(this, ja3Var);
                }
                Object obj22 = jb4Var.v;
                int i40 = jb4Var.w;
                if (i40 != 0) {
                    if (i40 == 1) {
                        d26.N(obj22);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj22);
                Boolean bool9 = (Boolean) ((t3a) obj).c(yb4.n);
                Boolean boolValueOf9 = Boolean.valueOf(bool9 != null ? bool9.booleanValue() : false);
                jb4Var.w = 1;
                return sg5Var.m(boolValueOf9, jb4Var) == jc3Var ? jc3Var : woiVar;
            case 20:
                if (ja3Var instanceof lb4) {
                    lb4Var = (lb4) ja3Var;
                    int i41 = lb4Var.w;
                    if ((i41 & Integer.MIN_VALUE) != 0) {
                        lb4Var.w = i41 - Integer.MIN_VALUE;
                    } else {
                        lb4Var = new lb4(this, ja3Var);
                    }
                } else {
                    lb4Var = new lb4(this, ja3Var);
                }
                Object obj23 = lb4Var.v;
                int i42 = lb4Var.w;
                if (i42 != 0) {
                    if (i42 == 1) {
                        d26.N(obj23);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj23);
                Boolean bool10 = (Boolean) ((t3a) obj).c(yb4.p);
                Boolean boolValueOf10 = Boolean.valueOf(bool10 != null ? bool10.booleanValue() : false);
                lb4Var.w = 1;
                return sg5Var.m(boolValueOf10, lb4Var) == jc3Var ? jc3Var : woiVar;
            case 21:
                if (ja3Var instanceof nb4) {
                    nb4Var = (nb4) ja3Var;
                    int i43 = nb4Var.w;
                    if ((i43 & Integer.MIN_VALUE) != 0) {
                        nb4Var.w = i43 - Integer.MIN_VALUE;
                    } else {
                        nb4Var = new nb4(this, ja3Var);
                    }
                } else {
                    nb4Var = new nb4(this, ja3Var);
                }
                Object obj24 = nb4Var.v;
                int i44 = nb4Var.w;
                if (i44 != 0) {
                    if (i44 == 1) {
                        d26.N(obj24);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj24);
                Boolean bool11 = (Boolean) ((t3a) obj).c(yb4.q);
                Boolean boolValueOf11 = Boolean.valueOf(bool11 != null ? bool11.booleanValue() : false);
                nb4Var.w = 1;
                return sg5Var.m(boolValueOf11, nb4Var) == jc3Var ? jc3Var : woiVar;
            case 22:
                if (ja3Var instanceof pb4) {
                    pb4Var = (pb4) ja3Var;
                    int i45 = pb4Var.w;
                    if ((i45 & Integer.MIN_VALUE) != 0) {
                        pb4Var.w = i45 - Integer.MIN_VALUE;
                    } else {
                        pb4Var = new pb4(this, ja3Var);
                    }
                } else {
                    pb4Var = new pb4(this, ja3Var);
                }
                Object obj25 = pb4Var.v;
                int i46 = pb4Var.w;
                if (i46 != 0) {
                    if (i46 == 1) {
                        d26.N(obj25);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj25);
                Boolean bool12 = (Boolean) ((t3a) obj).c(yb4.r);
                Boolean boolValueOf12 = Boolean.valueOf(bool12 != null ? bool12.booleanValue() : false);
                pb4Var.w = 1;
                return sg5Var.m(boolValueOf12, pb4Var) == jc3Var ? jc3Var : woiVar;
            case 23:
                if (ja3Var instanceof rb4) {
                    rb4Var = (rb4) ja3Var;
                    int i47 = rb4Var.w;
                    if ((i47 & Integer.MIN_VALUE) != 0) {
                        rb4Var.w = i47 - Integer.MIN_VALUE;
                    } else {
                        rb4Var = new rb4(this, ja3Var);
                    }
                } else {
                    rb4Var = new rb4(this, ja3Var);
                }
                Object obj26 = rb4Var.v;
                int i48 = rb4Var.w;
                if (i48 != 0) {
                    if (i48 == 1) {
                        d26.N(obj26);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj26);
                Boolean bool13 = (Boolean) ((t3a) obj).c(yb4.s);
                Boolean boolValueOf13 = Boolean.valueOf(bool13 != null ? bool13.booleanValue() : false);
                rb4Var.w = 1;
                return sg5Var.m(boolValueOf13, rb4Var) == jc3Var ? jc3Var : woiVar;
            case 24:
                if (ja3Var instanceof tb4) {
                    tb4Var = (tb4) ja3Var;
                    int i49 = tb4Var.w;
                    if ((i49 & Integer.MIN_VALUE) != 0) {
                        tb4Var.w = i49 - Integer.MIN_VALUE;
                    } else {
                        tb4Var = new tb4(this, ja3Var);
                    }
                } else {
                    tb4Var = new tb4(this, ja3Var);
                }
                Object obj27 = tb4Var.v;
                int i50 = tb4Var.w;
                if (i50 != 0) {
                    if (i50 == 1) {
                        d26.N(obj27);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj27);
                Boolean bool14 = (Boolean) ((t3a) obj).c(yb4.o);
                Boolean boolValueOf14 = Boolean.valueOf(bool14 != null ? bool14.booleanValue() : false);
                tb4Var.w = 1;
                return sg5Var.m(boolValueOf14, tb4Var) == jc3Var ? jc3Var : woiVar;
            case 25:
                if (ja3Var instanceof vb4) {
                    vb4Var = (vb4) ja3Var;
                    int i51 = vb4Var.w;
                    if ((i51 & Integer.MIN_VALUE) != 0) {
                        vb4Var.w = i51 - Integer.MIN_VALUE;
                    } else {
                        vb4Var = new vb4(this, ja3Var);
                    }
                } else {
                    vb4Var = new vb4(this, ja3Var);
                }
                Object obj28 = vb4Var.v;
                int i52 = vb4Var.w;
                if (i52 != 0) {
                    if (i52 == 1) {
                        d26.N(obj28);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj28);
                Boolean bool15 = (Boolean) ((t3a) obj).c(yb4.t);
                Boolean boolValueOf15 = Boolean.valueOf(bool15 != null ? bool15.booleanValue() : false);
                vb4Var.w = 1;
                return sg5Var.m(boolValueOf15, vb4Var) == jc3Var ? jc3Var : woiVar;
            case 26:
                if (ja3Var instanceof xb4) {
                    xb4Var = (xb4) ja3Var;
                    int i53 = xb4Var.w;
                    if ((i53 & Integer.MIN_VALUE) != 0) {
                        xb4Var.w = i53 - Integer.MIN_VALUE;
                    } else {
                        xb4Var = new xb4(this, ja3Var);
                    }
                } else {
                    xb4Var = new xb4(this, ja3Var);
                }
                Object obj29 = xb4Var.v;
                int i54 = xb4Var.w;
                if (i54 != 0) {
                    if (i54 == 1) {
                        d26.N(obj29);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj29);
                Boolean bool16 = (Boolean) ((t3a) obj).c(yb4.u);
                Boolean boolValueOf16 = Boolean.valueOf(bool16 != null ? bool16.booleanValue() : false);
                xb4Var.w = 1;
                return sg5Var.m(boolValueOf16, xb4Var) == jc3Var ? jc3Var : woiVar;
            case 27:
                if (ja3Var instanceof ki5) {
                    ki5Var = (ki5) ja3Var;
                    int i55 = ki5Var.w;
                    if ((i55 & Integer.MIN_VALUE) != 0) {
                        ki5Var.w = i55 - Integer.MIN_VALUE;
                    } else {
                        ki5Var = new ki5(this, ja3Var);
                    }
                } else {
                    ki5Var = new ki5(this, ja3Var);
                }
                Object obj30 = ki5Var.v;
                int i56 = ki5Var.w;
                if (i56 != 0) {
                    if (i56 == 1) {
                        d26.N(obj30);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj30);
                if (obj == null) {
                    return woiVar;
                }
                ki5Var.w = 1;
                return sg5Var.m(obj, ki5Var) == jc3Var ? jc3Var : woiVar;
            case 28:
                if (ja3Var instanceof xh6) {
                    xh6Var = (xh6) ja3Var;
                    int i57 = xh6Var.w;
                    if ((i57 & Integer.MIN_VALUE) != 0) {
                        xh6Var.w = i57 - Integer.MIN_VALUE;
                    } else {
                        xh6Var = new xh6(this, ja3Var);
                    }
                } else {
                    xh6Var = new xh6(this, ja3Var);
                }
                Object obj31 = xh6Var.v;
                int i58 = xh6Var.w;
                if (i58 != 0) {
                    if (i58 == 1) {
                        d26.N(obj31);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj31);
                t3a t3aVar = (t3a) obj;
                Integer num = (Integer) t3aVar.c(yh6.e);
                int iIntValue = num != null ? num.intValue() : e77.i(t3aVar.c(yh6.d), Boolean.TRUE) ? 1 : 0;
                String str2 = (String) t3aVar.c(yh6.f);
                String str3 = str2 == null ? "trending" : str2;
                String str4 = (String) t3aVar.c(yh6.g);
                String str5 = str4 == null ? "trending" : str4;
                String str6 = (String) t3aVar.c(yh6.h);
                String str7 = str6 == null ? "trending" : str6;
                String str8 = (String) t3aVar.c(yh6.i);
                ?? arrayList2 = mp4.q;
                if (str8 != null) {
                    List listM1 = xcg.m1(str8, new String[]{","}, 6);
                    arrayList = new ArrayList();
                    for (Object obj32 : listM1) {
                        if (!xcg.X0((String) obj32)) {
                            arrayList.add(obj32);
                        }
                    }
                } else {
                    arrayList = arrayList2;
                }
                String str9 = (String) t3aVar.c(yh6.j);
                if (str9 != null) {
                    List listM2 = xcg.m1(str9, new String[]{","}, 6);
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj33 : listM2) {
                        if (!xcg.X0((String) obj33)) {
                            arrayList3.add(obj33);
                        }
                    }
                    r17 = arrayList3;
                } else {
                    r17 = arrayList2;
                }
                String str10 = (String) t3aVar.c(yh6.k);
                if (str10 != null) {
                    List listM3 = xcg.m1(str10, new String[]{","}, 6);
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj34 : listM3) {
                        if (!xcg.X0((String) obj34)) {
                            arrayList4.add(obj34);
                        }
                    }
                    arrayList2 = new ArrayList();
                    int size = arrayList4.size();
                    int i59 = 0;
                    while (i59 < size) {
                        Object obj35 = arrayList4.get(i59);
                        i59++;
                        Integer numH0 = edg.H0((String) obj35);
                        if (numH0 != null) {
                            arrayList2.add(numH0);
                        }
                    }
                }
                ?? r18 = arrayList2;
                Boolean bool17 = (Boolean) t3aVar.c(yh6.l);
                boolean zBooleanValue = bool17 != null ? bool17.booleanValue() : false;
                String str11 = (String) t3aVar.c(yh6.m);
                String str12 = str11 == null ? "" : str11;
                String str13 = (String) t3aVar.c(yh6.n);
                String str14 = str13 == null ? "" : str13;
                String str15 = (String) t3aVar.c(yh6.o);
                String str16 = str15 == null ? "trending" : str15;
                String str17 = (String) t3aVar.c(yh6.p);
                String str18 = str17 == null ? "" : str17;
                String str19 = (String) t3aVar.c(yh6.q);
                String str20 = str19 == null ? "month" : str19;
                String str21 = (String) t3aVar.c(yh6.r);
                String str22 = str21 == null ? "month" : str21;
                String str23 = (String) t3aVar.c(yh6.s);
                ch6 ch6Var = new ch6(iIntValue, str3, str5, str7, arrayList, r17, r18, zBooleanValue, str12, str14, str16, str18, str20, str22, str23 == null ? "month" : str23);
                xh6Var.w = 1;
                return sg5Var.m(ch6Var, xh6Var) == jc3Var ? jc3Var : woiVar;
            default:
                if (ja3Var instanceof y37) {
                    y37Var = (y37) ja3Var;
                    int i60 = y37Var.w;
                    if ((i60 & Integer.MIN_VALUE) != 0) {
                        y37Var.w = i60 - Integer.MIN_VALUE;
                    } else {
                        y37Var = new y37(this, ja3Var);
                    }
                } else {
                    y37Var = new y37(this, ja3Var);
                }
                Object obj36 = y37Var.v;
                int i61 = y37Var.w;
                if (i61 != 0) {
                    if (i61 == 1) {
                        d26.N(obj36);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj36);
                u37 u37Var = (u37) obj;
                if (!u37Var.a || u37Var.b <= 0 || !u37Var.c) {
                    return woiVar;
                }
                y37Var.w = 1;
                return sg5Var.m(obj, y37Var) == jc3Var ? jc3Var : woiVar;
        }
    }
}
