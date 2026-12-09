package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import com.cinopsys.movieshows.R;
import com.cinopsys.movieshows.data.worker.BackgroundSyncWorker;
import com.cinopsys.movieshows.data.worker.SyncWorker;
import com.cinopsys.movieshows.notification.CheckInCancelReceiver;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class c0 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public boolean x;
    public Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(boolean z, ck5 ck5Var, e1g e1gVar, et5 et5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 23;
        this.x = z;
        this.y = ck5Var;
        this.z = e1gVar;
        this.A = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((c0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((c0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((c0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((c0) v((ja3) obj2, (qw3) obj)).x(woiVar);
            case 4:
                return ((c0) v((ja3) obj2, (k3b) obj)).x(woiVar);
            case 5:
                return ((c0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                return ((c0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((c0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((c0) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 9:
                return ((c0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 10:
                return ((c0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 11:
                return ((c0) v((ja3) obj2, (ea0) obj)).x(woiVar);
            case 12:
                return ((c0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((c0) v((ja3) obj2, (sg5) obj)).x(woiVar);
            case 14:
                return ((c0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 15:
                return ((c0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 16:
                return ((c0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 17:
                return ((c0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 18:
                return ((c0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 19:
                return ((c0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 20:
                return ((c0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 21:
                return ((c0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 22:
                return ((c0) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 23:
                ((c0) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 24:
                return ((c0) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 25:
                return ((c0) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 26:
                return ((c0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 27:
                return ((c0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 28:
                return ((c0) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((c0) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.z;
        Object obj3 = this.A;
        switch (b) {
            case 0:
                return new c0(this.y, obj2, obj3, ja3Var, (byte) 0);
            case 1:
                return new c0(this.y, this.z, obj3, ja3Var, (byte) 1);
            case 2:
                c0 c0Var = new c0((byte) 2, ja3Var, (et5) obj2, (ut5) obj3);
                c0Var.y = obj;
                return c0Var;
            case 3:
                c0 c0Var2 = new c0((byte) 3, ja3Var, (vt5) obj2, (jr) obj3);
                c0Var2.y = obj;
                return c0Var2;
            case 4:
                c0 c0Var3 = new c0((byte) 4, ja3Var, (wt5) obj2, (jr) obj3);
                c0Var3.y = obj;
                return c0Var3;
            case 5:
                return new c0(this.y, this.z, obj3, ja3Var, (byte) 5);
            case 6:
                return new c0(this.y, obj2, obj3, ja3Var, (byte) 6);
            case 7:
                return new c0(this.y, obj2, obj3, ja3Var, (byte) 7);
            case 8:
                c0 c0Var4 = new c0((byte) 8, ja3Var, (vs0) obj2, (ArrayList) obj3);
                c0Var4.y = obj;
                return c0Var4;
            case 9:
                return new c0(this.y, obj2, obj3, ja3Var, (byte) 9);
            case 10:
                return new c0(this.y, obj2, obj3, ja3Var, (byte) 10);
            case 11:
                c0 c0Var5 = new c0((byte) 11, ja3Var, (BackgroundSyncWorker) obj2, (wv0) obj3);
                c0Var5.y = obj;
                return c0Var5;
            case 12:
                return new c0(this.y, obj2, obj3, ja3Var, (byte) 12);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                c0 c0Var6 = new c0((byte) 13, ja3Var, (qb1) obj2, (m81) obj3);
                c0Var6.y = obj;
                return c0Var6;
            case 14:
                return new c0(this.y, obj2, obj3, ja3Var, (byte) 14);
            case 15:
                return new c0(this.y, obj2, obj3, ja3Var, (byte) 15);
            case 16:
                return new c0(this.y, obj2, obj3, ja3Var, (byte) 16);
            case 17:
                return new c0(this.y, obj2, obj3, ja3Var, (byte) 17);
            case 18:
                return new c0(this.y, obj2, obj3, ja3Var, (byte) 18);
            case 19:
                return new c0(this.y, obj2, obj3, ja3Var, (byte) 19);
            case 20:
                return new c0((byte) 20, ja3Var, (String) obj2, (r92) obj3);
            case 21:
                c0 c0Var7 = new c0((byte) 21, ja3Var, (List) obj2, (ut5) obj3);
                c0Var7.y = obj;
                return c0Var7;
            case 22:
                c0 c0Var8 = new c0((byte) 22, ja3Var, (ok2) obj2, (pk2) obj3);
                c0Var8.y = obj;
                return c0Var8;
            case 23:
                return new c0(this.x, (ck5) this.y, (e1g) obj2, (et5) obj3, ja3Var);
            case 24:
                c0 c0Var9 = new c0((byte) 24, ja3Var, (jq2) obj2, (kq2) obj3);
                c0Var9.y = obj;
                return c0Var9;
            case 25:
                c0 c0Var10 = new c0((byte) 25, ja3Var, (jq2) obj2, (ArrayList) obj3);
                c0Var10.y = obj;
                return c0Var10;
            case 26:
                return new c0(this.y, obj2, obj3, ja3Var, (byte) 26);
            case 27:
                return new c0(this.y, obj2, obj3, ja3Var, (byte) 27);
            case 28:
                c0 c0Var11 = new c0((byte) 28, ja3Var, (w73) obj2, (String) obj3);
                c0Var11.y = obj;
                return c0Var11;
            default:
                return new c0(this.y, obj2, obj3, ja3Var, (byte) 29);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int i;
        Object objB;
        String str;
        Object objT;
        Integer num;
        Object objT2;
        Integer num2;
        byte b = this.w;
        int i2 = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        Object obj2 = this.z;
        Object obj3 = this.A;
        byte b2 = 1;
        ?? G = 0;
        G = 0;
        switch (b) {
            case 0:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    this.x = true;
                    if (((c3a) this.y).b((nqb) obj2, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                md4 md4Var = (md4) obj3;
                if (md4Var == null) {
                    return woiVar;
                }
                md4Var.a();
                return woiVar;
            case 1:
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    ut5 ut5Var = (ut5) this.y;
                    this.x = true;
                    if (ut5Var.p(obj2, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z5) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                bv3.j((hc3) obj3, new mq());
                return woiVar;
            case 2:
                hc3 hc3Var = (hc3) this.y;
                boolean z6 = this.x;
                if (z6) {
                    if (z6) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                o1d o1dVar = new o1d();
                ba0 ba0VarW = e77.W((et5) obj2);
                xq xqVar = new xq(o1dVar, hc3Var, (ut5) obj3, z ? 1 : 0);
                this.y = null;
                this.x = true;
                return ba0VarW.a(xqVar, this) == jc3Var ? jc3Var : woiVar;
            case 3:
                qw3 qw3Var = (qw3) this.y;
                boolean z7 = this.x;
                if (z7) {
                    if (z7) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ir irVar = ((jr) obj3).n;
                this.y = null;
                this.x = true;
                return ((vt5) obj2).g(irVar, qw3Var, this) == jc3Var ? jc3Var : woiVar;
            case 4:
                k3b k3bVar = (k3b) this.y;
                boolean z8 = this.x;
                if (z8) {
                    if (z8) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                qw3 qw3Var2 = (qw3) k3bVar.q;
                Object obj4 = k3bVar.t;
                ir irVar2 = ((jr) obj3).n;
                this.y = null;
                this.x = true;
                return ((wt5) obj2).n(irVar2, qw3Var2, obj4, this) == jc3Var ? jc3Var : woiVar;
            case 5:
                zz zzVar = (zz) this.y;
                boolean z9 = this.x;
                if (!z9) {
                    d26.N(obj);
                    this.x = true;
                    if (yz.a(zzVar.u, this.z, (b30) obj3, null, null, this, 12) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z9) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                gt5 gt5Var = zzVar.q;
                if (gt5Var == null) {
                    return woiVar;
                }
                gt5Var.j(zzVar.u.d());
                return woiVar;
            case 6:
                boolean z10 = this.x;
                if (!z10) {
                    d26.N(obj);
                    this.x = true;
                    ((p4) this.y).s((Context) obj2, (hc0) obj3, this);
                    return jc3Var;
                }
                if (z10) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 7:
                boolean z11 = this.x;
                if (!z11) {
                    d26.N(obj);
                    cyf cyfVar = (cyf) this.y;
                    Resources resources = (Resources) obj2;
                    int iOrdinal = ((fg0) ((gg0) obj3)).a.ordinal();
                    if (iOrdinal == 0) {
                        i = R.string.custom_image_gallery_failed;
                    } else if (iOrdinal == 1) {
                        i = R.string.custom_image_save_failed;
                    } else {
                        qp3.c();
                    }
                    String string = resources.getString(i);
                    string.getClass();
                    this.x = true;
                    return cyf.b(cyfVar, string, null, null, this, 14) == jc3Var ? jc3Var : woiVar;
                }
                if (z11) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 8:
                bjd bjdVar = (bjd) this.y;
                boolean z12 = this.x;
                if (z12) {
                    if (z12) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((vs0) obj2).b.U(bjdVar, (ArrayList) obj3);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 9:
                boolean z13 = this.x;
                if (z13) {
                    if (z13) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                t32 t32Var = ((x01) this.y).l;
                ly0 ly0Var = new ly0((Context) obj2, (et5) obj3, b2);
                this.x = true;
                return t32Var.a(ly0Var, this) == jc3Var ? jc3Var : woiVar;
            case 10:
                e4a e4aVar = (e4a) obj2;
                boolean z14 = this.x;
                if (!z14) {
                    d26.N(obj);
                    this.x = true;
                    if (bf3.p(400L, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z14) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                if (e77.i((String) e4aVar.getValue(), (String) ((e4a) obj3).getValue())) {
                    return woiVar;
                }
                ((tme) this.y).j((String) e4aVar.getValue());
                return woiVar;
            case 11:
                ea0 ea0Var = (ea0) this.y;
                boolean z15 = this.x;
                if (!z15) {
                    d26.N(obj);
                    if (((BackgroundSyncWorker) obj2).g.m.q.getValue() == ((wv0) obj3)) {
                        return new z21("became active");
                    }
                    e31 e31Var = (e31) ea0Var.I1.getValue();
                    this.y = null;
                    this.x = true;
                    objB = e31Var.b(this);
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z15) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objB = obj;
                }
                return (a31) objB;
            case 12:
                boolean z16 = this.x;
                if (!z16) {
                    d26.N(obj);
                    yj yjVar = new yj(((p41) this.y).c, b2);
                    this.x = true;
                    if (bf3.v(yjVar, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z16) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                ((AtomicBoolean) obj2).set(true);
                ((az3) obj3).l(null);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                m81 m81Var = (m81) obj3;
                sg5 sg5Var = (sg5) this.y;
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
                qb1 qb1Var = (qb1) obj2;
                s6 s6Var = qb1Var.a;
                o1d o1dVar2 = new o1d();
                o1dVar2.q = mp4.q;
                rg5 rg5VarA0 = leg.a0(di5.b(leg.a0(new k81(m81Var.a.h, qb1Var, s6Var, z2 ? 1 : 0)), new h81(o1dVar2, new o1d(), m81Var, s6Var, null)));
                this.y = null;
                this.x = true;
                return ual.y(sg5Var, rg5VarA0, this) == jc3Var ? jc3Var : woiVar;
            case 14:
                gk5 gk5Var = (gk5) this.y;
                lqh lqhVar = (lqh) obj3;
                e4a e4aVar2 = (e4a) obj2;
                boolean z18 = this.x;
                if (!z18) {
                    d26.N(obj);
                    if (gk5Var.a()) {
                        e4aVar2.setValue(Boolean.TRUE);
                        this.x = true;
                        if (lqhVar.c(k4a.u, this) == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else {
                    if (!z18) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                if (!((Boolean) e4aVar2.getValue()).booleanValue() || !lqhVar.b() || gk5Var.a()) {
                    return woiVar;
                }
                e4aVar2.setValue(Boolean.FALSE);
                lqhVar.a();
                return woiVar;
            case 15:
                boolean z19 = this.x;
                if (z19) {
                    if (z19) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yz yzVar = (yz) this.y;
                b1d b1dVar = (b1d) obj2;
                mn1 mn1Var = (mn1) obj3;
                long j = mn1Var.f;
                long j2 = mn1Var.e;
                if ((9223372034707292159L & j2) != 9205357640488583168L && j != 9205357640488583168L) {
                    G = qgl.g(j2, j);
                }
                G.getClass();
                x3g x3gVar = new x3g(1.0f, 400.0f, dtk.C);
                this.x = true;
                return yz.a(yzVar, b1dVar, x3gVar, null, null, this, 12) == jc3Var ? jc3Var : woiVar;
            case 16:
                mo1 mo1Var = (mo1) this.y;
                boolean z20 = this.x;
                if (z20) {
                    if (z20) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                g73 g73Var = mo1Var.G;
                lo1 lo1Var = new lo1(mo1Var, (gca) obj2, (e5) obj3);
                this.x = true;
                return g73Var.t1(lo1Var, this) == jc3Var ? jc3Var : woiVar;
            case 17:
                boolean z21 = this.x;
                if (z21) {
                    if (z21) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                my0 my0Var = new my0(e77.W(new vx1((xqe) this.y, z3 ? 1 : 0)), (e4a) obj2, b2);
                m7 m7Var = new m7((et5) obj3, (byte) 4);
                this.x = true;
                return my0Var.a(m7Var, this) == jc3Var ? jc3Var : woiVar;
            case 18:
                q8e q8eVar = (q8e) obj3;
                boolean z22 = this.x;
                try {
                    if (!z22) {
                        d26.N(obj);
                        this.x = true;
                        if (((rg5) this.y).a((x8e) obj2, this) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z22) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    q8eVar.d();
                    return woiVar;
                } catch (Throwable th) {
                    q8eVar.d();
                    throw th;
                }
            case 19:
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) obj3;
                boolean z23 = this.x;
                try {
                    if (!z23) {
                        d26.N(obj);
                        d82 d82Var = ((CheckInCancelReceiver) this.y).a;
                        if (d82Var == null) {
                            e77.X("checkInRepository");
                            throw null;
                        }
                        this.x = true;
                        if (d82Var.c(this) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z23) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    ef8 ef8Var = SyncWorker.i;
                    Context context = (Context) obj2;
                    context.getClass();
                    uug.f(context, (22 & 2) == 0, (22 & 4) == 0, (22 & 8) == 0, false, (22 & 32) == 0);
                    pendingResult.finish();
                    return woiVar;
                } catch (Throwable th2) {
                    pendingResult.finish();
                    throw th2;
                }
            case 20:
                boolean z24 = this.x;
                if (!z24) {
                    d26.N(obj);
                    str = (String) obj2;
                    this.y = str;
                    this.x = true;
                    g4d g4dVar = ((r92) obj3).b;
                    objT = i53.T(g4dVar.f, new ub2(g4dVar, l4d.CheckpointRules, str, new ci(str, b2), null, (byte) 5), this);
                    if (objT == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z24) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    String str2 = (String) this.y;
                    d26.N(obj);
                    str = str2;
                    objT = obj;
                }
                return new k3b(str, objT);
            case 21:
                hc3 hc3Var2 = (hc3) this.y;
                boolean z25 = this.x;
                if (z25) {
                    if (z25) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                List list = (List) obj2;
                ut5 ut5Var2 = (ut5) obj3;
                ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(i53.c(hc3Var2, null, new wf2(ut5Var2, it.next(), (ja3) null), 3));
                }
                this.y = null;
                this.x = true;
                Object objT3 = jn4.t(arrayList, this);
                return objT3 == jc3Var ? jc3Var : objT3;
            case 22:
                bjd bjdVar2 = (bjd) this.y;
                boolean z26 = this.x;
                if (!z26) {
                    d26.N(obj);
                    this.y = null;
                    this.x = true;
                    return ((ok2) obj2).d.K(bjdVar2, (pk2) obj3, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z26) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 23:
                d26.N(obj);
                if (this.x) {
                    ck5.b((ck5) this.y);
                    e1g e1gVar = (e1g) obj2;
                    if (e1gVar != null) {
                        ((e04) e1gVar).b();
                    }
                    ((et5) obj3).b();
                }
                return woiVar;
            case 24:
                bjd bjdVar3 = (bjd) this.y;
                boolean z27 = this.x;
                if (z27) {
                    if (z27) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((jq2) obj2).b.V(bjdVar3, (kq2) obj3);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 25:
                bjd bjdVar4 = (bjd) this.y;
                boolean z28 = this.x;
                if (z28) {
                    if (z28) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                ((jq2) obj2).b.U(bjdVar4, (ArrayList) obj3);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 26:
                boolean z29 = this.x;
                if (!z29) {
                    d26.N(obj);
                    this.x = true;
                    if (cyf.b((cyf) this.y, (String) obj2, null, null, this, 14) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z29) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                ((gt5) obj3).j(os2.a);
                return woiVar;
            case 27:
                boolean z30 = this.x;
                if (!z30) {
                    d26.N(obj);
                    this.x = true;
                    Serializable serializableH = ((w73) this.y).H((String) obj2, (x73) obj3, this);
                    return serializableH == jc3Var ? jc3Var : serializableH;
                }
                if (z30) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 28:
                hc3 hc3Var3 = (hc3) this.y;
                boolean z31 = this.x;
                ja3 ja3Var = null;
                if (!z31) {
                    d26.N(obj);
                    w73 w73Var = (w73) obj2;
                    String str3 = (String) obj3;
                    ws4 ws4Var = x73.w;
                    ArrayList arrayList2 = new ArrayList(rl2.t0(ws4Var, 10));
                    g2 g2Var = new g2(ws4Var);
                    while (g2Var.hasNext()) {
                        arrayList2.add(i53.c(hc3Var3, null, new c0((Object) w73Var, (Object) str3, g2Var.next(), ja3Var, (byte) 27), 3));
                    }
                    num = null;
                    this.y = null;
                    this.x = true;
                    objT2 = jn4.t(arrayList2, this);
                    if (objT2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z31) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objT2 = obj;
                    num = null;
                }
                List list2 = (List) objT2;
                list2.getClass();
                Iterator it2 = list2.iterator();
                if (it2.hasNext()) {
                    Integer numValueOf = Integer.valueOf(((List) it2.next()).size());
                    while (it2.hasNext()) {
                        Integer numValueOf2 = Integer.valueOf(((List) it2.next()).size());
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                    num2 = numValueOf;
                } else {
                    num2 = num;
                }
                u47 u47VarB0 = zsk.b0(0, num2 != null ? num2.intValue() : 0);
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = u47VarB0.iterator();
                while (true) {
                    t47 t47Var = (t47) it3;
                    if (!t47Var.u) {
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList4 = new ArrayList();
                        int size = arrayList3.size();
                        while (i2 < size) {
                            Object obj5 = arrayList3.get(i2);
                            i2++;
                            qh9 qh9Var = (qh9) obj5;
                            if (hashSet.add(new k3b(qh9Var.a, qh9Var.b))) {
                                arrayList4.add(obj5);
                            }
                        }
                        return arrayList4;
                    }
                    int iNextInt = t47Var.nextInt();
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it4 = list2.iterator();
                    while (it4.hasNext()) {
                        Object objN0 = ql2.N0(iNextInt, (List) it4.next());
                        if (objN0 != null) {
                            arrayList5.add(objN0);
                        }
                    }
                    vl2.x0(arrayList3, arrayList5);
                }
                break;
            default:
                BroadcastReceiver.PendingResult pendingResult2 = (BroadcastReceiver.PendingResult) obj2;
                da3 da3Var = (da3) this.y;
                boolean z32 = this.x;
                try {
                    try {
                        if (!z32) {
                            d26.N(obj);
                            wf2 wf2Var = new wf2((ut5) obj3, (ja3) G, b2);
                            this.x = true;
                            if (bv3.q(this, wf2Var) == jc3Var) {
                                return jc3Var;
                            }
                        } else {
                            if (!z32) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            d26.N(obj);
                        }
                    } catch (Throwable th3) {
                        try {
                            if (!(th3 instanceof CancellationException) || th3.getCause() != null) {
                                s06.k(Log.e("GlanceAppWidget", "BroadcastReceiver execution failed", th3));
                            }
                        } catch (Throwable th4) {
                            bv3.j(da3Var, null);
                            throw th4;
                        }
                    }
                    bv3.j(da3Var, null);
                    try {
                        pendingResult2.finish();
                        return woiVar;
                    } catch (IllegalStateException e) {
                        Log.e("GlanceAppWidget", "Error thrown when trying to finish broadcast", e);
                        return woiVar;
                    }
                } catch (Throwable th5) {
                    try {
                        pendingResult2.finish();
                        throw th5;
                    } catch (IllegalStateException e2) {
                        Log.e("GlanceAppWidget", "Error thrown when trying to finish broadcast", e2);
                        throw th5;
                    }
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(Object obj, Object obj2, Object obj3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = obj2;
    }
}
