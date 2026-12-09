package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import com.cinopsys.movieshows.R;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class x03 {
    public boolean A;
    public final bf0 B;
    public Handler C;
    public boolean D;
    public ox E;
    public final w03 F;
    public final View a;
    public boolean b;
    public l13 c;
    public ns7 d;
    public cnd e;
    public wzi f;
    public final mw6 g;
    public final fbd h;
    public p56 i;
    public final Configuration j;
    public final f4b k;
    public final ur l;
    public boolean m;
    public boolean n;
    public List o;
    public zy p;
    public final pe8 q;
    public final ls r;
    public final pp6 s;
    public final f4b t;
    public final cjb u;
    public final cz v;
    public final ei7 w;
    public final lp7 x;
    public final py1 y;
    public int z;

    public x03(x03 x03Var, View view, l13 l13Var, ns7 ns7Var, cnd cndVar, wzi wziVar) {
        mw6 mw6Var;
        p56 p56Var;
        Configuration configuration;
        f4b f4bVarB;
        ur urVar;
        zy zyVar;
        pe8 pe8Var;
        ls lsVar;
        pp6 pp6Var;
        f4b f4bVar;
        cz czVar;
        boolean zI = e77.i(x03Var != null ? x03Var.a.getContext() : null, view.getContext());
        this.a = view;
        this.c = l13Var;
        this.d = ns7Var;
        this.e = cndVar;
        this.f = wziVar;
        if (zI) {
            x03Var.getClass();
            mw6Var = x03Var.g;
        } else {
            mw6Var = new mw6();
        }
        this.g = mw6Var;
        this.h = x03Var != null ? x03Var.h : new fbd();
        if (x03Var != null) {
            p56Var = x03Var.i;
            if (p56Var == null) {
                p56Var = new p56();
                x03Var.i = p56Var;
            }
        } else {
            p56Var = null;
        }
        this.i = p56Var;
        if (zI) {
            x03Var.getClass();
            configuration = x03Var.j;
        } else {
            configuration = new Configuration(view.getContext().getResources().getConfiguration());
        }
        this.j = configuration;
        if (zI) {
            x03Var.getClass();
            f4bVarB = x03Var.k;
        } else {
            f4bVarB = tl8.B(new Configuration(configuration));
        }
        this.k = f4bVarB;
        if (zI) {
            x03Var.getClass();
            urVar = x03Var.l;
        } else {
            urVar = new ur(view.getContext());
        }
        this.l = urVar;
        if (zI) {
            x03Var.getClass();
            zyVar = x03Var.p;
            if (zyVar == null) {
                zyVar = new zy(x03Var.a.getContext());
                x03Var.p = zyVar;
            }
        } else {
            zyVar = null;
        }
        this.p = zyVar;
        if (zI) {
            x03Var.getClass();
            pe8Var = x03Var.q;
        } else {
            pe8Var = new pe8(view.getContext(), (byte) 1);
        }
        this.q = pe8Var;
        if (zI) {
            x03Var.getClass();
            lsVar = x03Var.r;
        } else {
            lsVar = new ls(pe8Var);
        }
        this.r = lsVar;
        if (zI) {
            x03Var.getClass();
            pp6Var = x03Var.s;
        } else {
            view.getContext();
            pp6Var = new pp6((byte) 23);
        }
        this.s = pp6Var;
        if (zI) {
            x03Var.getClass();
            f4bVar = x03Var.t;
        } else {
            f4bVar = new f4b(v76.D(view.getContext()), xe8.W);
        }
        this.t = f4bVar;
        this.u = view == (x03Var != null ? x03Var.a : null) ? x03Var.u : new cjb(view);
        if (zI) {
            x03Var.getClass();
            czVar = x03Var.v;
        } else {
            czVar = new cz(ViewConfiguration.get(view.getContext()));
        }
        this.v = czVar;
        this.w = x03Var != null ? x03Var.w : new ei7();
        this.x = new lp7(view.getContext());
        this.y = x03Var != null ? x03Var.y : new py1();
        this.B = new bf0(this, (byte) 7);
        this.F = new w03(this);
    }

    public final void a(gt gtVar, cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(123858079);
        int i2 = i | (uu5Var.i(gtVar) ? 4 : 2) | (uu5Var.i(cz2Var) ? 32 : 16) | (uu5Var.i(this) ? 256 : 128);
        boolean z = true;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            Object tag = gtVar.getTag(R.id.inspection_slot_table_set);
            Set set = null;
            Set set2 = (!(tag instanceof Set) || ((tag instanceof zc7) && !(tag instanceof ed7))) ? null : (Set) tag;
            if (set2 == null) {
                Object parent = gtVar.getParent();
                View view = parent instanceof View ? (View) parent : null;
                Object tag2 = view != null ? view.getTag(R.id.inspection_slot_table_set) : null;
                if ((tag2 instanceof Set) && (!(tag2 instanceof zc7) || (tag2 instanceof ed7))) {
                    set = (Set) tag2;
                }
            } else {
                set = set2;
            }
            if (set != null) {
                set.add(uu5Var.A());
                uu5Var.q = true;
                uu5Var.D = true;
                uu5Var.c.d();
                uu5Var.I.d();
                cvf cvfVar = uu5Var.J;
                zuf zufVar = cvfVar.a;
                cvfVar.e = zufVar.B;
                cvfVar.f = zufVar.C;
            }
            uu5Var.i0(479840575);
            ggc ggcVarA = y03.a().a(gtVar);
            ggc ggcVarA2 = ua8.a.a(d());
            egc egcVar = yc8.a;
            g();
            cnd cndVar = this.e;
            cndVar.getClass();
            ggc ggcVarA3 = egcVar.a(cndVar);
            ggc ggcVarA4 = f37.a.a(set);
            ggc ggcVarA5 = st.b.a(gtVar.getContext());
            ggc ggcVarA6 = st.a.a(gtVar.getConfiguration());
            zk4 zk4Var = jkd.a;
            int i3 = i2 & 14;
            boolean z2 = i3 == 4 || uu5Var.i(gtVar);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z2 || objT == jy1Var) {
                objT = new rs(gtVar, (byte) 1);
                uu5Var.t0(objT);
            }
            zk4Var.getClass();
            ggc ggcVar = new ggc(zk4Var, null, false, null, (gt5) objT, false);
            zk4 zk4Var2 = x13.t;
            if (i3 != 4 && !uu5Var.i(gtVar)) {
                z = false;
            }
            Object objT2 = uu5Var.T();
            if (z || objT2 == jy1Var) {
                objT2 = new rs(gtVar, (byte) 2);
                uu5Var.t0(objT2);
            }
            zk4Var2.getClass();
            ick.d(new ggc[]{ggcVarA, ggcVarA2, ggcVarA3, ggcVarA4, ggcVarA5, ggcVarA6, ggcVar, new ggc(zk4Var2, null, false, null, (gt5) objT2, false), el6.a.a(gtVar.getHostDefaultProvider()), st.f.a(gtVar.getView()), x13.p.a(gtVar.getViewConfiguration()), st.d.a(this.g), st.e.a(this.h)}, ul8.N(1409209137, new bd2((Object) gtVar, (Object) cz2Var, (byte) 19), uu5Var), uu5Var, 48);
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g5(this, gtVar, cz2Var, i, (byte) 28);
        }
    }

    public final void b() {
        int i = this.z - 1;
        this.z = i;
        if (i < 0) {
            Log.e("ComposeViewContext", "View count has dropped below 0");
            this.z = 0;
            i = 0;
        }
        if (i == 0) {
            View view = this.a;
            Context context = view.getContext();
            w03 w03Var = this.F;
            context.unregisterComponentCallbacks(w03Var);
            lp7 lp7Var = this.x;
            if (lp7Var.b == null) {
                lp7Var.a = null;
            }
            ae0 ae0Var = lp7Var.d;
            view.getViewTreeObserver().removeOnWindowFocusChangeListener(w03Var);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(w03Var);
            this.A = false;
            boolean z = this.D;
            Handler handler = this.C;
            if (z) {
                if (handler != null) {
                    handler.post(w03Var);
                }
            } else if (handler != null) {
                handler.removeCallbacks(w03Var);
            }
            this.C = null;
        }
    }

    public final l13 c() {
        g();
        l13 l13Var = this.c;
        l13Var.getClass();
        return l13Var;
    }

    public final ns7 d() {
        g();
        ns7 ns7Var = this.d;
        ns7Var.getClass();
        return ns7Var;
    }

    public final void e() {
        int i = this.z + 1;
        this.z = i;
        if (i == 1) {
            View view = this.a;
            Context context = view.getContext();
            w03 w03Var = this.F;
            context.registerComponentCallbacks(w03Var);
            f(view.getResources().getConfiguration());
            boolean zHasWindowFocus = view.hasWindowFocus();
            lp7 lp7Var = this.x;
            lp7Var.c.setValue(Boolean.valueOf(zHasWindowFocus));
            f4b f4bVar = lp7Var.b;
            bf0 bf0Var = this.B;
            if (f4bVar == null) {
                lp7Var.a = bf0Var;
            }
            if (f4bVar != null) {
                f4bVar.setValue(bf0Var.b());
            }
            view.getViewTreeObserver().addOnWindowFocusChangeListener(w03Var);
            view.getViewTreeObserver().addOnGlobalLayoutListener(w03Var);
            this.A = false;
            AccessibilityManager accessibilityManager = this.l.a;
            boolean zIsEnabled = accessibilityManager.isEnabled();
            this.m = zIsEnabled;
            this.n = zIsEnabled && accessibilityManager.isTouchExplorationEnabled();
            Handler handler = view.getHandler();
            this.C = handler;
            if (handler != null) {
                handler.post(w03Var);
            }
        }
    }

    public final void f(Configuration configuration) {
        int iUpdateFrom = this.j.updateFrom(configuration);
        if (iUpdateFrom != 0) {
            Iterator it = this.g.a.entrySet().iterator();
            while (it.hasNext()) {
                kw6 kw6Var = (kw6) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                if (kw6Var == null || Configuration.needNewResources(iUpdateFrom, kw6Var.b)) {
                    it.remove();
                }
            }
            this.k.setValue(new Configuration(configuration));
            fbd fbdVar = this.h;
            synchronized (fbdVar) {
                fbdVar.a.c();
            }
            if ((268435456 & iUpdateFrom) != 0) {
                this.t.setValue(v76.D(this.a.getContext()));
            }
            if ((iUpdateFrom & 805248384) != 0) {
                if (Build.VERSION.SDK_INT < 33) {
                    this.A = true;
                    return;
                }
                lp7 lp7Var = this.x;
                bf0 bf0Var = this.B;
                f4b f4bVar = lp7Var.b;
                if (f4bVar != null) {
                    f4bVar.setValue(bf0Var.b());
                }
            }
        }
    }

    public final void g() {
        if (this.b) {
            return;
        }
        this.b = true;
        l13 l13Var = this.c;
        View view = this.a;
        if (l13Var == null) {
            l13 l13VarA = ebk.a(view);
            if (l13VarA == null) {
                Object parent = view.getParent();
                while (l13VarA == null && (parent instanceof View)) {
                    View view2 = (View) parent;
                    l13VarA = ebk.a(view2);
                    parent = e77.C(view2);
                }
            }
            if (l13VarA == null) {
                l13VarA = ebk.b(view);
            }
            this.c = l13VarA;
        }
        if (this.d == null) {
            ns7 ns7VarN = tl8.n(view);
            if (ns7VarN == null) {
                ds.r("Composed into a View which doesn't propagate ViewTreeLifecycleOwner!");
                return;
            }
            this.d = ns7VarN;
        }
        if (this.e == null) {
            cnd cndVarZ = ul8.z(view);
            if (cndVarZ == null) {
                ds.r("Composed into a View which doesn't propagate ViewTreeSavedStateRegistryOwner!");
                return;
            }
            this.e = cndVarZ;
        }
        if (this.f == null) {
            this.f = ayc.B(view);
        }
    }
}
