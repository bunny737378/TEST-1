package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;
import com.cinopsys.movieshows.data.worker.BackgroundSyncWorker;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class c8 extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public final /* synthetic */ Object x;
    public boolean y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c8(t8 t8Var, boolean z, Object obj, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.x = t8Var;
        this.y = z;
        this.z = obj;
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
            case 19:
                break;
            case 20:
                break;
            case 21:
                break;
            case 22:
                break;
            case 23:
                break;
            case 24:
                break;
            case 25:
                break;
        }
        return ((c8) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.z;
        Object obj2 = this.x;
        switch (b) {
            case 0:
                return new c8((t8) obj2, this.y, (ec5) obj, ja3Var, (byte) 0);
            case 1:
                return new c8((t8) obj2, this.y, (z8) obj, ja3Var, (byte) 1);
            case 2:
                return new c8((byte) 2, ja3Var, (jr) obj2, (vt5) obj);
            case 3:
                return new c8((byte) 3, ja3Var, (fy) obj2, (qzg) obj);
            case 4:
                return new c8((byte) 4, ja3Var, (yy0) obj2, (gt5) obj);
            case 5:
                return new c8((byte) 5, ja3Var, (BackgroundSyncWorker) obj2, (wv0) obj);
            case 6:
                return new c8((byte) 6, ja3Var, (re1) obj2, (pe1) obj);
            case 7:
                return new c8((byte) 7, ja3Var, (qk3) obj2, (ArrayList) obj);
            case 8:
                return new c8((byte) 8, ja3Var, (wu4) obj2, (ArrayList) obj);
            case 9:
                return new c8((byte) 9, ja3Var, (wu4) obj2, (List) obj);
            case 10:
                return new c8((byte) 10, ja3Var, (m45) obj2, (ArrayList) obj);
            case 11:
                return new c8((byte) 11, ja3Var, (m45) obj2, (n45) obj);
            case 12:
                return new c8((byte) 12, ja3Var, (sg5) obj2, (o1d) obj);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new c8((byte) 13, ja3Var, (ep8) obj2, (cte) obj);
            case 14:
                return new c8((byte) 14, ja3Var, (p09) obj2, (ArrayList) obj);
            case 15:
                return new c8((byte) 15, ja3Var, (mv9) obj2, (ArrayList) obj);
            case 16:
                return new c8((byte) 16, ja3Var, (aea) obj2, (ArrayList) obj);
            case 17:
                return new c8((byte) 17, ja3Var, (kfa) obj2, (String) obj);
            case 18:
                return new c8((byte) 18, ja3Var, (jbb) obj2, (jgb) obj);
            case 19:
                return new c8((byte) 19, ja3Var, (lxc) obj2, (String) obj);
            case 20:
                return new c8((byte) 20, ja3Var, (rud) obj2, (ArrayList) obj);
            case 21:
                return new c8((byte) 21, ja3Var, (Map) obj2, (tme) obj);
            case 22:
                return new c8((byte) 22, ja3Var, (ate) obj2, (List) obj);
            case 23:
                return new c8((byte) 23, ja3Var, (x8f) obj2, (String) obj);
            case 24:
                return new c8((byte) 24, ja3Var, (oej) obj2, (tdj) obj);
            case 25:
                return new c8((byte) 25, ja3Var, (oej) obj2, (yth) obj);
            default:
                return new c8((byte) 26, ja3Var, (mlj) obj2, (ArrayList) obj);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        ay ayVar;
        Object objZ;
        Object objJ;
        Object objJ2;
        Object objU;
        byte b = this.w;
        byte b2 = 0;
        i = 0;
        int i = 0;
        i = 0;
        i = 0;
        int i2 = 0;
        b2 = 0;
        Object obj2 = woi.a;
        Object obj3 = jc3.q;
        Object obj4 = this.z;
        Object obj5 = this.x;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                d26.N(obj);
                t8 t8Var = (t8) obj5;
                if (this.y && ((ec5) obj4).d) {
                    b2 = 1;
                }
                x7 x7Var = t8.h;
                t8Var.getClass();
                return new Integer(b2);
            case 1:
                d26.N(obj);
                t8 t8Var2 = (t8) obj5;
                if (this.y) {
                    w8 w8Var = (w8) ((z8) obj4);
                    if (w8Var.b == 1 && w8Var.c == 1) {
                        i2 = 1;
                    }
                }
                x7 x7Var2 = t8.h;
                t8Var2.getClass();
                return new Integer(i2);
            case 2:
                jr jrVar = (jr) obj5;
                boolean z = this.y;
                if (!z) {
                    d26.N(obj);
                    fr frVar = new fr(jrVar, b2);
                    c0 c0Var = new c0((byte) 3, ja3Var, (vt5) obj4, jrVar);
                    this.y = true;
                    if (bn1.W(frVar, c0Var, this) == obj3) {
                        return obj3;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                qw3 qw3VarC = jrVar.c();
                b4b b4bVar = jrVar.j;
                Object objA = qw3VarC.a(b4bVar.h());
                if (objA == null) {
                    return obj2;
                }
                if (Math.abs(b4bVar.h() - jrVar.c().f(objA)) >= 0.5f || !((Boolean) jrVar.a.j(objA)).booleanValue()) {
                    return obj2;
                }
                jrVar.h.setValue(objA);
                jrVar.g.setValue(objA);
                return obj2;
            case 3:
                fy fyVar = (fy) obj5;
                pzf pzfVar = fyVar.e;
                View view = fyVar.a;
                boolean z2 = this.y;
                byte b3 = 2;
                try {
                    if (!z2) {
                        d26.N(obj);
                        cy cyVar = new cy();
                        qzg qzgVar = (qzg) obj4;
                        ay ayVar2 = new ay(cyVar, new xx(fyVar, qzgVar, (byte) 0), new xx(fyVar, qzgVar, (byte) 1), view);
                        gt5 gt5Var = fyVar.b;
                        if (gt5Var != null && (ayVar = (ay) gt5Var.j(ayVar2)) != null) {
                            ayVar2 = ayVar;
                        }
                        Looper looperMyLooper = Looper.myLooper();
                        Handler handler = view.getHandler();
                        if (looperMyLooper != (handler != null ? handler.getLooper() : null)) {
                            ey eyVar = fyVar.i;
                            if (eyVar == null) {
                                eyVar = new ey(fyVar, ayVar2, cyVar, b2);
                                fyVar.i = eyVar;
                            }
                            view.post(eyVar);
                        } else {
                            ActionMode actionModeStartActionMode = view.startActionMode(new qg5(ayVar2), 1);
                            if (actionModeStartActionMode == null) {
                                return obj2;
                            }
                            fyVar.h = actionModeStartActionMode;
                        }
                        this.y = true;
                        Object objT = cyVar.a.t(this);
                        if (objT != obj3) {
                            objT = obj2;
                        }
                        if (objT == obj3) {
                            return obj3;
                        }
                    } else {
                        if (!z2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    pzfVar.a();
                    Looper looperMyLooper2 = Looper.myLooper();
                    Handler handler2 = view.getHandler();
                    if (looperMyLooper2 != (handler2 != null ? handler2.getLooper() : null)) {
                        Runnable cfVar = fyVar.j;
                        if (cfVar == null) {
                            cfVar = new cf(fyVar, b3);
                            fyVar.j = cfVar;
                        }
                        view.post(cfVar);
                    } else {
                        ActionMode actionMode = fyVar.h;
                        if (actionMode != null) {
                            actionMode.finish();
                        }
                    }
                    Runnable runnable = fyVar.i;
                    if (runnable != null) {
                        view.removeCallbacks(runnable);
                    }
                    fyVar.h = null;
                    return obj2;
                } catch (Throwable th) {
                    pzfVar.a();
                    Looper looperMyLooper3 = Looper.myLooper();
                    Handler handler3 = view.getHandler();
                    if (looperMyLooper3 != (handler3 != null ? handler3.getLooper() : null)) {
                        Runnable cfVar2 = fyVar.j;
                        if (cfVar2 == null) {
                            cfVar2 = new cf(fyVar, b3);
                            fyVar.j = cfVar2;
                        }
                        view.post(cfVar2);
                    } else {
                        ActionMode actionMode2 = fyVar.h;
                        if (actionMode2 != null) {
                            actionMode2.finish();
                        }
                    }
                    Runnable runnable2 = fyVar.i;
                    if (runnable2 != null) {
                        view.removeCallbacks(runnable2);
                    }
                    fyVar.h = null;
                    throw th;
                }
            case 4:
                boolean z3 = this.y;
                if (!z3) {
                    d26.N(obj);
                    this.y = true;
                    Object objA2 = ((yy0) obj5).b.a(this, (gt5) obj4);
                    return objA2 == obj3 ? obj3 : objA2;
                }
                if (z3) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                boolean z4 = this.y;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                BackgroundSyncWorker backgroundSyncWorker = (BackgroundSyncWorker) obj5;
                wv0 wv0Var = (wv0) obj4;
                this.y = true;
                xe8 xe8Var = BackgroundSyncWorker.i;
                Object objI = backgroundSyncWorker.g.i(wv0Var, new a0(new c0((byte) 11, ja3Var, backgroundSyncWorker, wv0Var), ja3Var, (byte) 8), this);
                return objI == obj3 ? obj3 : objI;
            case 6:
                pe1 pe1Var = (pe1) obj4;
                f4b f4bVar = ((re1) obj5).c;
                boolean z5 = this.y;
                try {
                    if (!z5) {
                        d26.N(obj);
                        f4bVar.setValue(pe1Var);
                        this.y = true;
                        Object objT2 = pe1Var.b.t(this);
                        if (objT2 != obj3) {
                            objT2 = obj2;
                        }
                        if (objT2 == obj3) {
                            return obj3;
                        }
                    } else {
                        if (!z5) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    f4bVar.setValue(null);
                    return obj2;
                } catch (Throwable th2) {
                    f4bVar.setValue(null);
                    throw th2;
                }
            case 7:
                boolean z6 = this.y;
                if (!z6) {
                    d26.N(obj);
                    this.y = true;
                    return jk3.g((qk3) obj5, (ArrayList) obj4, this) == obj3 ? obj3 : obj2;
                }
                if (z6) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 8:
                boolean z7 = this.y;
                if (!z7) {
                    d26.N(obj);
                    this.y = true;
                    return wu4.e((wu4) obj5, (ArrayList) obj4, this) == obj3 ? obj3 : obj2;
                }
                if (z7) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                boolean z8 = this.y;
                if (!z8) {
                    d26.N(obj);
                    this.y = true;
                    return wu4.t((wu4) obj5, (List) obj4, this) == obj3 ? obj3 : obj2;
                }
                if (z8) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 10:
                boolean z9 = this.y;
                if (z9) {
                    if (z9) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                m45 m45Var = (m45) obj5;
                this.y = true;
                m45Var.getClass();
                return m45.k(m45Var, (ArrayList) obj4, this) == obj3 ? obj3 : obj2;
            case 11:
                boolean z10 = this.y;
                if (!z10) {
                    d26.N(obj);
                    this.y = true;
                    return m45.l((m45) obj5, (n45) obj4, this) == obj3 ? obj3 : obj2;
                }
                if (z10) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 12:
                o1d o1dVar = (o1d) obj4;
                boolean z11 = this.y;
                if (!z11) {
                    d26.N(obj);
                    sg5 sg5Var = (sg5) obj5;
                    Object obj6 = o1dVar.q;
                    if (obj6 == aka.a) {
                        obj6 = null;
                    }
                    this.y = true;
                    if (sg5Var.m(obj6, this) == obj3) {
                        return obj3;
                    }
                } else {
                    if (!z11) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                o1dVar.q = null;
                return obj2;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                boolean z12 = this.y;
                if (z12) {
                    if (z12) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                wu4 wu4Var = ((ep8) obj5).l;
                String str = ((cte) obj4).a;
                this.y = true;
                Object objM0 = leg.M0(this, new n90(str, ja3Var, (byte) 20), wu4Var.a, true, false);
                return objM0 == obj3 ? obj3 : objM0;
            case 14:
                boolean z13 = this.y;
                if (!z13) {
                    d26.N(obj);
                    p09 p09Var = (p09) obj5;
                    w1j w1jVar = p09Var.h;
                    ArrayList arrayList = (ArrayList) obj4;
                    ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj7 = arrayList.get(i3);
                        i3++;
                        p09Var.b.getClass();
                        arrayList2.add(tz8.d((sz8) obj7));
                    }
                    this.y = true;
                    objZ = w1jVar.z(arrayList2, this);
                    if (objZ == obj3) {
                        return obj3;
                    }
                } else {
                    if (!z13) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objZ = obj;
                }
                Iterable iterable = (Iterable) objZ;
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        if (((Number) it.next()).longValue() != -1 && (i = i + 1) < 0) {
                            bn1.a0();
                            throw null;
                        }
                    }
                }
                return new Integer(i);
            case 15:
                boolean z14 = this.y;
                if (!z14) {
                    d26.N(obj);
                    this.y = true;
                    return mv9.w((mv9) obj5, (ArrayList) obj4, this) == obj3 ? obj3 : obj2;
                }
                if (z14) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 16:
                boolean z15 = this.y;
                if (!z15) {
                    d26.N(obj);
                    this.y = true;
                    return aea.j((aea) obj5, (ArrayList) obj4, this) == obj3 ? obj3 : obj2;
                }
                if (z15) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 17:
                kfa kfaVar = (kfa) obj5;
                boolean z16 = this.y;
                if (z16) {
                    if (!z16) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objJ = obj;
                    return (cte) objJ;
                }
                d26.N(obj);
                w73 w73Var = (w73) ((Map) kfaVar.m.getValue()).get(kfaVar.a);
                if (w73Var != null) {
                    this.y = true;
                    objJ = w73.j(w73Var, (String) obj4, false, this, 6);
                    if (objJ == obj3) {
                        return obj3;
                    }
                    return (cte) objJ;
                }
                return null;
            case 18:
                boolean z17 = this.y;
                if (!z17) {
                    d26.N(obj);
                    this.y = true;
                    return jbb.b((jbb) obj5, (jgb) obj4, this) == obj3 ? obj3 : obj2;
                }
                if (z17) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 19:
                lxc lxcVar = (lxc) obj5;
                boolean z18 = this.y;
                if (z18) {
                    if (!z18) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objJ2 = obj;
                    return (cte) objJ2;
                }
                d26.N(obj);
                w73 w73Var2 = (w73) ((Map) lxcVar.s.getValue()).get(lxcVar.a);
                if (w73Var2 != null) {
                    this.y = true;
                    objJ2 = w73.j(w73Var2, (String) obj4, false, this, 6);
                    if (objJ2 == obj3) {
                        return obj3;
                    }
                    return (cte) objJ2;
                }
                return null;
            case 20:
                boolean z19 = this.y;
                if (z19) {
                    if (z19) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rud rudVar = (rud) obj5;
                this.y = true;
                rudVar.getClass();
                return rud.n(rudVar, (ArrayList) obj4, this) == obj3 ? obj3 : obj2;
            case 21:
                boolean z20 = this.y;
                if (z20) {
                    if (!z20) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objU = obj;
                    return (Bitmap) objU;
                }
                d26.N(obj);
                j56 j56Var = (j56) bjb.g(((ome) ((tme) obj4).j.q.getValue()).d, (Map) obj5);
                if (j56Var != null) {
                    this.y = true;
                    objU = q6e.u(j56Var, this);
                    if (objU == obj3) {
                        return obj3;
                    }
                    return (Bitmap) objU;
                }
                return null;
            case 22:
                boolean z21 = this.y;
                if (!z21) {
                    d26.N(obj);
                    this.y = true;
                    return ate.G((ate) obj5, (List) obj4, this) == obj3 ? obj3 : obj2;
                }
                if (z21) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 23:
                boolean z22 = this.y;
                if (!z22) {
                    d26.N(obj);
                    this.y = true;
                    Object objA3 = ((x8f) obj5).a.a((String) obj4, this);
                    return objA3 == obj3 ? obj3 : objA3;
                }
                if (z22) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 24:
                boolean z23 = this.y;
                if (z23) {
                    if (z23) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                vdj vdjVar = ((oej) obj5).q;
                this.y = true;
                bm2 bm2Var = vdjVar.a;
                Object objE = bm2Var.e(qo6.c, "sync/comments", new pdi((tdj) obj4, (byte) 9), new qcj(bm2Var, (byte) 17), this);
                return objE == obj3 ? obj3 : objE;
            case 25:
                boolean z24 = this.y;
                if (z24) {
                    if (z24) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                pti ptiVarS = ((oej) obj5).v.S();
                long j = ((yth) obj4).a;
                this.y = true;
                Object objM1 = leg.M0(this, new w41(j, ja3Var, (byte) 19), ptiVarS.a, false, true);
                if (objM1 != obj3) {
                    objM1 = obj2;
                }
                return objM1 == obj3 ? obj3 : obj2;
            default:
                boolean z25 = this.y;
                if (!z25) {
                    d26.N(obj);
                    this.y = true;
                    Set set = mlj.o;
                    return ((mlj) obj5).g((ArrayList) obj4, this) == obj3 ? obj3 : obj2;
                }
                if (z25) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c8(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(1, ja3Var);
        this.w = b;
        this.x = obj;
        this.z = obj2;
    }
}
