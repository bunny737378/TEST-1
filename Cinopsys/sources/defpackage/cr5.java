package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class cr5 {
    public final pe8 a;
    public final gy0 b;
    public final iq5 c;
    public boolean d = false;
    public int e = -1;

    public cr5(pe8 pe8Var, gy0 gy0Var, ClassLoader classLoader, rq5 rq5Var, br5 br5Var) {
        this.a = pe8Var;
        this.b = gy0Var;
        iq5 iq5VarX = iq5.x(rq5Var.a.t.v, br5Var.q);
        Bundle bundle = br5Var.B;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        wq5 wq5Var = iq5VarX.J;
        if (wq5Var != null && (wq5Var.E || wq5Var.F)) {
            ds.r("Fragment already added and state has been saved");
            throw null;
        }
        iq5VarX.x = bundle;
        iq5VarX.w = br5Var.t;
        iq5VarX.E = br5Var.u;
        iq5VarX.G = true;
        iq5VarX.N = br5Var.v;
        iq5VarX.O = br5Var.w;
        iq5VarX.P = br5Var.x;
        iq5VarX.S = br5Var.y;
        iq5VarX.D = br5Var.z;
        iq5VarX.R = br5Var.A;
        iq5VarX.Q = br5Var.C;
        iq5VarX.c0 = ds7.values()[br5Var.D];
        Bundle bundle2 = br5Var.E;
        if (bundle2 != null) {
            iq5VarX.t = bundle2;
        } else {
            iq5VarX.t = new Bundle();
        }
        this.c = iq5VarX;
        if (wq5.F(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + iq5VarX);
        }
    }

    public final void a() {
        boolean zF = wq5.F(3);
        iq5 iq5Var = this.c;
        if (zF) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + iq5Var);
        }
        iq5Var.L.K();
        iq5Var.q = 3;
        iq5Var.U = false;
        iq5Var.U = true;
        if (!iq5Var.U) {
            vm4.k(iq5Var, " did not call through to super.onActivityCreated()");
            return;
        }
        if (wq5.F(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + iq5Var);
        }
        iq5Var.t = null;
        wq5 wq5Var = iq5Var.L;
        wq5Var.E = false;
        wq5Var.F = false;
        wq5Var.L.g = false;
        wq5Var.t(4);
        this.a.j(false);
    }

    public final void b() {
        boolean zF = wq5.F(3);
        iq5 iq5Var = this.c;
        if (zF) {
            Log.d("FragmentManager", "moveto ATTACHED: " + iq5Var);
        }
        iq5 iq5Var2 = iq5Var.y;
        cr5 cr5Var = null;
        gy0 gy0Var = this.b;
        if (iq5Var2 != null) {
            cr5 cr5Var2 = (cr5) ((HashMap) gy0Var.u).get(iq5Var2.w);
            if (cr5Var2 == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(iq5Var);
                iq5 iq5Var3 = iq5Var.y;
                sb.append(" declared target fragment ");
                sb.append(iq5Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
            iq5Var.z = iq5Var.y.w;
            iq5Var.y = null;
            cr5Var = cr5Var2;
        } else {
            String str = iq5Var.z;
            if (str != null && (cr5Var = (cr5) ((HashMap) gy0Var.u).get(str)) == null) {
                StringBuilder sb2 = new StringBuilder("Fragment ");
                sb2.append(iq5Var);
                sb2.append(" declared target fragment ");
                ds.r(tb2.q(sb2, iq5Var.z, " that does not belong to this FragmentManager!"));
                return;
            }
        }
        if (cr5Var != null) {
            cr5Var.k();
        }
        wq5 wq5Var = iq5Var.J;
        iq5Var.K = wq5Var.t;
        iq5Var.M = wq5Var.v;
        pe8 pe8Var = this.a;
        pe8Var.q(false);
        ArrayList arrayList = iq5Var.h0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            iq5 iq5Var4 = ((fq5) obj).a;
            ((bnd) iq5Var4.g0.t).a();
            bn1.A(iq5Var4);
        }
        arrayList.clear();
        iq5Var.L.b(iq5Var.K, iq5Var.d(), iq5Var);
        iq5Var.q = 0;
        iq5Var.U = false;
        iq5Var.E(iq5Var.K.v);
        if (!iq5Var.U) {
            vm4.k(iq5Var, " did not call through to super.onAttach()");
            return;
        }
        Iterator it = iq5Var.J.m.iterator();
        while (it.hasNext()) {
            ((zq5) it.next()).a();
        }
        wq5 wq5Var2 = iq5Var.L;
        wq5Var2.E = false;
        wq5Var2.F = false;
        wq5Var2.L.g = false;
        wq5Var2.t(0);
        pe8Var.k(false);
    }

    public final int c() {
        iq5 iq5Var = this.c;
        if (iq5Var.J == null) {
            return iq5Var.q;
        }
        int iMin = this.e;
        int iOrdinal = iq5Var.c0.ordinal();
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (iq5Var.E) {
            boolean z = iq5Var.F;
            int i = this.e;
            if (z) {
                iMin = Math.max(i, 2);
            } else {
                iMin = i < 4 ? Math.min(iMin, iq5Var.q) : Math.min(iMin, 1);
            }
        }
        if (!iq5Var.C) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = iq5Var.V;
        if (viewGroup != null) {
            jy3 jy3VarD = jy3.d(viewGroup, iq5Var.r().D());
            ArrayList arrayList = jy3VarD.b;
            if (arrayList.size() > 0) {
                ((l2g) arrayList.get(0)).getClass();
                throw null;
            }
            ArrayList arrayList2 = jy3VarD.c;
            if (arrayList2.size() > 0) {
                ((l2g) arrayList2.get(0)).getClass();
                throw null;
            }
        }
        if (iq5Var.D) {
            iMin = iq5Var.A() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (iq5Var.W && iq5Var.q < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (wq5.F(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + iq5Var);
        }
        return iMin;
    }

    public final void d() {
        Parcelable parcelable;
        boolean zF = wq5.F(3);
        iq5 iq5Var = this.c;
        if (zF) {
            Log.d("FragmentManager", "moveto CREATED: " + iq5Var);
        }
        boolean z = iq5Var.a0;
        Bundle bundle = iq5Var.t;
        if (z) {
            if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
                iq5Var.L.P(parcelable);
                wq5 wq5Var = iq5Var.L;
                wq5Var.E = false;
                wq5Var.F = false;
                wq5Var.L.g = false;
                wq5Var.t(1);
            }
            iq5Var.q = 1;
            return;
        }
        pe8 pe8Var = this.a;
        pe8Var.r(false);
        Bundle bundle2 = iq5Var.t;
        iq5Var.L.K();
        iq5Var.q = 1;
        iq5Var.U = false;
        iq5Var.d0.a(new gq5());
        iq5Var.g0.C(bundle2);
        iq5Var.F(bundle2);
        iq5Var.a0 = true;
        if (!iq5Var.U) {
            vm4.k(iq5Var, " did not call through to super.onCreate()");
        } else {
            iq5Var.d0.d(cs7.ON_CREATE);
            pe8Var.l(false);
        }
    }

    public final void e() {
        String resourceName;
        iq5 iq5Var = this.c;
        if (iq5Var.E) {
            return;
        }
        if (wq5.F(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + iq5Var);
        }
        LayoutInflater layoutInflaterI = iq5Var.I(iq5Var.t);
        ViewGroup viewGroup = iq5Var.V;
        if (viewGroup == null) {
            int i = iq5Var.O;
            if (i == 0) {
                viewGroup = null;
            } else {
                if (i == -1) {
                    ds.h(iq5Var, " for a container view with no id", "Cannot create fragment ");
                    return;
                }
                viewGroup = (ViewGroup) iq5Var.J.u.R(i);
                if (viewGroup == null) {
                    if (!iq5Var.G) {
                        try {
                            resourceName = iq5Var.W().getResources().getResourceName(iq5Var.O);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(iq5Var.O) + " (" + resourceName + ") for fragment " + iq5Var);
                    }
                } else if (!(viewGroup instanceof mq5)) {
                    er5 er5Var = fr5.a;
                    fr5.b(new ar5(iq5Var, "Attempting to add fragment " + iq5Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    fr5.a(iq5Var).getClass();
                }
            }
        }
        iq5Var.V = viewGroup;
        iq5Var.Q(layoutInflaterI, viewGroup, iq5Var.t);
        iq5Var.q = 2;
    }

    public final void f() throws Exception {
        iq5 iq5VarR;
        boolean z;
        boolean zF = wq5.F(3);
        iq5 iq5Var = this.c;
        if (zF) {
            Log.d("FragmentManager", "movefrom CREATED: " + iq5Var);
        }
        int i = 0;
        boolean z2 = iq5Var.D && !iq5Var.A();
        gy0 gy0Var = this.b;
        if (z2) {
        } else {
            yq5 yq5Var = (yq5) gy0Var.w;
            if (!((yq5Var.b.containsKey(iq5Var.w) && yq5Var.e) ? yq5Var.f : true)) {
                String str = iq5Var.z;
                if (str != null && (iq5VarR = gy0Var.r(str)) != null && iq5VarR.S) {
                    iq5Var.y = iq5VarR;
                }
                iq5Var.q = 0;
                return;
            }
        }
        kq5 kq5Var = iq5Var.K;
        if (kq5Var != null) {
            z = ((yq5) gy0Var.w).f;
        } else {
            Context context = kq5Var.v;
            z = context instanceof Activity ? !((Activity) context).isChangingConfigurations() : true;
        }
        if (z2 || z) {
            ((yq5) gy0Var.w).e(iq5Var);
        }
        iq5Var.L.k();
        iq5Var.d0.d(cs7.ON_DESTROY);
        iq5Var.q = 0;
        iq5Var.U = false;
        iq5Var.a0 = false;
        iq5Var.U = true;
        if (!iq5Var.U) {
            vm4.k(iq5Var, " did not call through to super.onDestroy()");
            return;
        }
        this.a.n(false);
        ArrayList arrayListT = gy0Var.t();
        int size = arrayListT.size();
        while (i < size) {
            Object obj = arrayListT.get(i);
            i++;
            cr5 cr5Var = (cr5) obj;
            if (cr5Var != null) {
                iq5 iq5Var2 = cr5Var.c;
                if (iq5Var.w.equals(iq5Var2.z)) {
                    iq5Var2.y = iq5Var;
                    iq5Var2.z = null;
                }
            }
        }
        String str2 = iq5Var.z;
        if (str2 != null) {
            iq5Var.y = gy0Var.r(str2);
        }
        gy0Var.A(this);
    }

    public final void g() {
        boolean zF = wq5.F(3);
        iq5 iq5Var = this.c;
        if (zF) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + iq5Var);
        }
        iq5Var.L.t(1);
        iq5Var.q = 1;
        iq5Var.U = false;
        iq5Var.G();
        if (!iq5Var.U) {
            vm4.k(iq5Var, " did not call through to super.onDestroyView()");
            return;
        }
        j2g j2gVar = ((m88) oj8.m0(iq5Var).u).b;
        int i = j2gVar.u;
        for (int i2 = 0; i2 < i; i2++) {
            ((k88) j2gVar.d(i2)).j();
        }
        iq5Var.H = false;
        this.a.w(false);
        iq5Var.V = null;
        iq5Var.e0.i(null);
        iq5Var.F = false;
    }

    public final void h() throws Exception {
        boolean zF = wq5.F(3);
        iq5 iq5Var = this.c;
        if (zF) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + iq5Var);
        }
        iq5Var.q = -1;
        iq5Var.U = false;
        iq5Var.H();
        if (!iq5Var.U) {
            vm4.k(iq5Var, " did not call through to super.onDetach()");
            return;
        }
        wq5 wq5Var = iq5Var.L;
        if (!wq5Var.G) {
            wq5Var.k();
            iq5Var.L = new wq5();
        }
        this.a.o(false);
        iq5Var.q = -1;
        iq5Var.K = null;
        iq5Var.M = null;
        iq5Var.J = null;
        if (!iq5Var.D || iq5Var.A()) {
            yq5 yq5Var = (yq5) this.b.w;
            if (!((yq5Var.b.containsKey(iq5Var.w) && yq5Var.e) ? yq5Var.f : true)) {
                return;
            }
        }
        if (wq5.F(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + iq5Var);
        }
        iq5Var.w();
    }

    public final void i() {
        iq5 iq5Var = this.c;
        if (iq5Var.E && iq5Var.F && !iq5Var.H) {
            if (wq5.F(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + iq5Var);
            }
            iq5Var.Q(iq5Var.I(iq5Var.t), null, iq5Var.t);
        }
    }

    public final iq5 j() {
        return this.c;
    }

    public final void k() {
        gy0 gy0Var = this.b;
        boolean z = this.d;
        iq5 iq5Var = this.c;
        if (z) {
            if (wq5.F(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + iq5Var);
                return;
            }
            return;
        }
        try {
            this.d = true;
            boolean z2 = false;
            while (true) {
                int iC = c();
                int i = iq5Var.q;
                if (iC == i) {
                    if (!z2 && i == -1 && iq5Var.D && !iq5Var.A()) {
                        if (wq5.F(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + iq5Var);
                        }
                        ((yq5) gy0Var.w).e(iq5Var);
                        gy0Var.A(this);
                        if (wq5.F(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + iq5Var);
                        }
                        iq5Var.w();
                    }
                    if (iq5Var.Z) {
                        wq5 wq5Var = iq5Var.J;
                        if (wq5Var != null && iq5Var.C && wq5.G(iq5Var)) {
                            wq5Var.D = true;
                        }
                        iq5Var.Z = false;
                        iq5Var.L.n();
                    }
                    return;
                }
                if (iC <= i) {
                    switch (i - 1) {
                        case -1:
                            h();
                            break;
                        case 0:
                            f();
                            break;
                        case 1:
                            g();
                            iq5Var.q = 1;
                            break;
                        case 2:
                            iq5Var.F = false;
                            iq5Var.q = 2;
                            break;
                        case 3:
                            if (wq5.F(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + iq5Var);
                            }
                            iq5Var.q = 3;
                            break;
                        case 4:
                            r();
                            break;
                        case 5:
                            iq5Var.q = 5;
                            break;
                        case 6:
                            l();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            b();
                            break;
                        case 1:
                            d();
                            break;
                        case 2:
                            i();
                            e();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            iq5Var.q = 4;
                            break;
                        case 5:
                            q();
                            break;
                        case 6:
                            iq5Var.q = 6;
                            break;
                        case 7:
                            n();
                            break;
                    }
                }
                z2 = true;
            }
        } finally {
            this.d = false;
        }
    }

    public final void l() {
        boolean zF = wq5.F(3);
        iq5 iq5Var = this.c;
        if (zF) {
            Log.d("FragmentManager", "movefrom RESUMED: " + iq5Var);
        }
        iq5Var.L.t(5);
        iq5Var.d0.d(cs7.ON_PAUSE);
        iq5Var.q = 6;
        iq5Var.U = true;
        this.a.p(iq5Var, false);
    }

    public final void m(ClassLoader classLoader) {
        iq5 iq5Var = this.c;
        Bundle bundle = iq5Var.t;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            iq5Var.u = iq5Var.t.getSparseParcelableArray("android:view_state");
            iq5Var.v = iq5Var.t.getBundle("android:view_registry_state");
            String string = iq5Var.t.getString("android:target_state");
            iq5Var.z = string;
            if (string != null) {
                iq5Var.A = iq5Var.t.getInt("android:target_req_state", 0);
            }
            boolean z = iq5Var.t.getBoolean("android:user_visible_hint", true);
            iq5Var.X = z;
            if (z) {
                return;
            }
            iq5Var.W = true;
        }
    }

    public final void n() {
        boolean zF = wq5.F(3);
        iq5 iq5Var = this.c;
        if (zF) {
            Log.d("FragmentManager", "moveto RESUMED: " + iq5Var);
        }
        hq5 hq5Var = iq5Var.Y;
        View view = hq5Var == null ? null : hq5Var.i;
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        iq5Var.i().i = null;
        iq5Var.L.K();
        iq5Var.L.y(true);
        iq5Var.q = 7;
        iq5Var.U = false;
        iq5Var.U = true;
        if (!iq5Var.U) {
            vm4.k(iq5Var, " did not call through to super.onResume()");
            return;
        }
        iq5Var.d0.d(cs7.ON_RESUME);
        wq5 wq5Var = iq5Var.L;
        wq5Var.E = false;
        wq5Var.F = false;
        wq5Var.L.g = false;
        wq5Var.t(7);
        this.a.s(iq5Var, false);
        iq5Var.t = null;
        iq5Var.u = null;
        iq5Var.v = null;
    }

    public final void o() {
        iq5 iq5Var = this.c;
        br5 br5Var = new br5(iq5Var);
        if (iq5Var.q <= -1 || br5Var.E != null) {
            br5Var.E = iq5Var.t;
        } else {
            Bundle bundle = new Bundle();
            iq5Var.K(bundle);
            iq5Var.g0.D(bundle);
            bundle.putParcelable("android:support:fragments", iq5Var.L.Q());
            this.a.t(false);
            if (bundle.isEmpty()) {
                bundle = null;
            }
            if (iq5Var.u != null) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putSparseParcelableArray("android:view_state", iq5Var.u);
            }
            if (iq5Var.v != null) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putBundle("android:view_registry_state", iq5Var.v);
            }
            if (!iq5Var.X) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putBoolean("android:user_visible_hint", iq5Var.X);
            }
            br5Var.E = bundle;
            if (iq5Var.z != null) {
                if (bundle == null) {
                    bundle = new Bundle();
                    br5Var.E = bundle;
                }
                bundle.putString("android:target_state", iq5Var.z);
                int i = iq5Var.A;
                if (i != 0) {
                    br5Var.E.putInt("android:target_req_state", i);
                }
            }
        }
    }

    public final void p(int i) {
        this.e = i;
    }

    public final void q() {
        boolean zF = wq5.F(3);
        iq5 iq5Var = this.c;
        if (zF) {
            Log.d("FragmentManager", "moveto STARTED: " + iq5Var);
        }
        iq5Var.L.K();
        iq5Var.L.y(true);
        iq5Var.q = 5;
        iq5Var.U = false;
        iq5Var.L();
        if (!iq5Var.U) {
            vm4.k(iq5Var, " did not call through to super.onStart()");
            return;
        }
        iq5Var.d0.d(cs7.ON_START);
        wq5 wq5Var = iq5Var.L;
        wq5Var.E = false;
        wq5Var.F = false;
        wq5Var.L.g = false;
        wq5Var.t(5);
        this.a.u(false);
    }

    public final void r() {
        boolean zF = wq5.F(3);
        iq5 iq5Var = this.c;
        if (zF) {
            Log.d("FragmentManager", "movefrom STARTED: " + iq5Var);
        }
        wq5 wq5Var = iq5Var.L;
        wq5Var.F = true;
        wq5Var.L.g = true;
        wq5Var.t(4);
        iq5Var.d0.d(cs7.ON_STOP);
        iq5Var.q = 4;
        iq5Var.U = false;
        iq5Var.M();
        if (iq5Var.U) {
            this.a.v(false);
        } else {
            vm4.k(iq5Var, " did not call through to super.onStop()");
        }
    }

    public cr5(pe8 pe8Var, gy0 gy0Var, iq5 iq5Var) {
        this.a = pe8Var;
        this.b = gy0Var;
        this.c = iq5Var;
    }

    public cr5(pe8 pe8Var, gy0 gy0Var, iq5 iq5Var, br5 br5Var) {
        this.a = pe8Var;
        this.b = gy0Var;
        this.c = iq5Var;
        iq5Var.u = null;
        iq5Var.v = null;
        iq5Var.I = 0;
        iq5Var.F = false;
        iq5Var.C = false;
        iq5 iq5Var2 = iq5Var.y;
        iq5Var.z = iq5Var2 != null ? iq5Var2.w : null;
        iq5Var.y = null;
        Bundle bundle = br5Var.E;
        if (bundle != null) {
            iq5Var.t = bundle;
        } else {
            iq5Var.t = new Bundle();
        }
    }
}
