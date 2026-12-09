package com.cinopsys.movieshows;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import defpackage.a5f;
import defpackage.a6a;
import defpackage.acd;
import defpackage.am4;
import defpackage.ayc;
import defpackage.bbb;
import defpackage.bch;
import defpackage.bf3;
import defpackage.bki;
import defpackage.bm4;
import defpackage.c4b;
import defpackage.ca1;
import defpackage.ce5;
import defpackage.ci8;
import defpackage.cm4;
import defpackage.csb;
import defpackage.cz2;
import defpackage.dcd;
import defpackage.di8;
import defpackage.dm4;
import defpackage.ds;
import defpackage.dzi;
import defpackage.e77;
import defpackage.ei8;
import defpackage.em4;
import defpackage.ew0;
import defpackage.ey6;
import defpackage.f41;
import defpackage.f4b;
import defpackage.fa0;
import defpackage.fi8;
import defpackage.fm4;
import defpackage.fy1;
import defpackage.gbb;
import defpackage.gc0;
import defpackage.gi8;
import defpackage.gpd;
import defpackage.gu3;
import defpackage.gw0;
import defpackage.gx3;
import defpackage.gy0;
import defpackage.h4d;
import defpackage.h7e;
import defpackage.hdd;
import defpackage.hg7;
import defpackage.hi8;
import defpackage.hnd;
import defpackage.hri;
import defpackage.i53;
import defpackage.i97;
import defpackage.ia5;
import defpackage.ii8;
import defpackage.ip4;
import defpackage.j37;
import defpackage.ja3;
import defpackage.jhd;
import defpackage.jvg;
import defpackage.jw2;
import defpackage.k01;
import defpackage.k3b;
import defpackage.k70;
import defpackage.kb0;
import defpackage.kfc;
import defpackage.kg2;
import defpackage.l7h;
import defpackage.la0;
import defpackage.m7j;
import defpackage.mgg;
import defpackage.mn6;
import defpackage.mpi;
import defpackage.ny6;
import defpackage.oa0;
import defpackage.of9;
import defpackage.p2g;
import defpackage.pae;
import defpackage.pbe;
import defpackage.pg;
import defpackage.pp6;
import defpackage.pq6;
import defpackage.q6h;
import defpackage.qp3;
import defpackage.qt;
import defpackage.qw2;
import defpackage.r1d;
import defpackage.s77;
import defpackage.szi;
import defpackage.th8;
import defpackage.tl8;
import defpackage.ui3;
import defpackage.ul8;
import defpackage.uzi;
import defpackage.v03;
import defpackage.v76;
import defpackage.v7k;
import defpackage.vb2;
import defpackage.vg3;
import defpackage.vh8;
import defpackage.vv3;
import defpackage.w46;
import defpackage.w60;
import defpackage.w7;
import defpackage.wh8;
import defpackage.woi;
import defpackage.wyi;
import defpackage.x60;
import defpackage.xcg;
import defpackage.xl4;
import defpackage.y60;
import defpackage.y9e;
import defpackage.yl4;
import defpackage.yr2;
import defpackage.zg;
import defpackage.zj;
import defpackage.zl4;
import defpackage.zr4;
import defpackage.zsg;
import defpackage.zsk;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends y60 {
    public static final /* synthetic */ int M0 = 0;
    public bch A0;
    public pae B0;
    public v7k C0;
    public final f4b D0;
    public final f4b E0;
    public final f4b F0;
    public kfc G0;
    public final c4b H0;
    public final f4b I0;
    public zg J0;
    public csb K0;
    public final gpd L0;
    public l7h T;
    public ia5 U;
    public gc0 V;
    public hg7 W;
    public a6a X;
    public vv3 Y;
    public ny6 Z;
    public ey6 a0;
    public of9 b0;
    public w7 c0;
    public mpi d0;
    public ui3 e0;
    public yr2 f0;
    public ca1 g0;
    public zsg h0;
    public hdd i0;
    public mgg j0;
    public k01 k0;
    public m7j l0;
    public s77 m0;
    public j37 n0;
    public zj o0;
    public h4d p0;
    public a5f q0;
    public Map r0;
    public gbb s0;
    public ce5 t0;
    public bbb u0;
    public ew0 v0;
    public gw0 w0;
    public hri x0;
    public f41 y0;
    public la0 z0;

    public MainActivity() {
        ((pq6) this.v.u).H("androidx:appcompat", new w60(this));
        j(new x60(this));
        j(new jw2(this, (byte) 2));
        this.D0 = tl8.B(null);
        this.E0 = tl8.B(null);
        Boolean bool = Boolean.FALSE;
        this.F0 = tl8.B(bool);
        this.H0 = new c4b(0);
        this.I0 = tl8.B(bool);
        this.L0 = new gpd(new mn6((byte) 20));
    }

    @Override // defpackage.lq5, defpackage.pw2, defpackage.ow2, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i;
        Object next;
        Object next2;
        String lowerCase;
        String lowerCase2;
        kb0 kb0Var = kb0.ENGLISH;
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        fa0 fa0Var = (fa0) ((CinopsysApp) applicationContext).q.getValue();
        fa0Var.getClass();
        ja3 ja3Var = null;
        byte b = 1;
        hi8 hi8Var = new hi8((l7h) fa0Var.Z.getValue(), ja3Var, b);
        ip4 ip4Var = ip4.q;
        q6h q6hVar = (q6h) bf3.b0(ip4Var, hi8Var);
        if (q6hVar == null) {
            q6hVar = q6h.x;
        }
        int iOrdinal = q6hVar.ordinal();
        if (iOrdinal == 0) {
            i = 1;
        } else if (iOrdinal == 1 || iOrdinal == 2) {
            i = 2;
        } else {
            if (iOrdinal != 3) {
                qp3.c();
                return;
            }
            i = -1;
        }
        k70.o(i);
        y9e p2gVar = Build.VERSION.SDK_INT >= 31 ? new p2g(this) : new y9e(this);
        p2gVar.p();
        super.onCreate(bundle);
        if (q6hVar == q6h.w) {
            getWindow().setBackgroundDrawable(new ColorDrawable(-16777216));
        }
        gu3 gu3Var = gu3.a;
        p2gVar.v(new th8(this, gu3.w()));
        hg7 hg7Var = this.W;
        if (hg7Var == null) {
            e77.X("languagePreferencesManager");
            throw null;
        }
        kb0 kb0Var2 = (kb0) hg7Var.e.q.getValue();
        Boolean bool = (k70.c().c() && kb0Var2 == kb0Var) ? (Boolean) bf3.b0(ip4Var, new ei8(kb0Var2, this, (ja3) null)) : Boolean.FALSE;
        if (e77.i(bool, Boolean.TRUE)) {
            if (this.W == null) {
                e77.X("languagePreferencesManager");
                throw null;
            }
            k3b k3bVarL0 = h7e.l0();
            String str = (String) k3bVarL0.q;
            String str2 = (String) k3bVarL0.t;
            Iterator it = kb0.z.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    lowerCase2 = ((kb0) next).t.toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                }
            } while (!lowerCase2.equals(str));
            kb0 kb0Var3 = (kb0) next;
            if (kb0Var3 == null) {
                Iterator it2 = kb0.z.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    } else {
                        next2 = it2.next();
                        lowerCase = xcg.t1(((kb0) next2).t, '-').toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                    }
                } while (!lowerCase.equals(str2));
                kb0 kb0Var4 = (kb0) next2;
                if (kb0Var4 != null) {
                    kb0Var = kb0Var4;
                }
            } else {
                kb0Var = kb0Var3;
            }
            i53.A(qt.B(this), null, null, new ei8(this, kb0Var, (ja3) null), 3);
            kb0Var2 = kb0Var;
        } else if (!e77.i(bool, Boolean.FALSE)) {
            if (bool != null) {
                qp3.c();
                return;
            }
            kb0Var2 = null;
        }
        if (kb0Var2 != null) {
            pp6.y(kb0Var2);
        }
        gu3 gu3Var2 = gu3.a;
        zsg zsgVar = this.h0;
        if (zsgVar == null) {
            e77.X("syncPreferencesManager");
            throw null;
        }
        gu3.c = ((Boolean) zsgVar.e.q.getValue()).booleanValue();
        byte b2 = 0;
        i53.A(qt.B(this), null, null, new fi8(this, ja3Var, b2), 3);
        byte b3 = 4;
        this.J0 = m(new pg(b3), new w46());
        Intent intent = getIntent();
        boolean z = bundle != null;
        jhd jhdVar = ii8.a;
        if (intent == null || z || !e77.i(intent.getAction(), "android.intent.action.VIEW")) {
            intent = null;
        }
        if (intent != null) {
            this.D0.setValue(intent);
        }
        i53.A(qt.B(this), gx3.u, null, new vb2(this, ja3Var, b3), 2);
        byte b4 = 24;
        jvg jvgVar = new jvg(0, 0, new hnd(b4));
        jvg jvgVar2 = new jvg(-419430401, -2145707237, new hnd(b4));
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        fm4 am4Var = zsk.h;
        if (am4Var == null) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 35) {
                am4Var = new em4();
            } else if (i2 >= 30) {
                am4Var = new dm4();
            } else if (i2 >= 29) {
                am4Var = new cm4();
            } else if (i2 >= 28) {
                am4Var = new bm4();
            } else {
                am4Var = i2 >= 26 ? new am4() : new zl4();
            }
            zsk.h = am4Var;
        }
        fm4 fm4Var = am4Var;
        xl4 xl4Var = new xl4(fm4Var, jvgVar, jvgVar2, this, decorView);
        ViewGroup viewGroup = (ViewGroup) decorView;
        int i3 = 0;
        while (true) {
            if (i3 >= viewGroup.getChildCount()) {
                yl4 yl4Var = new yl4(xl4Var, viewGroup.getContext());
                yl4Var.setTag(fm4Var);
                yl4Var.setVisibility(8);
                yl4Var.setWillNotDraw(true);
                viewGroup.addView(yl4Var);
                break;
            }
            int i4 = i3 + 1;
            View childAt = viewGroup.getChildAt(i3);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            if (childAt.getTag() instanceof fm4) {
                break;
            } else {
                i3 = i4;
            }
        }
        xl4Var.run();
        Window window = getWindow();
        window.getClass();
        fm4Var.a(window);
        i53.A(qt.B(this), null, null, new fi8(this, ja3Var, b), 3);
        i53.A(qt.B(this), null, null, new gi8(this, ja3Var, b2), 3);
        i53.A(qt.B(this), null, null, new wh8(this, ja3Var, b2), 3);
        uzi uziVarE = e();
        szi sziVarA = a();
        vg3 vg3VarI = v76.I(this);
        sziVarA.getClass();
        vg3VarI.getClass();
        gy0 gy0Var = new gy0(uziVarE, sziVarA, vg3VarI);
        kg2 kg2VarA = r1d.a(pbe.class);
        String strC = kg2VarA.c();
        if (strC == null) {
            ds.i("Local and anonymous classes can not be ViewModels");
            return;
        }
        cz2 cz2Var = new cz2(1572561813, true, new oa0(this, (pbe) gy0Var.x(kg2VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strC)), (byte) 16));
        ViewGroup.LayoutParams layoutParams = qw2.a;
        View childAt2 = ((ViewGroup) getWindow().getDecorView().findViewById(android.R.id.content)).getChildAt(0);
        v03 v03Var = childAt2 instanceof v03 ? (v03) childAt2 : null;
        if (v03Var != null) {
            v03Var.setParentCompositionContext(null);
            v03Var.setContent(cz2Var);
        } else {
            v03 v03Var2 = new v03(this);
            v03Var2.setParentCompositionContext(null);
            v03Var2.setContent(cz2Var);
            View decorView2 = getWindow().getDecorView();
            if (tl8.n(decorView2) == null) {
                decorView2.setTag(R.id.view_tree_lifecycle_owner, this);
            }
            if (ayc.B(decorView2) == null) {
                decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
            }
            if (ul8.z(decorView2) == null) {
                decorView2.setTag(R.id.view_tree_saved_state_registry_owner, this);
            }
            setContentView(v03Var2, qw2.a);
        }
        View viewFindViewById = findViewById(android.R.id.content);
        w46 w46Var = new w46();
        WeakHashMap weakHashMap = dzi.a;
        wyi.c(viewFindViewById, w46Var);
        Window window2 = getWindow();
        window2.getClass();
        i97 i97VarB = zr4.B(window2, this.L0);
        i97VarB.a(false);
        i53.A(qt.B(this), null, null, new di8(this, i97VarB, ja3Var, b), 3);
    }

    @Override // defpackage.pw2, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        if (e77.i(intent.getAction(), "android.intent.action.VIEW")) {
            this.D0.setValue(intent);
        }
    }

    @Override // defpackage.lq5, android.app.Activity
    public final void onResume() {
        super.onResume();
        ia5 ia5Var = this.U;
        ja3 ja3Var = null;
        if (ia5Var == null) {
            e77.X("festiveThemes");
            throw null;
        }
        ia5Var.f();
        bki.f = false;
        bki.e = null;
        byte b = 1;
        i53.A(qt.B(this), null, null, new gi8(this, ja3Var, b), 3);
        i53.A(qt.B(this), null, null, new ci8(this, ja3Var, b), 3);
    }

    public final Object q(ja3 ja3Var) {
        Object acdVar;
        if (Build.VERSION.SDK_INT >= 26) {
            View decorView = getWindow().getDecorView();
            decorView.getClass();
            if (decorView.getWidth() != 0 && decorView.getHeight() != 0) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(decorView.getWidth(), decorView.getHeight(), Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.getClass();
                fy1 fy1Var = new fy1(1, ayc.J(ja3Var));
                fy1Var.w();
                try {
                    PixelCopy.request(getWindow(), bitmapCreateBitmap, new vh8(fy1Var, bitmapCreateBitmap), new Handler(Looper.getMainLooper()));
                    acdVar = woi.a;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                if (dcd.a(acdVar) != null) {
                    fy1Var.f(null);
                }
                return fy1Var.t();
            }
        }
        return null;
    }

    public final zj r() {
        zj zjVar = this.o0;
        if (zjVar != null) {
            return zjVar;
        }
        e77.X("advancedPreferencesManager");
        throw null;
    }

    public final ce5 s() {
        ce5 ce5Var = this.t0;
        if (ce5Var != null) {
            return ce5Var;
        }
        e77.X("analyticsTracker");
        throw null;
    }

    public final ew0 t() {
        ew0 ew0Var = this.v0;
        if (ew0Var != null) {
            return ew0Var;
        }
        e77.X("backendBinder");
        throw null;
    }

    public final ny6 u() {
        ny6 ny6Var = this.Z;
        if (ny6Var != null) {
            return ny6Var;
        }
        e77.X("inAppUpdateManager");
        throw null;
    }

    public final s77 v() {
        s77 s77Var = this.m0;
        if (s77Var != null) {
            return s77Var;
        }
        e77.X("introPreferencesManager");
        throw null;
    }

    public final void w() {
        this.F0.setValue(Boolean.TRUE);
        kfc kfcVar = this.G0;
        if (kfcVar != null) {
            kfcVar.b.set(1);
        } else {
            e77.X("promptArbiter");
            throw null;
        }
    }
}
