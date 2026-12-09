package defpackage;

import android.content.Context;
import androidx.glance.session.SessionWorker;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class hr extends ojg implements gt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public boolean x;
    public Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hr(Object obj, Object obj2, Object obj3, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
            case 17:
                break;
            case 18:
                break;
        }
        return ((hr) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.z;
        Object obj2 = this.A;
        switch (b) {
            case 0:
                return new hr((jr) this.y, this.z, (wt5) obj2, ja3Var, (byte) 0);
            case 1:
                return new hr((ob8) this.y, (String) obj, (ArrayList) obj2, ja3Var, (byte) 1);
            case 2:
                return new hr((byte) 2, ja3Var, (ep8) obj, (String) obj2);
            case 3:
                return new hr((byte) 3, ja3Var, (ep8) obj, (cte) obj2);
            case 4:
                return new hr((xx8) this.y, (cze) obj, (g79) obj2, ja3Var, (byte) 4);
            case 5:
                return new hr((d49) this.y, (Long) obj, (String) obj2, ja3Var, (byte) 5);
            case 6:
                return new hr((ip9) this.y, (wv0) obj, (String) obj2, ja3Var, (byte) 6);
            case 7:
                return new hr((w73) this.y, (String) obj, (x73) obj2, ja3Var, (byte) 7);
            case 8:
                return new hr((mua) this.y, (wv0) obj, (ym9) obj2, ja3Var, (byte) 8);
            case 9:
                return new hr((byte) 9, ja3Var, (ym9) obj, (mua) obj2);
            case 10:
                return new hr((uva) this.y, (String) obj, (ym9) obj2, ja3Var, (byte) 10);
            case 11:
                return new hr((rbh) this.y, (SessionWorker) obj, (rc0) obj2, ja3Var, (byte) 11);
            case 12:
                return new hr((w7f) this.y, (String) obj, (String) obj2, ja3Var, (byte) 12);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new hr((Boolean) this.y, (w7f) obj, (String) obj2, ja3Var, (byte) 13);
            case 14:
                return new hr((w0g) this.y, (l2d) obj, (ArrayList) obj2, ja3Var, (byte) 14);
            case 15:
                return new hr((f1i) this.y, (String) obj, (hai) obj2, ja3Var, (byte) 15);
            case 16:
                return new hr((oej) this.y, (yth) obj, (euh) obj2, ja3Var, (byte) 16);
            case 17:
                return new hr((wgj) this.y, (shj) obj, (String) obj2, ja3Var, (byte) 17);
            case 18:
                return new hr((poj) this.y, (nmj) obj, (String) obj2, ja3Var, (byte) 18);
            default:
                return new hr((ixj) this.y, (azj) obj, (vtg) obj2, ja3Var, (byte) 19);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        g gVar;
        Object objY;
        Integer num;
        String strValueOf;
        g gVar2;
        Object objY2;
        ym9 ym9Var;
        Object objE;
        bn9 bn9Var;
        Object objC;
        Object objE2;
        Integer num2;
        Integer num3;
        Object objE3;
        byte b = this.w;
        List list = mp4.q;
        byte b2 = 21;
        int i = 0;
        Object[] objArr = 0;
        woi woiVar = woi.a;
        Object obj2 = this.A;
        Object obj3 = this.z;
        jc3 jc3Var = jc3.q;
        byte b3 = 1;
        String str = null;
        Object[] objArr2 = 0;
        switch (b) {
            case 0:
                jr jrVar = (jr) this.y;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    jrVar.l.setValue(obj3);
                    fr frVar = new fr(jrVar, b3);
                    c0 c0Var = new c0((byte) 4, objArr2 == true ? 1 : 0, (wt5) obj2, jrVar);
                    this.x = true;
                    if (bn1.W(frVar, c0Var, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                if (!((Boolean) jrVar.a.j(obj3)).booleanValue()) {
                    return woiVar;
                }
                jrVar.n.a(jrVar.c().f(obj3), jrVar.k.h());
                jrVar.h.setValue(obj3);
                jrVar.g.setValue(obj3);
                return woiVar;
            case 1:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ob8 ob8Var = (ob8) this.y;
                this.x = true;
                ob8Var.getClass();
                return ob8.h(ob8Var, (String) obj3, (ArrayList) obj2, this) == jc3Var ? jc3Var : woiVar;
            case 2:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        gVar = (g) this.y;
                        d26.N(obj);
                        objY = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                gVar = g.P;
                this.y = gVar;
                this.x = true;
                objY = ((ep8) obj3).Y((String) obj2, this);
                if (objY == jc3Var) {
                    return jc3Var;
                }
                fgh fghVar = ((cnh) ((k3b) objY).q).I;
                gVar.getClass();
                if (fghVar != null && (num = fghVar.d) != null) {
                    int iIntValue = num.intValue();
                    Integer num4 = fghVar.e;
                    if (num4 != null) {
                        int iIntValue2 = num4.intValue();
                        String str2 = fghVar.b;
                        String str3 = (str2 == null || xcg.X0(str2)) ? null : str2;
                        ea8 ea8VarX = g.x(fghVar.f);
                        String str4 = fghVar.h;
                        String strConcat = str4 != null ? "https://image.tmdb.org/t/p/w780".concat(str4) : null;
                        Integer num5 = fghVar.a;
                        if (num5 == null || (strValueOf = String.valueOf(num5.intValue())) == null) {
                            strValueOf = iIntValue + ":" + iIntValue2;
                        }
                        String str5 = strValueOf;
                        Integer num6 = fghVar.g;
                        String str6 = fghVar.c;
                        String str7 = (str6 == null || xcg.X0(str6)) ? null : str6;
                        Double d = fghVar.i;
                        return new nx4(iIntValue2, str3, ea8VarX, strConcat, iIntValue, str5, num6, str7, (d == null || d.doubleValue() <= 0.0d) ? null : d, 512);
                    }
                }
                return null;
            case 3:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    gVar2 = g.P;
                    String str8 = ((cte) obj2).a;
                    this.y = gVar2;
                    this.x = true;
                    objY2 = ((ep8) obj3).Y(str8, this);
                    if (objY2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    gVar2 = (g) this.y;
                    d26.N(obj);
                    objY2 = obj;
                }
                cnh cnhVar = (cnh) ((k3b) objY2).q;
                gVar2.getClass();
                return g.y(cnhVar);
            case 4:
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    this.x = true;
                    return ((xx8) this.y).c.m(((cze) obj3).b, (g79) obj2, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z5) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    this.x = true;
                    Serializable serializableE = ((d49) this.y).e((Long) obj3, (String) obj2, this);
                    return serializableE == jc3Var ? jc3Var : serializableE;
                }
                if (z6) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    this.x = true;
                    return ((ip9) this.y).e.a((wv0) obj3, (String) obj2, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z7) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 7:
                boolean z8 = this.x;
                if (!z8) {
                    d26.N(obj);
                    this.x = true;
                    Serializable serializableH = ((w73) this.y).H((String) obj3, (x73) obj2, this);
                    return serializableH == jc3Var ? jc3Var : serializableH;
                }
                if (z8) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 8:
                boolean z9 = this.x;
                if (!z9) {
                    d26.N(obj);
                    this.x = true;
                    return ((mua) this.y).b((wv0) obj3, (ym9) obj2, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z9) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                boolean z10 = this.x;
                if (!z10) {
                    d26.N(obj);
                    ym9Var = (ym9) obj3;
                    wv0 wv0Var = ym9Var.b;
                    this.y = ym9Var;
                    this.x = true;
                    objE = ((mua) obj2).e(wv0Var, this);
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z10) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ym9Var = (ym9) this.y;
                    d26.N(obj);
                    objE = obj;
                }
                Set set = (Set) objE;
                ym9Var.getClass();
                set.getClass();
                wv0 wv0Var2 = ym9Var.b;
                if (wv0Var2 == wv0.v && !ym9Var.c && ym9Var.v && (bn9Var = ym9Var.a) != bn9.t && bn9Var != bn9.u) {
                    return list;
                }
                ws4 ws4Var = wv0.z;
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : ws4Var) {
                    wv0 wv0Var3 = (wv0) obj4;
                    if (wv0Var3 != wv0Var2 && set.contains(wv0Var3)) {
                        arrayList.add(obj4);
                    }
                }
                return arrayList;
            case 10:
                boolean z11 = this.x;
                if (!z11) {
                    d26.N(obj);
                    int i2 = ((ym9) obj2).d;
                    this.x = true;
                    objC = ((uva) this.y).g.c((String) obj3, this);
                    if (objC == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z11) {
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
                    kt4 kt4Var = (kt4) obj5;
                    linkedHashMap.put(new k3b(new Integer(kt4Var.a), new Integer(kt4Var.b)), obj5);
                }
                return linkedHashMap;
            case 11:
                boolean z12 = this.x;
                if (!z12) {
                    d26.N(obj);
                    rbh rbhVar = (rbh) this.y;
                    SessionWorker sessionWorker = (SessionWorker) obj3;
                    Context context = sessionWorker.a;
                    rc0 rc0Var = (rc0) obj2;
                    pbh pbhVar = sessionWorker.i;
                    s1e s1eVar = new s1e(sessionWorker);
                    this.x = true;
                    if (c6e.u0(rbhVar, context, rc0Var, pbhVar, s1eVar, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z12) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return n78.a();
            case 12:
                String str9 = (String) obj2;
                String str10 = (String) obj3;
                boolean z13 = this.x;
                if (z13) {
                    if (z13) {
                        d26.N(obj);
                        objE2 = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                u5f u5fVar = ((w7f) this.y).c;
                this.x = true;
                bm2 bm2Var = u5fVar.a;
                objE2 = bm2Var.e(qo6.b, "discover/trending/{type}/{window}_500.json", new sq3(str10, str9, (byte) 11), new s69(bm2Var, b2), this);
                if (objE2 == jc3Var) {
                    return jc3Var;
                }
                pbd pbdVar = (pbd) objE2;
                if (!pbdVar.a()) {
                    ds.r(bjb.n("Simkl trending feed failed: ", pbdVar.a));
                    return null;
                }
                List list2 = (List) pbdVar.d;
                if (list2 != null) {
                    list = list2;
                }
                if (!list.isEmpty()) {
                    return list;
                }
                throw new IllegalStateException(("Simkl trending feed returned an empty body for " + str10 + "/" + str9).toString());
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                boolean z14 = this.x;
                if (z14) {
                    if (z14) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                s7f s7fVar = new s7f((Boolean) this.y, (w7f) obj3, (String) obj2, null);
                this.x = true;
                Object objQ = bv3.q(this, s7fVar);
                return objQ == jc3Var ? jc3Var : objQ;
            case 14:
                boolean z15 = this.x;
                if (!z15) {
                    d26.N(obj);
                    this.x = true;
                    return w0g.g((w0g) this.y, (l2d) obj3, (ArrayList) obj2, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z15) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 15:
                boolean z16 = this.x;
                if (!z16) {
                    d26.N(obj);
                    this.x = true;
                    Set set2 = f1i.r;
                    return ((f1i) this.y).a((String) obj3, (hai) obj2, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z16) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 16:
                boolean z17 = this.x;
                if (z17) {
                    if (z17) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                pti ptiVarS = ((oej) this.y).v.S();
                long j = ((yth) obj3).a;
                euh euhVar = (euh) obj2;
                if (euhVar != null) {
                    str = euhVar.a;
                    num2 = euhVar.b;
                    num3 = euhVar.c;
                } else {
                    num2 = null;
                    num3 = null;
                }
                this.x = true;
                Object objM0 = leg.M0(this, new cm8(str, num2, num3, j, null), ptiVarS.a, false, true);
                if (objM0 != jc3Var) {
                    objM0 = woiVar;
                }
                return objM0 == jc3Var ? jc3Var : woiVar;
            case 17:
                shj shjVar = (shj) obj3;
                String str11 = shjVar.a;
                wgj wgjVar = (wgj) this.y;
                boolean z18 = this.x;
                if (!z18) {
                    d26.N(obj);
                    rcj rcjVar = wgjVar.b;
                    LinkedHashMap linkedHashMap2 = shjVar.b;
                    this.x = true;
                    bm2 bm2Var2 = rcjVar.a;
                    objE3 = bm2Var2.e(qo6.b, bjb.p("discover/", str11), new xmh((String) obj2, linkedHashMap2), new xdi(bm2Var2, (byte) 14), this);
                    if (objE3 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z18) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objE3 = obj;
                }
                pbd pbdVar2 = (pbd) objE3;
                List list3 = (List) wgj.Y(pbdVar2, "discover " + str11);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    qh9 qh9VarU = bgd.U((r2k) it.next(), "US");
                    if (qh9VarU != null) {
                        arrayList2.add(qh9VarU);
                    }
                }
                if (shjVar.c) {
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    while (i < size) {
                        Object obj6 = arrayList2.get(i);
                        i++;
                        if (((qh9) obj6).m != null) {
                            arrayList3.add(obj6);
                        }
                    }
                    arrayList2 = arrayList3;
                }
                b3b b3bVarZ = ayc.z(pbdVar2);
                int i3 = b3bVarZ.c;
                if (i3 > 500) {
                    i3 = 500;
                }
                return new o73(arrayList2, b3b.a(b3bVarZ, i3));
            case 18:
                boolean z19 = this.x;
                if (z19) {
                    if (z19) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                erj erjVar = ((poj) this.y).a;
                this.x = true;
                bm2 bm2Var3 = erjVar.a;
                Object objE4 = bm2Var3.e(qo6.c, "sync/lists", new brj((String) obj2, (nmj) obj3, b3), new qcj(bm2Var3, b2), this);
                return objE4 == jc3Var ? jc3Var : objE4;
            default:
                boolean z20 = this.x;
                if (z20) {
                    if (z20) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                fzj fzjVar = ((ixj) this.y).b;
                String strX = wj7.X(edg.v0("v1|cancel|".concat(ze0.U0(62, new Object[]{new Long(((vtg) obj2).a)}))));
                this.x = true;
                bm2 bm2Var4 = fzjVar.a;
                Object objE5 = bm2Var4.e(qo6.f, "scrobble/playing", new ezj(strX, (azj) obj3, objArr == true ? 1 : 0), new drj(bm2Var4, (byte) 7), this);
                return objE5 == jc3Var ? jc3Var : objE5;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hr(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(1, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
    }
}
