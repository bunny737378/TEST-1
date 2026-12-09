package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.work.CoroutineWorker;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class x40 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x40(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Throwable {
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((x40) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((x40) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((x40) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((x40) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                ((x40) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return jc3Var;
            case 5:
                return ((x40) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                return ((x40) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((x40) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((x40) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 9:
                ((x40) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return jc3Var;
            case 10:
                return ((x40) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 11:
                return ((x40) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 12:
                return ((x40) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((x40) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 14:
                return ((x40) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 15:
                return ((x40) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 16:
                return ((x40) v((ja3) obj2, (pfi) obj)).x(woiVar);
            case 17:
                return ((x40) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 18:
                return ((x40) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 19:
                return ((x40) v((ja3) obj2, Integer.valueOf(((Number) obj).intValue()))).x(woiVar);
            case 20:
                return ((x40) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 21:
                return ((x40) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                x40 x40Var = new x40((Context) this.y, (ja3) obj2, (byte) 22);
                x40Var.x = zBooleanValue;
                x40Var.x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.y;
        switch (b) {
            case 0:
                return new x40((z40) obj2, ja3Var, (byte) 0);
            case 1:
                return new x40((ew0) obj2, ja3Var, (byte) 1);
            case 2:
                return new x40((f41) obj2, ja3Var, (byte) 2);
            case 3:
                return new x40((CoroutineWorker) obj2, ja3Var, (byte) 3);
            case 4:
                return new x40((ce5) obj2, ja3Var, (byte) 4);
            case 5:
                return new x40((rg5) obj2, ja3Var, (byte) 5);
            case 6:
                return new x40((x96) obj2, ja3Var, (byte) 6);
            case 7:
                return new x40((us6) obj2, ja3Var, (byte) 7);
            case 8:
                return new x40((y87) obj2, ja3Var, (byte) 8);
            case 9:
                return new x40((qi8) obj2, ja3Var, (byte) 9);
            case 10:
                return new x40((m7a) obj2, ja3Var, (byte) 10);
            case 11:
                return new x40((bja) obj2, ja3Var, (byte) 11);
            case 12:
                return new x40((lna) obj2, ja3Var, (byte) 12);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new x40((thc) obj2, ja3Var, (byte) 13);
            case 14:
                return new x40((k3d) obj2, ja3Var, (byte) 14);
            case 15:
                return new x40((hdd) obj2, ja3Var, (byte) 15);
            case 16:
                return new x40((gt5) obj2, ja3Var, (byte) 16);
            case 17:
                return new x40((sv2) obj2, ja3Var, (byte) 17);
            case 18:
                return new x40((vpe) obj2, ja3Var, (byte) 18);
            case 19:
                return new x40((f7i) obj2, ja3Var, (byte) 19);
            case 20:
                return new x40((dji) obj2, ja3Var, (byte) 20);
            case 21:
                return new x40((eji) obj2, ja3Var, (byte) 21);
            default:
                x40 x40Var = new x40((Context) obj2, ja3Var, (byte) 22);
                x40Var.x = ((Boolean) obj).booleanValue();
                return x40Var;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        byte b = this.w;
        byte b2 = 7;
        byte b3 = 10;
        Object obj2 = woi.a;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        Object obj3 = this.y;
        byte b4 = 1;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.x = true;
                    return ((z40) obj3).a(this) == jc3Var ? jc3Var : obj2;
                }
                if (z) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                nsg nsgVar = ((ew0) obj3).a.f;
                this.x = true;
                Object objV = bf3.v(nsgVar, this);
                return objV == jc3Var ? jc3Var : objV;
            case 2:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    return ((f41) obj3).a(this) == jc3Var ? jc3Var : obj2;
                }
                if (z3) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    this.x = true;
                    Object objC = ((CoroutineWorker) obj3).c(this);
                    return objC == jc3Var ? jc3Var : objC;
                }
                if (z4) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        throw lra.f(obj);
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ce5 ce5Var = (ce5) obj3;
                oyc oycVar = ce5Var.f.m;
                uo3 uo3Var = new uo3(ce5Var, b4);
                this.x = true;
                oycVar.q.a(uo3Var, this);
                return jc3Var;
            case 5:
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    this.x = true;
                    return ual.t((rg5) obj3, this) == jc3Var ? jc3Var : obj2;
                }
                if (z6) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                boolean z7 = this.x;
                if (z7) {
                    if (z7) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                d2 d2Var = new d2((x96) obj3, (byte) 25);
                this.x = true;
                yb3 yb3Var = this.t;
                yb3Var.getClass();
                return rn3.B(yb3Var).K(this, d2Var) == jc3Var ? jc3Var : obj2;
            case 7:
                boolean z8 = this.x;
                try {
                    if (!z8) {
                        d26.N(obj);
                        os6 os6Var = ((us6) obj3).a;
                        this.x = true;
                        if (os6Var.a(this) == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z8) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    leg.g0("IconPurchasesReadListener", "Failed to reconcile the app icon", e2);
                    return obj2;
                }
            case 8:
                boolean z9 = this.x;
                if (!z9) {
                    d26.N(obj);
                    this.x = true;
                    return ((y87) obj3).a(this) == jc3Var ? jc3Var : obj2;
                }
                if (z9) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                boolean z10 = this.x;
                if (z10) {
                    if (z10) {
                        throw lra.f(obj);
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                qi8 qi8Var = (qi8) obj3;
                oyc oycVar2 = qi8Var.b.c;
                uo3 uo3Var2 = new uo3(qi8Var, b2);
                this.x = true;
                oycVar2.q.a(uo3Var2, this);
                return jc3Var;
            case 10:
                m7a m7aVar = (m7a) obj3;
                boolean z11 = this.x;
                if (z11) {
                    if (z11) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ba0 ba0VarW = e77.W(new wc2(m7aVar, (byte) 14));
                uo3 uo3Var3 = new uo3(m7aVar, (byte) 9);
                this.x = true;
                return ba0VarW.a(uo3Var3, this) == jc3Var ? jc3Var : obj2;
            case 11:
                bja bjaVar = (bja) obj3;
                boolean z12 = this.x;
                if (z12) {
                    if (z12) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rg5 rg5VarP = qt.p(new ba0(bjaVar.c.b, b3), 2000L);
                uo3 uo3Var4 = new uo3(bjaVar, b3);
                this.x = true;
                return rg5VarP.a(uo3Var4, this) == jc3Var ? jc3Var : obj2;
            case 12:
                lna lnaVar = (lna) obj3;
                Map map = lnaVar.A;
                boolean z13 = this.x;
                try {
                    if (!z13) {
                        d26.N(obj);
                        u97 u97VarX = ick.X(lnaVar.y);
                        this.x = true;
                        if (u97VarX.v(this) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z13) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    Iterator it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        hna hnaVar = (hna) ((Map.Entry) it.next()).getValue();
                        hnaVar.D.o();
                        hnaVar.a.a().shutdown();
                    }
                    return obj2;
                } catch (Throwable th) {
                    Iterator it2 = map.entrySet().iterator();
                    while (it2.hasNext()) {
                        hna hnaVar2 = (hna) ((Map.Entry) it2.next()).getValue();
                        hnaVar2.D.o();
                        hnaVar2.a.a().shutdown();
                    }
                    throw th;
                }
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                boolean z14 = this.x;
                if (z14) {
                    if (z14) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                thc thcVar = (thc) obj3;
                whc whcVar = thcVar.L;
                float f = thcVar.I ? 1.0f : 0.0f;
                this.x = true;
                Object objF = whcVar.a.f(this, new Float(f));
                if (objF != jc3Var) {
                    objF = obj2;
                }
                return objF == jc3Var ? jc3Var : obj2;
            case 14:
                boolean z15 = this.x;
                if (!z15) {
                    d26.N(obj);
                    this.x = true;
                    ((k3d) obj3).d(this);
                    return jc3Var;
                }
                if (z15) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 15:
                boolean z16 = this.x;
                if (!z16) {
                    d26.N(obj);
                    this.x = true;
                    List list = hdd.l;
                    return ((hdd) obj3).f(this) == jc3Var ? jc3Var : obj2;
                }
                if (z16) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 16:
                boolean z17 = this.x;
                if (!z17) {
                    d26.N(obj);
                    this.x = true;
                    Object objJ = ((gt5) obj3).j(this);
                    return objJ == jc3Var ? jc3Var : objJ;
                }
                if (z17) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 17:
                boolean z18 = this.x;
                if (!z18) {
                    d26.N(obj);
                    this.x = true;
                    Object objC2 = ((sv2) obj3).C(this);
                    return objC2 == jc3Var ? jc3Var : objC2;
                }
                if (z18) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 18:
                vpe vpeVar = (vpe) obj3;
                boolean z19 = this.x;
                if (z19) {
                    if (z19) {
                        d26.N(obj);
                        return obj2;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ih5 ih5Var = new ih5(vpeVar.e.b(), new wi(vpeVar, ja3Var, b3), b4);
                uo3 uo3Var5 = new uo3(vpeVar, (byte) 11);
                this.x = true;
                return ih5Var.a(uo3Var5, this) == jc3Var ? jc3Var : obj2;
            case 19:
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
                ydi ydiVar = ((f7i) obj3).b;
                this.x = true;
                bm2 bm2Var = ydiVar.a;
                Object objE = bm2Var.e(qo6.b, "users/{id}/smart-lists", new n4i((byte) 5), new u9i(bm2Var, b2), this);
                return objE == jc3Var ? jc3Var : objE;
            case 20:
                boolean z21 = this.x;
                if (!z21) {
                    d26.N(obj);
                    this.x = true;
                    return ((dji) obj3).f(this) == jc3Var ? jc3Var : obj2;
                }
                if (z21) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 21:
                boolean z22 = this.x;
                if (!z22) {
                    d26.N(obj);
                    this.x = true;
                    return ((eji) obj3).j(this) == jc3Var ? jc3Var : obj2;
                }
                if (z22) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                d26.N(obj);
                boolean z23 = this.x;
                Context context = (Context) obj3;
                String str = f1b.a;
                PackageManager packageManager = context.getPackageManager();
                packageManager.getClass();
                f1b.a(packageManager, new ComponentName(context, (Class<?>) RescheduleReceiver.class), z23, d1b.z);
                return obj2;
        }
    }
}
