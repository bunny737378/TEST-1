package com.cinopsys.movieshows;

import android.app.Application;
import android.app.LocaleManager;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import android.util.Log;
import defpackage.ac2;
import defpackage.ay3;
import defpackage.bb2;
import defpackage.bc2;
import defpackage.bja;
import defpackage.bn1;
import defpackage.bzc;
import defpackage.cb2;
import defpackage.ce5;
import defpackage.cv6;
import defpackage.cvg;
import defpackage.d26;
import defpackage.db2;
import defpackage.ds;
import defpackage.e76;
import defpackage.e77;
import defpackage.ea0;
import defpackage.eb2;
import defpackage.ef8;
import defpackage.eg3;
import defpackage.ew0;
import defpackage.fa0;
import defpackage.ga0;
import defpackage.gck;
import defpackage.gjb;
import defpackage.gna;
import defpackage.gu3;
import defpackage.gx3;
import defpackage.hc3;
import defpackage.hn9;
import defpackage.hna;
import defpackage.hu;
import defpackage.hwa;
import defpackage.i53;
import defpackage.iv6;
import defpackage.ja3;
import defpackage.jc3;
import defpackage.ji8;
import defpackage.k70;
import defpackage.ksi;
import defpackage.l7h;
import defpackage.l98;
import defpackage.la3;
import defpackage.lo4;
import defpackage.m33;
import defpackage.mnh;
import defpackage.msf;
import defpackage.nie;
import defpackage.od5;
import defpackage.ov6;
import defpackage.p37;
import defpackage.p4g;
import defpackage.p9a;
import defpackage.py2;
import defpackage.qe3;
import defpackage.qs7;
import defpackage.qy2;
import defpackage.r1d;
import defpackage.rb2;
import defpackage.re3;
import defpackage.rpf;
import defpackage.rw5;
import defpackage.sb2;
import defpackage.su1;
import defpackage.tt;
import defpackage.ub2;
import defpackage.ul8;
import defpackage.v25;
import defpackage.v70;
import defpackage.v76;
import defpackage.vb2;
import defpackage.vc7;
import defpackage.vi;
import defpackage.w25;
import defpackage.wb2;
import defpackage.woi;
import defpackage.wv0;
import defpackage.x40;
import defpackage.xc4;
import defpackage.xh1;
import defpackage.y00;
import defpackage.ys9;
import defpackage.zd5;
import defpackage.zj7;
import defpackage.zy0;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public class CinopsysApp extends Application implements m33, msf, ga0 {
    public static final /* synthetic */ int J = 0;
    public zj7 A;
    public zj7 B;
    public zj7 C;
    public zj7 D;
    public l7h E;
    public zj7 F;
    public zj7 G;
    public hc3 H;
    public p4g I;
    public final cvg q = new cvg(new bb2(this, 0));
    public rpf t;
    public bja u;
    public ce5 v;
    public zj7 w;
    public zj7 x;
    public zj7 y;
    public ew0 z;

    @Override // defpackage.msf
    public final bzc a(Context context) {
        context.getClass();
        gna gnaVar = new gna();
        gnaVar.c.add(su1.e);
        su1 su1Var = new su1((byte) 6);
        ArrayList arrayList = gnaVar.d;
        arrayList.add(su1Var);
        byte b = 7;
        arrayList.add(new su1(b));
        hna hnaVar = new hna(gnaVar);
        v70 v70Var = new v70(context);
        v70Var.t = iv6.a((iv6) v70Var.t, null, 16367);
        byte b2 = 0;
        v70Var.u = new cvg(new cb2(context, b2));
        w25 w25Var = cv6.a;
        v25 v25Var = (v25) v70Var.x;
        v25Var.a(cv6.d, Double.valueOf(0.2d));
        iv6 iv6VarA = iv6.a((iv6) v70Var.t, null, 16351);
        v70Var.t = iv6VarA;
        v70Var.v = new cvg(new bb2(this, (byte) 1));
        v70Var.t = iv6.a(iv6VarA, null, 16319);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        arrayList2.add(mnh.a);
        arrayList5.add(new tt(new p9a(new qs7(hnaVar, (byte) 10)), r1d.a(ksi.class), b));
        if (Build.VERSION.SDK_INT >= 28) {
            arrayList6.add(new py2(new y00(), b2));
        } else {
            arrayList6.add(new py2(new rw5(), b2));
        }
        v70Var.w = new qy2(i53.P(arrayList2), i53.P(arrayList3), i53.P(arrayList4), i53.P(arrayList5), i53.P(arrayList6));
        v25Var.a(ov6.a, ys9.b);
        return v70Var.j();
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        context.getClass();
        super.attachBaseContext(context);
        try {
            new lo4(context, false).h();
            try {
                File file = new File(context.getFilesDir(), "datastore/cinopsys_prefs.preferences_pb");
                long length = file.length();
                LinkedHashMap linkedHashMap = hwa.a;
                if (hwa.c(file)) {
                    Log.w("CinopsysApp", "Dropped the seed ledger from a " + length + "-byte preferences file");
                }
            } catch (Throwable th) {
                Log.e("CinopsysApp", "Could not trim the preferences file", th);
            }
        } catch (Throwable th2) {
            try {
                qe3 qe3Var = od5.a().a;
                Map map = Collections.EMPTY_MAP;
                ((eg3) qe3Var.o.t).a(new xh1(qe3Var, th2));
            } catch (Throwable unused) {
            }
            throw th2;
        }
    }

    public final hc3 b() {
        hc3 hc3Var = this.H;
        if (hc3Var != null) {
            return hc3Var;
        }
        e77.X("applicationScope");
        throw null;
    }

    public final ew0 c() {
        ew0 ew0Var = this.z;
        if (ew0Var != null) {
            return ew0Var;
        }
        e77.X("backendBinder");
        throw null;
    }

    public final ea0 d() {
        return ((zy0) c().o.getValue()).c;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object e(la3 la3Var) {
        wb2 wb2Var;
        if (la3Var instanceof wb2) {
            wb2Var = (wb2) la3Var;
            int i = wb2Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                wb2Var.x = i - Integer.MIN_VALUE;
            } else {
                wb2Var = new wb2(this, la3Var);
            }
        } else {
            wb2Var = new wb2(this, la3Var);
        }
        wb2 wb2Var2 = wb2Var;
        Object objD = wb2Var2.v;
        int i2 = wb2Var2.x;
        ja3 ja3Var = null;
        try {
            if (i2 == 0) {
                d26.N(objD);
                gck gckVarE = gck.e(this);
                gckVarE.getClass();
                zj7 zj7Var = this.D;
                if (zj7Var == null) {
                    e77.X("mirrorOutbox");
                    throw null;
                }
                hn9 hn9Var = (hn9) zj7Var.getValue();
                gu3 gu3Var = gu3.a;
                long jA = gu3.A();
                vi viVar = new vi(gckVarE, ja3Var, (byte) 2);
                wb2Var2.x = 1;
                objD = hn9Var.d(jA, 259200000L, viVar, wb2Var2);
                jc3 jc3Var = jc3.q;
                if (objD == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objD);
            }
            ((Number) objD).intValue();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Log.w("CinopsysApp", "Could not prune the mirror outbox", e2);
        }
        return woi.a;
    }

    @Override // android.app.Application
    public final void onCreate() {
        Locale locale;
        LocaleList systemLocales;
        super.onCreate();
        fa0 fa0Var = (fa0) this.q.getValue();
        fa0Var.getClass();
        rpf rpfVar = (rpf) fa0Var.K0.getValue();
        rpfVar.getClass();
        this.t = rpfVar;
        bja bjaVar = (bja) fa0Var.J3.getValue();
        bjaVar.getClass();
        this.u = bjaVar;
        ce5 ce5Var = (ce5) fa0Var.h3.getValue();
        ce5Var.getClass();
        this.v = ce5Var;
        this.w = ul8.J(fa0Var.l2);
        this.x = ul8.J(fa0Var.e0);
        this.y = ul8.J(fa0Var.r);
        ew0 ew0Var = (ew0) fa0Var.W0.getValue();
        ew0Var.getClass();
        this.z = ew0Var;
        this.A = ul8.J(fa0Var.J);
        this.B = ul8.J(fa0Var.I3);
        this.C = ul8.J(fa0Var.W2);
        this.D = ul8.J(fa0Var.T1);
        l7h l7hVar = (l7h) fa0Var.Z.getValue();
        l7hVar.getClass();
        this.E = l7hVar;
        this.F = ul8.J(fa0Var.x3);
        this.G = ul8.J(fa0Var.Y);
        hc3 hc3Var = (hc3) fa0Var.b.getValue();
        hc3Var.getClass();
        this.H = hc3Var;
        zy0 zy0Var = (zy0) c().o.getValue();
        ea0 ea0Var = zy0Var.c;
        hc3 hc3VarB = b();
        ay3 ay3Var = xc4.a;
        e76 e76Var = ji8.a;
        ja3 ja3Var = null;
        i53.A(hc3VarB, e76Var.x, null, new db2(this, ja3Var, (byte) 2), 2);
        int i = Build.VERSION.SDK_INT;
        byte b = 3;
        if (i >= 31) {
            i53.A(b(), e76Var.x, null, new db2(this, ja3Var, b), 2);
        }
        gu3 gu3Var = gu3.a;
        byte b2 = 0;
        Locale localeB = k70.c().b(0);
        if (localeB == null) {
            localeB = Locale.getDefault();
        }
        localeB.getClass();
        hu huVar = hu.a;
        hu.b = localeB;
        if (i >= 33) {
            LocaleManager localeManager = (LocaleManager) getSystemService(LocaleManager.class);
            locale = (localeManager == null || (systemLocales = localeManager.getSystemLocales()) == null) ? null : systemLocales.get(0);
        } else {
            locale = Resources.getSystem().getConfiguration().getLocales().get(0);
        }
        hu.d = locale;
        vc7 vc7Var = ef8.b;
        gjb gjbVar = gjb.a;
        List listN = bn1.N(re3.b);
        vc7Var.getClass();
        synchronized (vc7Var) {
            vc7Var.b = listN;
        }
        nie nieVar = nie.t;
        synchronized (vc7Var) {
            vc7Var.a = nieVar;
        }
        v76.A();
        ce5 ce5Var2 = this.v;
        if (ce5Var2 == null) {
            e77.X("firebaseManager");
            throw null;
        }
        i53.A(ce5Var2.a, null, null, new zd5(ce5Var2, null), 3);
        p37.e(this, (wv0) c().m.q.getValue());
        i53.A(b(), null, null, new db2(this, ja3Var, (byte) 4), 3);
        i53.A(b(), null, null, new rb2(this, ja3Var, b2), 3);
        this.I = i53.A(b(), null, null, new sb2(b2, ja3Var, ea0Var, this), 3);
        byte b3 = 1;
        i53.A(b(), null, null, new rb2(this, ja3Var, b3), 3);
        i53.A(b(), gx3.u, null, new db2(this, ja3Var, (byte) 5), 2);
        i53.A(b(), null, null, new db2(this, ja3Var, (byte) 6), 3);
        i53.A(b(), null, null, new db2(this, ja3Var, (byte) 7), 3);
        i53.A(b(), null, null, new ub2(this, null), 3);
        registerActivityLifecycleCallbacks(new eb2(this, b2));
        i53.A(b(), null, null, new vb2(this, ja3Var, b2), 3);
        i53.A(b(), null, null, new db2(this, ja3Var, b3), 3);
        l98 l98Var = (l98) ea0Var.y0.getValue();
        i53.A(b(), null, null, new ac2(this, null), 3);
        i53.A(b(), null, null, new bc2(b2, ja3Var, this, l98Var), 3);
        bja bjaVar2 = this.u;
        if (bjaVar2 == null) {
            e77.X("notificationRearmObserver");
            throw null;
        }
        if (!bjaVar2.d) {
            bjaVar2.d = true;
            i53.A(bjaVar2.b, null, null, new x40(bjaVar2, ja3Var, (byte) 11), 3);
        }
        ea0Var.a().v(zy0Var.d);
    }
}
