package defpackage;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.DocumentsContract;
import android.util.Log;
import android.view.View;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d2 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ d2(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        w86 w86Var;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                f2 f2Var = (f2) obj2;
                wa7 wa7Var = (wa7) obj;
                wa7Var.getClass();
                f2Var.M(wa7Var, (String) ql2.S0(f2Var.a));
                return woiVar;
            case 1:
                ha0 ha0Var = (ha0) obj;
                ha0Var.getClass();
                return new ComponentName((Context) obj2, "com.cinopsys.movieshows.AppIcon".concat(ql2.R0(xcg.l1(ha0Var.a, new char[]{'_'}, 6), "", null, null, new n3((byte) 4), 30)));
            case 2:
                return Boolean.valueOf(e77.i(((v5a) obj).b, ((v5a) obj2).b));
            case 3:
                zg1 zg1Var = (zg1) obj2;
                ujc ujcVar = (ujc) obj;
                if (ujcVar == null) {
                    zg1Var.a();
                } else {
                    zg1Var.b.j(ujcVar);
                }
                return woiVar;
            case 4:
                em1 em1Var = (em1) obj2;
                dh7 dh7Var = (dh7) obj;
                dh7Var.getClass();
                b1d b1dVarE = i53.e(dh7Var, true);
                em1Var.c = b1dVarE.b;
                em1Var.d = b1dVarE.d;
                return woiVar;
            case 5:
                zs1 zs1Var = (zs1) obj2;
                Throwable th = (Throwable) obj;
                if (th != null) {
                    zs1Var.a(th);
                }
                return woiVar;
            case 6:
                uhi uhiVar = (uhi) obj;
                uhiVar.getClass();
                ((i4b) uhiVar).t1((l8e) obj2);
                return Boolean.FALSE;
            case 7:
                sh9 sh9Var = (sh9) obj;
                sh9Var.getClass();
                ((c4a) obj2).l(sh9Var);
                return woiVar;
            case 8:
                cj2.a((StringBuilder) obj2, ((Byte) obj).byteValue());
                return woiVar;
            case 9:
                p0j p0jVar = (p0j) obj2;
                scb scbVar = (scb) obj;
                zk4 zk4Var = el6.a;
                scbVar.getClass();
                View view = ((q0j) e9e.z(scbVar, zk4Var)).a;
                while (view != null) {
                    Object tag = view.getTag(p0jVar.n());
                    if (tag != null) {
                        return tag;
                    }
                    Object objC = e77.C(view);
                    view = objC instanceof View ? (View) objC : null;
                }
                return null;
            case 10:
                return Boolean.valueOf(!e77.i(obj, obj2));
            case 11:
                Activity activity = (Activity) obj2;
                WeakReference weakReference = (WeakReference) obj;
                weakReference.getClass();
                return Boolean.valueOf(weakReference.get() == null || e77.i(weakReference.get(), activity));
            case 12:
                String str = (String) obj;
                str.getClass();
                return (mi3) ((ui3) obj2).b.get(str);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                mp3 mp3Var = (mp3) obj2;
                cvg cvgVar = mp3Var.j;
                Throwable th2 = (Throwable) obj;
                if (th2 != null) {
                    mp3Var.h.G(new gd5(th2));
                }
                if (cvgVar.a()) {
                    ((ib5) cvgVar.getValue()).close();
                }
                return woiVar;
            case 14:
                ((w97) obj2).s0();
                return woiVar;
            case 15:
                ((IOException) obj).getClass();
                TimeZone timeZone = ohk.a;
                ((kc4) obj2).C = true;
                return woiVar;
            case 16:
                ((lc4) obj2).D = true;
                return woiVar;
            case 17:
                rc3 rc3Var = (rc3) obj;
                rc3Var.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", rc3Var);
                return new hae(((iae) obj2).q.a(null), null, null);
            case 18:
                qki qkiVar = (qki) obj;
                return ((hn5) obj2).a(new qki(null, qkiVar.b, qkiVar.c, qkiVar.d)).getValue();
            case 19:
                ((qy5) obj2).d.b();
                return woiVar;
            case 20:
                h16 h16Var = (h16) obj2;
                obj.getClass();
                p4g p4gVar = h16Var.b0;
                if ((p4gVar == null || !p4gVar.c()) && (w86Var = h16Var.u) != null) {
                    h16Var.b0 = i53.A(w86Var.a.h1(), null, null, new p12((Object) h16Var, (Object) w86Var, h16Var.a0, (ja3) null, (byte) 7), 3);
                }
                return woiVar;
            case 21:
                rp1 rp1Var = (rp1) obj2;
                if (v26.b.compareAndSet(false, true)) {
                    rp1Var.j(woiVar);
                }
                return woiVar;
            case 22:
                c46 c46Var = (c46) obj2;
                Uri uri = (Uri) obj;
                uri.getClass();
                try {
                    DocumentsContract.deleteDocument(c46Var.b.getContentResolver(), uri);
                    break;
                } catch (Throwable unused) {
                }
                return woiVar;
            case 23:
                ph4 ph4Var = (ph4) obj;
                my1 my1VarH = ph4Var.E0().H();
                ut5 ut5Var = ((m56) obj2).v;
                if (ut5Var != null) {
                    ut5Var.p(my1VarH, (j56) ph4Var.E0().u);
                }
                return woiVar;
            case 24:
                a66 a66Var = (a66) obj2;
                iwi iwiVar = (iwi) obj;
                a66Var.g(iwiVar);
                gt5 gt5Var = a66Var.i;
                if (gt5Var != null) {
                    gt5Var.j(iwiVar);
                }
                return woiVar;
            case 25:
                x96 x96Var = (x96) obj2;
                ((Long) obj).getClass();
                boolean z = x96Var.N;
                boolean z2 = x96Var.O;
                x96Var.N = false;
                x96Var.O = false;
                s76 s76Var = x96Var.G;
                s76Var.getClass();
                Iterator it = s76Var.l.iterator();
                while (true) {
                    z5g z5gVar = (z5g) it;
                    if (!z5gVar.hasNext()) {
                        return woiVar;
                    }
                    voa voaVar = (voa) z5gVar.next();
                    boolean z3 = z2 && (!e77.i(s76Var.k, voaVar.a.t.x0) || Build.VERSION.SDK_INT == 31);
                    if (z || z3) {
                        voaVar.b.j(Boolean.valueOf(z3));
                    }
                }
                break;
            case 26:
                b4b b4bVar = (b4b) obj2;
                u4h u4hVar = (u4h) obj;
                u4hVar.getClass();
                boolean zF = u4hVar.f();
                boolean zD = u4hVar.d();
                float fH = b4bVar.h();
                if (zF && !zD && fH > 0.7f) {
                    b4bVar.i(b4bVar.h() - 0.05f);
                }
                return woiVar;
            case 27:
                yj2 yj2Var = (yj2) obj2;
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                float fC = yj2Var.c();
                float fW = tl8.w(1.0f, 0.88f, yj2Var.c());
                xcdVar.c(1.0f - fC);
                xcdVar.o(fW);
                xcdVar.p(fW);
                xcdVar.v(yfi.a(0.0f, xcdVar.E));
                return woiVar;
            case 28:
                lna lnaVar = (lna) obj2;
                Throwable th3 = (Throwable) obj;
                if (sn6.u.decrementAndGet(lnaVar) <= 0) {
                    if (th3 == null) {
                        lnaVar.close();
                    } else {
                        CancellationException cancellationExceptionB = th3 instanceof CancellationException ? (CancellationException) th3 : null;
                        if (cancellationExceptionB == null) {
                            cancellationExceptionB = v76.b("Client scope is canceled", th3);
                        }
                        bv3.j(lnaVar, cancellationExceptionB);
                    }
                }
                return woiVar;
            default:
                wn6 wn6Var = (wn6) obj2;
                jn6 jn6Var = (jn6) obj;
                jn6Var.getClass();
                j23 j23Var = (j23) jn6Var.z.a(xn6.a, new my5((byte) 17));
                Object obj3 = jn6Var.B.b.get(wn6Var.getKey());
                obj3.getClass();
                Object objF = wn6Var.f((gt5) obj3);
                wn6Var.d(objF, jn6Var);
                j23Var.e(wn6Var.getKey(), objF);
                return woiVar;
        }
    }
}
