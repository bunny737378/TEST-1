package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import com.cinopsys.movieshows.MainActivity;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class ha extends ojg implements ut5 {
    public Object A;
    public Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte w;
    public boolean x;
    public Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha(utg utgVar, String str, String str2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 22;
        vh9 vh9Var = wh9.Companion;
        this.A = utgVar;
        this.B = str;
        this.C = str2;
    }

    private final Object A(Object obj) {
        MainActivity mainActivity = (MainActivity) this.y;
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            e4a e4aVar = (e4a) this.C;
            int i = MainActivity.M0;
            dsi dsiVar = (dsi) e4aVar.getValue();
            if (dsiVar instanceof tri) {
                int iOrdinal = ((tri) dsiVar).a.ordinal();
                if (iOrdinal == 0) {
                    ny6 ny6VarU = mainActivity.u();
                    zg zgVar = mainActivity.J0;
                    if (zgVar == null) {
                        e77.X("updateLauncher");
                        throw null;
                    }
                    n5g n5gVar = ny6VarU.c;
                    dsi dsiVar2 = (dsi) n5gVar.getValue();
                    ec0 ec0Var = ny6VarU.e;
                    if (!(dsiVar2 instanceof tri) || ec0Var == null) {
                        vc7 vc7Var = ef8.b;
                        leg.X0("InAppUpdateManager", null, "Cannot start flexible update, state is not Available or updateInfo is null", false);
                    } else {
                        try {
                            ny6VarU.d();
                            n5gVar.n(null, yri.a);
                            g0l g0lVar = ny6VarU.b;
                            rfl rflVarA = rfl.a(0).a();
                            g0lVar.getClass();
                            g0l.b(ec0Var, zgVar, rflVarA);
                            vc7 vc7Var2 = ef8.b;
                        } catch (Exception e) {
                            vc7 vc7Var3 = ef8.b;
                            leg.g0("InAppUpdateManager", "Error starting flexible update", e);
                            n5gVar.n(null, new zri(e));
                        }
                    }
                } else if (iOrdinal == 1) {
                    ny6 ny6VarU2 = mainActivity.u();
                    zg zgVar2 = mainActivity.J0;
                    if (zgVar2 == null) {
                        e77.X("updateLauncher");
                        throw null;
                    }
                    n5g n5gVar2 = ny6VarU2.c;
                    dsi dsiVar3 = (dsi) n5gVar2.getValue();
                    ec0 ec0Var2 = ny6VarU2.e;
                    if (!(dsiVar3 instanceof tri) || ec0Var2 == null) {
                        vc7 vc7Var4 = ef8.b;
                        leg.X0("InAppUpdateManager", null, "Cannot start immediate update, state is not Available or updateInfo is null", false);
                    } else {
                        try {
                            g0l g0lVar2 = ny6VarU2.b;
                            rfl rflVarA2 = rfl.a(1).a();
                            g0lVar2.getClass();
                            g0l.b(ec0Var2, zgVar2, rflVarA2);
                            vc7 vc7Var5 = ef8.b;
                        } catch (Exception e2) {
                            vc7 vc7Var6 = ef8.b;
                            leg.g0("InAppUpdateManager", "Error starting immediate update", e2);
                            n5gVar2.n(null, new zri(e2));
                        }
                    }
                } else if (iOrdinal != 2) {
                    qp3.c();
                    return null;
                }
            } else if (dsiVar instanceof xri) {
                cyf cyfVar = (cyf) this.z;
                String str = (String) this.A;
                String str2 = (String) this.B;
                this.x = true;
                obj = cyf.b(cyfVar, str, str2, null, this, 12);
                jc3 jc3Var = jc3.q;
                if (obj == jc3Var) {
                    return jc3Var;
                }
            }
            return woi.a;
        }
        if (!z) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        if (((hyf) obj) == hyf.t) {
            ny6 ny6VarU3 = mainActivity.u();
            vc7 vc7Var7 = ef8.b;
            g0l g0lVar3 = ny6VarU3.b;
            sdl sdlVar = g0lVar3.a;
            String packageName = g0lVar3.c.getPackageName();
            sfl sflVar = sdlVar.a;
            if (sflVar == null) {
                mu5 mu5Var = sdl.e;
                Object[] objArr = {-9};
                mu5Var.getClass();
                if (Log.isLoggable("PlayCore", 6)) {
                    Log.e("PlayCore", mu5.g(mu5Var.b, "onError(%d)", objArr));
                }
                leg.k0(new g37(-9));
            } else {
                sdl.e.f("completeUpdate(%s)", packageName);
                jyg jygVar = new jyg();
                sflVar.a().post(new q9l(sflVar, jygVar, jygVar, new ial(jygVar, jygVar, packageName, sdlVar)));
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:31:0x0081  */
    /* JADX WARN: Code duplicated, block: B:34:0x008d  */
    private final Object B(Object obj) {
        dwg dwgVar;
        dwg dwgVar2;
        i1f i1fVar;
        a1a a1aVar;
        String str;
        yec yecVar = (yec) this.C;
        boolean z = this.x;
        woi woiVar = woi.a;
        if (!z) {
            d26.N(obj);
            dwgVar = (dwg) this.z;
            if (dwgVar != null) {
                th9 th9Var = dwgVar.a;
                if (th9Var != null) {
                    Integer num = new Integer(((List) this.A).indexOf(th9Var));
                    Integer num2 = num.intValue() >= 0 ? num : null;
                    if (num2 != null) {
                        qx3 qx3Var = (qx3) this.B;
                        int iIntValue = num2.intValue();
                        if (iIntValue != ((c4b) qx3Var.e.u).h()) {
                            this.y = dwgVar;
                            this.x = true;
                            Object objF = qx3Var.f(iIntValue, ayc.e0(0.0f, 0.0f, null, 7), this);
                            jc3 jc3Var = jc3.q;
                            if (objF == jc3Var) {
                                return jc3Var;
                            }
                            dwgVar2 = dwgVar;
                        }
                    }
                }
                i1fVar = dwgVar.c;
                if (i1fVar != null) {
                    if (dwgVar.a == th9.u) {
                        yecVar.B(new gzb(i1fVar));
                    } else {
                        yecVar.B(new uzb(i1fVar));
                    }
                }
                a1aVar = dwgVar.b;
                if (a1aVar != null) {
                    yecVar.B(new pzb(a1aVar));
                }
                str = dwgVar.d;
                if (str != null) {
                    yecVar.B(new t0c(dwgVar.e, dwgVar.f, str));
                }
            }
            return woiVar;
        }
        if (!z) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        dwgVar2 = (dwg) this.y;
        d26.N(obj);
        dwgVar = dwgVar2;
        i1fVar = dwgVar.c;
        if (i1fVar != null) {
            if (dwgVar.a == th9.u) {
                yecVar.B(new gzb(i1fVar));
            } else {
                yecVar.B(new uzb(i1fVar));
            }
        }
        a1aVar = dwgVar.b;
        if (a1aVar != null) {
            yecVar.B(new pzb(a1aVar));
        }
        str = dwgVar.d;
        if (str != null) {
            yecVar.B(new t0c(dwgVar.e, dwgVar.f, str));
        }
        return woiVar;
    }

    private final Object C(Object obj) {
        Object obj2 = this.C;
        qnc qncVar = (qnc) this.y;
        boolean z = this.x;
        try {
            if (!z) {
                d26.N(obj);
                knc kncVar = new knc((snc) this.z, qncVar, (String) this.A, (Integer) this.B, (Integer) obj2, null, (byte) 0);
                knc kncVar2 = new knc((snc) this.z, qncVar, (String) this.A, (Integer) this.B, (Integer) obj2, null, (byte) 1);
                this.x = true;
                Object objB = we6.b(true, kncVar, kncVar2, this);
                jc3 jc3Var = jc3.q;
                if (objB == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (!z) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
        } catch (Exception unused) {
            qncVar.A(oni.a);
        }
        return woi.a;
    }

    private final Object E(Object obj) throws Exception {
        Throwable th;
        jjd jjdVar;
        bjd bjdVar = (bjd) this.z;
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            jjd jjdVarF0 = bjdVar.f0((String) this.A);
            try {
                jjdVarF0.A(1, (String) this.B);
                Iterator it = ((List) this.C).iterator();
                int i = 2;
                while (it.hasNext()) {
                    jjdVarF0.e(i, ((Number) it.next()).intValue());
                    i++;
                }
                jjdVarF0.Z();
                this.z = null;
                this.y = jjdVarF0;
                this.x = true;
                Integer numQ = e9e.q(bjdVar);
                jc3 jc3Var = jc3.q;
                if (numQ == jc3Var) {
                    return jc3Var;
                }
                obj = numQ;
                jjdVar = jjdVarF0;
            } catch (Throwable th2) {
                th = th2;
                jjdVar = jjdVarF0;
                jjdVar.close();
                throw th;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jjdVar = (jjd) this.y;
            try {
                d26.N(obj);
            } catch (Throwable th3) {
                th = th3;
                jjdVar.close();
                throw th;
            }
        }
        return lra.l(jjdVar, ((Number) obj).intValue());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0046  */
    /* JADX WARN: Code duplicated, block: B:13:0x008c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0091  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x008a -> B:14:0x008d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object F(java.lang.Object r53) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha.F(java.lang.Object):java.lang.Object");
    }

    private final Object G(Object obj) throws Exception {
        Throwable th;
        jjd jjdVar;
        utg utgVar = (utg) this.A;
        bjd bjdVar = (bjd) this.z;
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            jjd jjdVarF0 = bjdVar.f0("\n        DELETE FROM sync_queue WHERE id = (\n            SELECT id FROM sync_queue\n            WHERE operation_type = ? AND media_type = ? AND backend_id = ?\n            AND watched_at = ?\n            ORDER BY created_at DESC LIMIT 1\n        )\n    ");
            try {
                hi2 hi2Var = utgVar.c;
                jjdVarF0.A(1, "ADD_HISTORY");
                vh9 vh9Var = wh9.Companion;
                jjdVarF0.A(2, "MOVIE");
                jjdVarF0.A(3, (String) this.B);
                jjdVarF0.A(4, (String) this.C);
                jjdVarF0.Z();
                this.z = null;
                this.y = jjdVarF0;
                this.x = true;
                Integer numQ = e9e.q(bjdVar);
                jc3 jc3Var = jc3.q;
                if (numQ == jc3Var) {
                    return jc3Var;
                }
                obj = numQ;
                jjdVar = jjdVarF0;
            } catch (Throwable th2) {
                th = th2;
                jjdVar = jjdVarF0;
                jjdVar.close();
                throw th;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jjdVar = (jjd) this.y;
            try {
                d26.N(obj);
            } catch (Throwable th3) {
                th = th3;
                jjdVar.close();
                throw th;
            }
        }
        return lra.l(jjdVar, ((Number) obj).intValue());
    }

    private final Object H(Object obj) {
        hc3 hc3Var = (hc3) this.y;
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            omb ombVar = (omb) this.z;
            gg4 gg4Var = new gg4((Object) hc3Var, (qt5) this.A, (qt5) this.B, this.C, (ja3) null, (byte) 2);
            this.y = null;
            this.x = true;
            Object objV = zr4.v(ombVar, gg4Var, this);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    private final Object I(Object obj) {
        omb ombVar = (omb) this.z;
        hc3 hc3Var = (hc3) this.y;
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            wxg wxgVar = new wxg(hc3Var, new mqb(ombVar), (gt5) this.A, (vt5) this.B, (gt5) this.C, null);
            this.y = null;
            this.x = true;
            Object objV = zr4.v(ombVar, wxgVar, this);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    private final Object J(Object obj) {
        boolean z = this.x;
        if (z) {
            if (z) {
                d26.N(obj);
                return obj;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        rbh rbhVar = new rbh((hc3) this.y, (vbd) this.A, (hc3) this.B, (rzd) this.z, (AtomicReference) this.C);
        rzd rzdVar = (rzd) this.z;
        this.x = true;
        Object objP = rzdVar.p(rbhVar, this);
        jc3 jc3Var = jc3.q;
        return objP == jc3Var ? jc3Var : objP;
    }

    private final Object K(Object obj) {
        ArrayList arrayList = (ArrayList) this.z;
        List<v2i> list = (List) this.y;
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            LinkedHashSet linkedHashSet = (LinkedHashSet) this.C;
            for (v2i v2iVar : list) {
                int i = v2iVar.c.a;
                if (i > 0) {
                    linkedHashSet.add(new Long(i));
                }
                arrayList.add(v2iVar);
            }
            if (arrayList.size() >= 500) {
                kfa kfaVar = (kfa) this.A;
                this.y = null;
                this.x = true;
                Object objE = kfaVar.E(arrayList, this);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            }
            return woi.a;
        }
        if (!z) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        m1d m1dVar = (m1d) this.B;
        m1dVar.q = arrayList.size() + m1dVar.q;
        arrayList.clear();
        return woi.a;
    }

    private final Object z(Object obj) {
        Object value;
        Object objI;
        Object value2;
        d28 d28Var = (d28) this.y;
        n5g n5gVar = d28Var.s;
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, d18.a((d18) value, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, true, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1, -193, 7)));
            g38 g38Var = d28Var.c;
            String str = (String) this.z;
            String str2 = (String) this.A;
            ArrayList arrayList = (ArrayList) this.B;
            this.x = true;
            objI = g38Var.i(str, str2, arrayList, this);
            jc3 jc3Var = jc3.q;
            if (objI == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
            objI = obj;
        }
        int iIntValue = ((Number) objI).intValue();
        String str3 = (String) this.C;
        do {
            value2 = n5gVar.getValue();
        } while (!n5gVar.i(value2, d18.a((d18) value2, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, deb.v, false, null, false, new eq1(dq1.t, iIntValue, str3, 8, 0), null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -1, -409, 7)));
        return woi.a;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((ha) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                ((ha) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return jc3.q;
            case 2:
                return ((ha) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((ha) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((ha) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((ha) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                return ((ha) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((ha) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((ha) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 9:
                return ((ha) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 10:
                return ((ha) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 11:
                return ((ha) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 12:
                return ((ha) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((ha) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 14:
                return ((ha) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 15:
                return ((ha) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 16:
                return ((ha) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 17:
                return ((ha) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 18:
                return ((ha) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 19:
                return ((ha) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 20:
                return ((ha) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 21:
                return ((ha) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 22:
                return ((ha) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 23:
                return ((ha) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 24:
                return ((ha) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 25:
                return ((ha) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 26:
                return ((ha) v((ja3) obj2, (List) obj)).x(woiVar);
            default:
                return ((ha) v((ja3) obj2, (bjd) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.C;
        switch (b) {
            case 0:
                return new ha((x9) this.z, (b35) this.B, (zy3) obj2, ja3Var);
            case 1:
                ha haVar = new ha((lw) this.z, (p9) this.A, (mv) this.B, (pp7) obj2, ja3Var, (byte) 1);
                haVar.y = obj;
                return haVar;
            case 2:
                return new ha((mg0) this.y, (cyf) this.z, (hc3) this.A, (e4a) this.B, (Resources) obj2, ja3Var, (byte) 2);
            case 3:
                ha haVar2 = new ha((p41) this.B, (gt5) obj2, ja3Var);
                haVar2.A = obj;
                return haVar2;
            case 4:
                return new ha(this.y, (tm1) this.z, (e4a) this.A, (e4a) this.B, (e4a) obj2, ja3Var, (byte) 4);
            case 5:
                ha haVar3 = new ha((String) this.A, (e4a) this.B, (Context) obj2, ja3Var, (byte) 5);
                haVar3.z = obj;
                return haVar3;
            case 6:
                return new ha((Long) this.y, (v2) this.z, (do7) this.A, (gt5) this.B, (et5) obj2, ja3Var, (byte) 6);
            case 7:
                return new ha((o1d) this.A, (o1d) this.B, (ymb) obj2, ja3Var, (byte) 7);
            case 8:
                return new ha((eq7) this.y, (e4a) this.z, (i4h) this.A, (z2h) this.B, (ww6) obj2, ja3Var, (byte) 8);
            case 9:
                return new ha((io1) this.y, (c4h) this.z, (eq7) this.A, (v4h) this.B, (ana) obj2, ja3Var, (byte) 9);
            case 10:
                ha haVar4 = new ha((o54) this.A, (y9h) this.B, (zd9) obj2, ja3Var, (byte) 10);
                haVar4.z = obj;
                return haVar4;
            case 11:
                return new ha((d28) this.y, (String) this.z, (g18) this.A, (z68) this.B, (d18) obj2, ja3Var, (byte) 11);
            case 12:
                return new ha((d28) this.y, (String) this.z, (String) this.A, (String) this.B, (String) obj2, ja3Var, (byte) 12);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new ha((d28) this.y, (String) this.z, (String) this.A, (ArrayList) this.B, (String) obj2, ja3Var, (byte) 13);
            case 14:
                return new ha((MainActivity) this.y, (cyf) this.z, (String) this.A, (String) this.B, (e4a) obj2, ja3Var, (byte) 14);
            case 15:
                return new ha((cyf) this.y, (String) this.z, (String) this.A, (l0a) this.B, (e4a) obj2, ja3Var, (byte) 15);
            case 16:
                return new ha((qza) this.z, (e4a) this.A, (qgi) this.B, (e4a) obj2, ja3Var, (byte) 16);
            case 17:
                return new ha((dwg) this.z, (List) this.A, (qx3) this.B, (yec) obj2, ja3Var, (byte) 17);
            case 18:
                return new ha((qnc) this.y, (snc) this.z, (String) this.A, (Integer) this.B, (Integer) obj2, ja3Var, (byte) 18);
            case 19:
                ha haVar5 = new ha((String) this.A, (String) this.B, (List) obj2, ja3Var, (byte) 19);
                haVar5.z = obj;
                return haVar5;
            case 20:
                return new ha((z3e) obj2, ja3Var);
            case 21:
                return new ha((cyf) this.y, (String) this.z, (String) this.A, (bze) this.B, (e4a) obj2, ja3Var, (byte) 21);
            case 22:
                utg utgVar = (utg) this.A;
                vh9 vh9Var = wh9.Companion;
                ha haVar6 = new ha(utgVar, (String) this.B, (String) obj2, ja3Var);
                haVar6.z = obj;
                return haVar6;
            case 23:
                ha haVar7 = new ha((omb) this.z, (vt5) this.A, (gt5) this.B, (mqb) obj2, ja3Var, (byte) 23);
                haVar7.y = obj;
                return haVar7;
            case 24:
                ha haVar8 = new ha((omb) this.z, (gt5) this.A, (vt5) this.B, (gt5) obj2, ja3Var, (byte) 24);
                haVar8.y = obj;
                return haVar8;
            case 25:
                ha haVar9 = new ha((rzd) this.z, (vbd) this.A, (hc3) this.B, (AtomicReference) obj2, ja3Var, (byte) 25);
                haVar9.y = obj;
                return haVar9;
            case 26:
                ha haVar10 = new ha((ArrayList) this.z, (kfa) this.A, (m1d) this.B, (LinkedHashSet) obj2, ja3Var, (byte) 26);
                haVar10.y = obj;
                return haVar10;
            default:
                ha haVar11 = new ha((String) this.A, (String) this.B, (String) obj2, ja3Var, (byte) 27);
                haVar11.z = obj;
                return haVar11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:342:0x08ec A[Catch: all -> 0x090e, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x090e, blocks: (B:336:0x08df, B:342:0x08ec, B:349:0x090a, B:350:0x090d, B:327:0x0893, B:332:0x08b2, B:319:0x086b, B:340:0x08e6, B:347:0x0908, B:333:0x08cf), top: B:405:0x085d, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:347:0x0908 A[Catch: all -> 0x0909, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x0909, blocks: (B:319:0x086b, B:340:0x08e6, B:347:0x0908, B:333:0x08cf), top: B:405:0x085d, outer: #9 }] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        x9 x9Var;
        Object objT;
        b35 b35Var;
        Object value;
        Object value2;
        p4g p4gVarA;
        AtomicBoolean atomicBoolean;
        Object objC;
        Object value3;
        Object obj2;
        Object value4;
        Object acdVar;
        Object objT2;
        inb inbVar;
        ymb ymbVar;
        Object acdVar2;
        Object obj3;
        Object objT3;
        zd9 zd9Var;
        Object value5;
        Object objF;
        Object value6;
        Object value7;
        Object objF2;
        Object objB;
        bu0 bu0Var;
        Object objB2;
        jjd jjdVar;
        Object objQ;
        int i = 2;
        u97 u97Var = null;
        Object[] objArr = 0;
        byte b = 3;
        byte b2 = 1;
        ja3 ja3Var = null;
        switch (this.w) {
            case 0:
                jc3 jc3Var = jc3.q;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    x9Var = (x9) this.z;
                    b35 b35Var2 = (b35) this.B;
                    zy3 zy3Var = (zy3) this.C;
                    this.y = x9Var;
                    this.A = b35Var2;
                    this.x = true;
                    objT = zy3Var.T(this);
                    if (objT == jc3Var) {
                        return jc3Var;
                    }
                    b35Var = b35Var2;
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    b35Var = (b35) this.A;
                    x9Var = (x9) this.y;
                    d26.N(obj);
                    objT = obj;
                }
                x9Var.p(b35Var, objT);
                return woi.a;
            case 1:
                mv mvVar = (mv) this.B;
                lw lwVar = (lw) this.z;
                hc3 hc3Var = (hc3) this.y;
                jc3 jc3Var2 = jc3.q;
                boolean z2 = this.x;
                try {
                    if (z2) {
                        if (!z2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        throw new wv2();
                    }
                    d26.N(obj);
                    aq7 aq7Var = bq7.a;
                    View view = lwVar.q;
                    aq7Var.getClass();
                    j27 j27Var = new j27(view);
                    fq7 fq7Var = new fq7(lwVar.q, new lv((pp7) this.C), j27Var);
                    if (mdg.a) {
                        i53.A(hc3Var, null, null, new cr(b2, ja3Var, mvVar, j27Var), 3);
                    }
                    p9 p9Var = (p9) this.A;
                    if (p9Var != null) {
                        p9Var.j(fq7Var);
                    }
                    mvVar.c = fq7Var;
                    this.y = null;
                    this.x = true;
                    lwVar.a(fq7Var, this);
                    return jc3Var2;
                } catch (Throwable th) {
                    mvVar.c = null;
                    throw th;
                }
            case 2:
                jc3 jc3Var3 = jc3.q;
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    mg0 mg0Var = (mg0) this.y;
                    t32 t32Var = mg0Var.j;
                    xf0 xf0Var = new xf0((cyf) this.z, (hc3) this.A, (e4a) this.B, (Resources) this.C, mg0Var);
                    this.x = true;
                    if (t32Var.a(xf0Var, this) == jc3Var3) {
                        return jc3Var3;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
            case 3:
                p41 p41Var = (p41) this.B;
                n5g n5gVar = p41Var.b;
                hc3 hc3Var2 = (hc3) this.A;
                jc3 jc3Var4 = jc3.q;
                boolean z4 = this.x;
                ja3 ja3Var2 = null;
                try {
                    try {
                        if (!z4) {
                            d26.N(obj);
                            do {
                                value2 = n5gVar.getValue();
                            } while (!n5gVar.i(value2, new Integer(((Number) value2).intValue() + 1)));
                            if (p41Var.b()) {
                                do {
                                    value3 = n5gVar.getValue();
                                } while (!n5gVar.i(value3, new Integer(((Number) value3).intValue() - 1)));
                                return null;
                            }
                            AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
                            az3 az3VarC = i53.c(hc3Var2, null, new m41(objArr == true ? 1 : 0, ja3Var2, (gt5) this.C), 3);
                            p4gVarA = i53.A(hc3Var2, null, null, new c0((Object) p41Var, (Object) atomicBoolean2, (Object) az3VarC, ja3Var2, (byte) 12), 3);
                            try {
                                this.A = null;
                                this.y = atomicBoolean2;
                                this.z = p4gVarA;
                                this.x = true;
                                objC = az3VarC.C(this);
                                if (objC == jc3Var4) {
                                    return jc3Var4;
                                }
                                p4gVarA.l(null);
                                obj2 = objC;
                            } catch (CancellationException e) {
                                e = e;
                                atomicBoolean = atomicBoolean2;
                                if (atomicBoolean.get()) {
                                    throw e;
                                }
                                p4gVarA.l(null);
                                obj2 = null;
                            }
                        } else {
                            if (!z4) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            p4gVarA = (p4g) this.z;
                            atomicBoolean = (AtomicBoolean) this.y;
                            try {
                                d26.N(obj);
                                objC = obj;
                                p4gVarA.l(null);
                                obj2 = objC;
                            } catch (CancellationException e2) {
                                e = e2;
                                if (atomicBoolean.get()) {
                                    throw e;
                                }
                                p4gVarA.l(null);
                                obj2 = null;
                            }
                        }
                        do {
                            value4 = n5gVar.getValue();
                        } while (!n5gVar.i(value4, new Integer(((Number) value4).intValue() - 1)));
                        return obj2;
                    } catch (Throwable th2) {
                        u97Var.l(null);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, new Integer(((Number) value).intValue() - 1)));
                    throw th3;
                }
            case 4:
                e4a e4aVar = (e4a) this.C;
                e4a e4aVar2 = (e4a) this.A;
                Object obj4 = this.y;
                e4a e4aVar3 = (e4a) this.B;
                jc3 jc3Var5 = jc3.q;
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    if (((Boolean) e4aVar2.getValue()).booleanValue()) {
                        e4aVar2.setValue(Boolean.FALSE);
                        e4aVar3.setValue(obj4);
                    } else if (!obj4.equals(e4aVar3.getValue())) {
                        e4aVar3.setValue(obj4);
                        e4aVar.setValue(Boolean.TRUE);
                        this.x = true;
                        if (bf3.p(180L, this) == jc3Var5) {
                            return jc3Var5;
                        }
                    }
                    return woi.a;
                }
                if (!z5) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                e4aVar.setValue(Boolean.FALSE);
                return woi.a;
            case 5:
                e4a e4aVar4 = (e4a) this.B;
                String str = (String) this.A;
                woi woiVar = woi.a;
                jc3 jc3Var6 = jc3.q;
                boolean z6 = this.x;
                try {
                    if (!z6) {
                        d26.N(obj);
                        if (str == null || xcg.X0(str)) {
                            e4aVar4.setValue(null);
                        } else {
                            Context context = (Context) this.C;
                            this.z = null;
                            this.y = e4aVar4;
                            this.x = true;
                            ef8 ef8Var = nn2.a;
                            objT2 = i53.T(xc4.a, new vt(b, ja3Var, context, str), this);
                            if (objT2 == jc3Var6) {
                                return jc3Var6;
                            }
                        }
                        return woiVar;
                    }
                    if (!z6) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    e4aVar4 = (e4a) this.y;
                    d26.N(obj);
                    objT2 = obj;
                    m3b m3bVar = (m3b) objT2;
                    if (m3bVar != null) {
                        e4aVar4.setValue(new wl2(((long) m3bVar.d) << 32));
                        acdVar = woiVar;
                        Throwable thA = dcd.a(acdVar);
                        if (thA != null) {
                            if (thA instanceof CancellationException) {
                                throw thA;
                            }
                            leg.X0(nn2.a.a, thA, bjb.p("rememberExtractedPosterColor failed for ", str), true);
                        }
                    }
                } catch (Throwable th4) {
                    acdVar = new acd(th4);
                }
                return woiVar;
            case 6:
                Long l = (Long) this.y;
                jc3 jc3Var7 = jc3.q;
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    if (l != null) {
                        ListIterator listIterator = ((v2) this.z).listIterator(0);
                        int i2 = 0;
                        while (true) {
                            if (!listIterator.hasNext()) {
                                i2 = -1;
                            } else if (((yth) listIterator.next()).a != l.longValue()) {
                                i2++;
                            }
                        }
                        if (i2 >= 0) {
                            do7 do7Var = (do7) this.A;
                            this.x = true;
                            pq6 pq6Var = do7.w;
                            if (do7Var.f(i2, 0, this) == jc3Var7) {
                                return jc3Var7;
                            }
                        }
                        ((et5) this.C).b();
                    }
                    return woi.a;
                }
                if (!z7) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ((gt5) this.B).j(l);
                ((et5) this.C).b();
                return woi.a;
            case 7:
                woi woiVar2 = woi.a;
                jc3 jc3Var8 = jc3.q;
                boolean z8 = this.x;
                try {
                    if (!z8) {
                        d26.N(obj);
                        inb inbVar2 = (inb) ((o1d) this.A).q;
                        if (inbVar2 == null) {
                            return null;
                        }
                        ymb ymbVar2 = (ymb) this.C;
                        this.y = ymbVar2;
                        this.z = inbVar2;
                        this.x = true;
                        if (!inbVar2.e) {
                            inbVar2.e = true;
                            if (inbVar2.b.q.P()) {
                                ick.Q(inbVar2.b, "ROLLBACK TRANSACTION");
                            }
                        }
                        if (woiVar2 == jc3Var8) {
                            return jc3Var8;
                        }
                        inbVar = inbVar2;
                        ymbVar = ymbVar2;
                    } else {
                        if (!z8) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        inbVar = (inb) this.z;
                        ymbVar = (ymb) this.y;
                        d26.N(obj);
                    }
                    e53 e53Var = inbVar.b;
                    e53Var.u = null;
                    e53Var.v = null;
                    ymbVar.e(e53Var);
                    break;
                } catch (Throwable th5) {
                    Throwable th6 = (Throwable) ((o1d) this.B).q;
                    if (th6 == null) {
                        throw th5;
                    }
                    gq4.G(th6, th5);
                }
                return woiVar2;
            case 8:
                eq7 eq7Var = (eq7) this.y;
                jc3 jc3Var9 = jc3.q;
                boolean z9 = this.x;
                try {
                    if (!z9) {
                        d26.N(obj);
                        ba0 ba0VarW = e77.W(new kt2((e4a) this.z, (byte) 5));
                        y32 y32Var = new y32(eq7Var, (i4h) this.A, (z2h) this.B, (ww6) this.C, (byte) 2);
                        this.x = true;
                        if (ba0VarW.a(y32Var, this) == jc3Var9) {
                            return jc3Var9;
                        }
                    } else {
                        if (!z9) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    yy1.a0(eq7Var);
                    return woi.a;
                } catch (Throwable th7) {
                    yy1.a0(eq7Var);
                    throw th7;
                }
            case 9:
                woi woiVar3 = woi.a;
                jc3 jc3Var10 = jc3.q;
                boolean z10 = this.x;
                if (!z10) {
                    d26.N(obj);
                    io1 io1Var = (io1) this.y;
                    c4h c4hVar = (c4h) this.z;
                    l0h l0hVar = ((eq7) this.A).a;
                    u4h u4hVar = ((v4h) this.B).a;
                    ana anaVar = (ana) this.C;
                    this.x = true;
                    int iG = anaVar.g(h5h.f(c4hVar.b));
                    Object objA = io1Var.a(iG < u4hVar.a.a.t.length() ? u4hVar.b(iG) : iG != 0 ? u4hVar.b(iG - 1) : new b1d(0.0f, 0.0f, 1.0f, (int) (j1h.a(l0hVar.b, l0hVar.g, l0hVar.h, l0hVar.i) & 4294967295L)), this);
                    if (objA != jc3Var10) {
                        objA = woiVar3;
                    }
                    if (objA == jc3Var10) {
                        return jc3Var10;
                    }
                } else {
                    if (!z10) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar3;
            case 10:
                y9h y9hVar = (y9h) this.B;
                o54 o54Var = (o54) this.A;
                jc3 jc3Var11 = jc3.q;
                boolean z11 = this.x;
                try {
                    if (!z11) {
                        d26.N(obj);
                        boolean zBooleanValue = ((Boolean) o54Var.g.c.q.getValue()).booleanValue();
                        zd9 zd9Var2 = (zd9) this.C;
                        w44 w44Var = o54Var.c;
                        this.z = null;
                        this.y = zd9Var2;
                        this.x = true;
                        objT3 = i53.T(w44Var.j, new g7(w44Var, y9hVar, zBooleanValue ? 1 : 0, null), this);
                        if (objT3 == jc3Var11) {
                            return jc3Var11;
                        }
                        zd9Var = zd9Var2;
                    } else {
                        if (!z11) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        zd9Var = (zd9) this.y;
                        d26.N(obj);
                        objT3 = obj;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj5 : (Iterable) objT3) {
                        fed fedVar = (fed) obj5;
                        if (zd9Var != zd9.q) {
                            if (fedVar.c == (zd9Var == zd9.t)) {
                            }
                        }
                        arrayList.add(obj5);
                    }
                    acdVar2 = ayc.k0(arrayList);
                    break;
                } catch (Throwable th8) {
                    acdVar2 = new acd(th8);
                }
                if (acdVar2 instanceof acd) {
                    acdVar2 = acdVar2;
                } else {
                    v2 v2Var = (v2) acdVar2;
                    n5g n5gVar2 = o54Var.o;
                    while (true) {
                        Object value8 = n5gVar2.getValue();
                        x44 x44VarA = (x44) value8;
                        if (x44VarA.b().a.equals(y9hVar)) {
                            obj3 = value8;
                            x44VarA = x44.a(x44VarA, false, null, null, null, null, null, null, null, null, v2Var, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67108351);
                        } else {
                            obj3 = value8;
                        }
                        if (!n5gVar2.i(obj3, x44VarA)) {
                            acdVar2 = acdVar2;
                        }
                    }
                }
                Throwable thA2 = dcd.a(acdVar2);
                if (thA2 != null) {
                    if (thA2 instanceof CancellationException) {
                        throw thA2;
                    }
                    leg.g0(o54Var.q.a, "showRewatches failed period=" + y9hVar, thA2);
                }
                return woi.a;
            case 11:
                d18 d18Var = (d18) this.C;
                z68 z68Var = (z68) this.B;
                g18 g18Var = (g18) this.A;
                List<pz7> list = g18Var.a;
                d28 d28Var = (d28) this.y;
                n5g n5gVar3 = d28Var.s;
                jc3 jc3Var12 = jc3.q;
                boolean z12 = this.x;
                if (!z12) {
                    d26.N(obj);
                    do {
                        value5 = n5gVar3.getValue();
                    } while (!n5gVar3.i(value5, d18.a((d18) value5, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, true, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -8388609, -1, 7)));
                    g38 g38Var = d28Var.c;
                    String str2 = (String) this.z;
                    int i3 = g18Var.b + 1;
                    String strB = d28.B(z68Var);
                    String strZ = d28.z(d18Var.r);
                    String strA = d28.A(d18Var.s);
                    this.x = true;
                    objF = g38Var.f(str2, i3, strB, strZ, strA, this);
                    if (objF == jc3Var12) {
                        return jc3Var12;
                    }
                } else {
                    if (!z12) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objF = ((dcd) obj).q;
                }
                if (dcd.a(objF) == null) {
                    m48 m48Var = (m48) objF;
                    HashSet hashSet = new HashSet();
                    for (pz7 pz7Var : list) {
                        hashSet.add(new k3b(pz7Var.b, pz7Var.a));
                    }
                    List list2 = m48Var.a;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj6 : list2) {
                        pz7 pz7Var2 = (pz7) obj6;
                        if (!hashSet.contains(new k3b(pz7Var2.b, pz7Var2.a))) {
                            arrayList2.add(obj6);
                        }
                    }
                    LinkedHashMap linkedHashMap = d28Var.v;
                    ArrayList arrayListF1 = ql2.f1(list, arrayList2);
                    b3b b3bVar = m48Var.b;
                    linkedHashMap.put(z68Var, new g18(b3bVar.a, arrayListF1, b3bVar.b()));
                    do {
                        value7 = n5gVar3.getValue();
                    } while (!n5gVar3.i(value7, d18.a((d18) value7, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -8388609, -1, 7)));
                    d28Var.n(z68Var);
                } else {
                    do {
                        value6 = n5gVar3.getValue();
                    } while (!n5gVar3.i(value6, d18.a((d18) value6, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, false, null, null, null, false, false, false, false, null, 0, false, null, false, false, false, null, null, null, null, false, null, false, null, false, null, null, null, false, false, false, 0, 0, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, 0, false, null, null, -8388609, -1, 7)));
                }
                return woi.a;
            case 12:
                jc3 jc3Var13 = jc3.q;
                boolean z13 = this.x;
                if (!z13) {
                    d26.N(obj);
                    g38 g38Var2 = ((d28) this.y).c;
                    String str3 = (String) this.z;
                    String str4 = (String) this.A;
                    String str5 = (String) this.B;
                    String str6 = (String) this.C;
                    this.x = true;
                    objF2 = g38Var2.f(str3, 1, str4, str5, str6, this);
                    if (objF2 == jc3Var13) {
                        return jc3Var13;
                    }
                } else {
                    if (!z13) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objF2 = ((dcd) obj).q;
                }
                return new dcd(objF2);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return z(obj);
            case 14:
                return A(obj);
            case 15:
                e4a e4aVar5 = (e4a) this.C;
                jc3 jc3Var14 = jc3.q;
                boolean z14 = this.x;
                if (!z14) {
                    d26.N(obj);
                    if (((nz9) e4aVar5.getValue()).c != null) {
                        nz9 nz9Var = (nz9) e4aVar5.getValue();
                        if (!nz9Var.b && nz9Var.d != null) {
                            cyf cyfVar = (cyf) this.y;
                            String str7 = (String) this.z;
                            String str8 = (String) this.A;
                            xxf xxfVar = xxf.t;
                            this.x = true;
                            objB = cyf.b(cyfVar, str7, str8, xxfVar, this, 4);
                            if (objB == jc3Var14) {
                                return jc3Var14;
                            }
                        }
                    }
                    return woi.a;
                }
                if (!z14) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                objB = obj;
                if (((hyf) objB) == hyf.t) {
                    ((l0a) this.B).E(yw9.a);
                }
                return woi.a;
            case 16:
                woi woiVar4 = woi.a;
                e4a e4aVar6 = (e4a) this.A;
                jc3 jc3Var15 = jc3.q;
                boolean z15 = this.x;
                if (!z15) {
                    d26.N(obj);
                    String str9 = (String) e4aVar6.getValue();
                    if (str9 != null) {
                        List list3 = bu0.h;
                        bu0 bu0VarH = ae0.h(str9);
                        if (bu0VarH != null) {
                            ba0 ba0VarW2 = e77.W(new ok5(this.B, (byte) 18));
                            z61 z61Var = new z61(i, ja3Var, (byte) 7);
                            this.y = bu0VarH;
                            this.x = true;
                            if (bf3.w(ba0VarW2, z61Var, this) == jc3Var15) {
                                return jc3Var15;
                            }
                            bu0Var = bu0VarH;
                        }
                    }
                    return woiVar4;
                }
                if (!z15) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bu0Var = (bu0) this.y;
                d26.N(obj);
                e4aVar6.setValue(null);
                ((e4a) this.C).setValue(bu0Var);
                ((qza) this.z).q();
                return woiVar4;
            case 17:
                return B(obj);
            case 18:
                return C(obj);
            case 19:
                return E(obj);
            case 20:
                return F(obj);
            case 21:
                e4a e4aVar7 = (e4a) this.C;
                jc3 jc3Var16 = jc3.q;
                boolean z16 = this.x;
                if (!z16) {
                    d26.N(obj);
                    if (((nxe) e4aVar7.getValue()).c != null) {
                        nxe nxeVar = (nxe) e4aVar7.getValue();
                        if (!nxeVar.b && nxeVar.d != null) {
                            cyf cyfVar2 = (cyf) this.y;
                            String str10 = (String) this.z;
                            String str11 = (String) this.A;
                            xxf xxfVar2 = xxf.t;
                            this.x = true;
                            objB2 = cyf.b(cyfVar2, str10, str11, xxfVar2, this, 4);
                            if (objB2 == jc3Var16) {
                                return jc3Var16;
                            }
                        }
                    }
                    return woi.a;
                }
                if (!z16) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                objB2 = obj;
                if (((hyf) objB2) == hyf.t) {
                    ((bze) this.B).V(ive.a);
                }
                return woi.a;
            case 22:
                return G(obj);
            case 23:
                return H(obj);
            case 24:
                return I(obj);
            case 25:
                return J(obj);
            case 26:
                return K(obj);
            default:
                bjd bjdVar = (bjd) this.z;
                jc3 jc3Var17 = jc3.q;
                boolean z17 = this.x;
                if (!z17) {
                    d26.N(obj);
                    jjd jjdVarF0 = bjdVar.f0("UPDATE watch_history SET backend_history_id = ?, provenance = 'SYNCED', kind = 'REWATCH' WHERE id = (SELECT id FROM watch_history WHERE provenance IN ('LOCAL','UNBOUND','RESTORED') AND media_type = 'movie' AND media_backend_id = ? AND watched_at = ? ORDER BY id LIMIT 1)");
                    try {
                        jjdVarF0.A(1, (String) this.A);
                        jjdVarF0.A(2, (String) this.B);
                        jjdVarF0.A(3, (String) this.C);
                        jjdVarF0.Z();
                        this.z = null;
                        this.y = jjdVarF0;
                        this.x = true;
                        objQ = e9e.q(bjdVar);
                        if (objQ == jc3Var17) {
                            return jc3Var17;
                        }
                        jjdVar = jjdVarF0;
                    } catch (Throwable th9) {
                        th = th9;
                        jjdVar = jjdVarF0;
                        jjdVar.close();
                        throw th;
                    }
                } else {
                    if (!z17) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar = (jjd) this.y;
                    try {
                        d26.N(obj);
                        objQ = obj;
                    } catch (Throwable th10) {
                        th = th10;
                        jjdVar.close();
                        throw th;
                    }
                }
                return lra.l(jjdVar, ((Number) objQ).intValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha(p41 p41Var, gt5 gt5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 3;
        this.B = p41Var;
        this.C = gt5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha(z3e z3eVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 20;
        this.C = z3eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha(x9 x9Var, b35 b35Var, zy3 zy3Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.z = x9Var;
        this.B = b35Var;
        this.C = zy3Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ha(Object obj, Object obj2, Object obj3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = obj;
        this.B = obj2;
        this.C = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ha(Object obj, Object obj2, Object obj3, Object obj4, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
        this.B = obj3;
        this.C = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ha(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
        this.B = obj4;
        this.C = obj5;
    }
}
