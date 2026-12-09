package defpackage;

import android.os.Looper;
import androidx.lifecycle.DefaultLifecycleObserver;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ss7 {
    public final boolean b;
    public final exi d;
    public int e;
    public boolean f;
    public boolean g;
    public ds7 i;
    public final n5g j;
    public final zj7 k;
    public p26 a = new p26((byte) 3);
    public ai2 c = new ai2((byte) 17);
    public final ArrayList h = new ArrayList();

    public ss7(ns7 ns7Var, boolean z) {
        this.b = z;
        this.d = new exi(ns7Var);
        ds7 ds7Var = ds7.t;
        this.i = ds7Var;
        this.j = o5g.a(ds7Var);
        this.k = e77.H(ip7.u, new qs7(this, (byte) 0));
    }

    public final void a(ms7 ms7Var) {
        ls7 kx3Var;
        rs7 rs7Var;
        ns7 ns7Var;
        cs7 cs7Var;
        ms7Var.getClass();
        c("addObserver");
        ds7 ds7Var = this.i;
        ds7 ds7Var2 = ds7.q;
        if (ds7Var != ds7Var2) {
            ds7Var2 = ds7.t;
        }
        rs7 rs7Var2 = new rs7();
        rs7Var2.a = ds7Var2;
        HashMap map = bt7.a;
        boolean z = ms7Var instanceof ls7;
        boolean z2 = ms7Var instanceof DefaultLifecycleObserver;
        if (z && z2) {
            kx3Var = new kx3((DefaultLifecycleObserver) ms7Var, (ls7) ms7Var);
        } else if (z2) {
            kx3Var = new kx3((DefaultLifecycleObserver) ms7Var, null);
        } else if (z) {
            kx3Var = (ls7) ms7Var;
        } else {
            Class<?> cls = ms7Var.getClass();
            if (bt7.b(cls) == 2) {
                Object obj = bt7.b.get(cls);
                obj.getClass();
                List list = (List) obj;
                if (list.size() == 1) {
                    bt7.a((Constructor) list.get(0), ms7Var);
                    throw null;
                }
                int size = list.size();
                fv5[] fv5VarArr = new fv5[size];
                if (size > 0) {
                    bt7.a((Constructor) list.get(0), ms7Var);
                    throw null;
                }
                kx3Var = new j13(fv5VarArr);
            } else {
                kx3Var = new kx3(ms7Var);
            }
        }
        rs7Var2.b = kx3Var;
        ai2 ai2Var = this.c;
        ai2Var.getClass();
        y3a y3aVar = (y3a) ai2Var.t;
        s35 s35Var = (s35) y3aVar.g(ms7Var);
        if (s35Var != null) {
            rs7Var = s35Var.t;
        } else {
            s35 s35Var2 = new s35(ms7Var, rs7Var2);
            y3aVar.m(ms7Var, s35Var2);
            s35 s35Var3 = (s35) ai2Var.v;
            if (s35Var3 == null) {
                ai2Var.u = s35Var2;
                ai2Var.v = s35Var2;
            } else {
                s35Var3.u = s35Var2;
                s35Var2.v = s35Var3;
                ai2Var.v = s35Var2;
            }
            rs7Var = null;
        }
        if (rs7Var != null || (ns7Var = (ns7) ((WeakReference) this.d.t).get()) == null) {
            return;
        }
        boolean z3 = this.e != 0 || this.f;
        ds7 ds7VarB = b(ms7Var);
        this.e++;
        while (rs7Var2.a.compareTo(ds7VarB) < 0) {
            ai2 ai2Var2 = this.c;
            ai2Var2.getClass();
            if (!((y3a) ai2Var2.t).c(ms7Var)) {
                break;
            }
            ds7 ds7Var3 = rs7Var2.a;
            ArrayList arrayList = this.h;
            arrayList.add(ds7Var3);
            as7 as7Var = cs7.Companion;
            ds7 ds7Var4 = rs7Var2.a;
            as7Var.getClass();
            ds7Var4.getClass();
            int iOrdinal = ds7Var4.ordinal();
            if (iOrdinal == 1) {
                cs7Var = cs7.ON_CREATE;
            } else if (iOrdinal != 2) {
                cs7Var = iOrdinal != 3 ? null : cs7.ON_RESUME;
            } else {
                cs7Var = cs7.ON_START;
            }
            if (cs7Var == null) {
                w46.p("no event up from ", rs7Var2.a);
                return;
            } else {
                rs7Var2.a(ns7Var, cs7Var);
                vl2.B0(arrayList);
                ds7VarB = b(ms7Var);
            }
        }
        if (!z3) {
            h();
        }
        this.e--;
    }

    public final ds7 b(ms7 ms7Var) {
        ai2 ai2Var = this.c;
        ai2Var.getClass();
        ms7Var.getClass();
        s35 s35Var = (s35) ((y3a) ai2Var.t).g(ms7Var);
        s35 s35Var2 = s35Var != null ? s35Var.v : null;
        ds7 ds7Var = s35Var2 != null ? s35Var2.t.a : null;
        ArrayList arrayList = this.h;
        ds7 ds7Var2 = arrayList.isEmpty() ? null : (ds7) lra.m(1, arrayList);
        ds7 ds7Var3 = this.i;
        if (ds7Var == null || ds7Var.compareTo(ds7Var3) >= 0) {
            ds7Var = ds7Var3;
        }
        return (ds7Var2 == null || ds7Var2.compareTo(ds7Var) >= 0) ? ds7Var : ds7Var2;
    }

    public final void c(String str) {
        if (this.b) {
            zd0.k0().getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                return;
            }
            w46.h(lra.p("Method ", str, " must be called on the main thread"));
        }
    }

    public final void d(cs7 cs7Var) {
        cs7Var.getClass();
        c("handleLifecycleEvent");
        e(cs7Var.a());
    }

    public final void e(ds7 ds7Var) {
        if (this.i != ds7Var) {
            ns7 ns7Var = (ns7) ((WeakReference) this.d.t).get();
            ds7 ds7Var2 = this.i;
            ds7 ds7Var3 = ds7.t;
            ds7 ds7Var4 = ds7.q;
            if (ds7Var2 == ds7Var3 && ds7Var == ds7Var4) {
                throw new IllegalStateException(("State must be at least '" + ds7.u + "' to be moved to '" + ds7Var + "' in component " + ns7Var).toString());
            }
            if (ds7Var2 == ds7Var4 && ds7Var2 != ds7Var) {
                throw new IllegalStateException(("State is '" + ds7Var4 + "' and cannot be moved to `" + ds7Var + "` in component " + ns7Var).toString());
            }
            this.i = ds7Var;
            if (this.f || this.e != 0) {
                this.g = true;
                return;
            }
            this.f = true;
            h();
            this.f = false;
            if (this.i == ds7Var4) {
                this.c = new ai2((byte) 17);
            }
        }
    }

    public final void f(ms7 ms7Var) {
        ms7Var.getClass();
        c("removeObserver");
        ai2 ai2Var = this.c;
        ai2Var.getClass();
        s35 s35Var = (s35) ((y3a) ai2Var.t).k(ms7Var);
        if (s35Var == null) {
            return;
        }
        s35 s35Var2 = s35Var.v;
        s35 s35Var3 = s35Var.u;
        if (s35Var2 == null) {
            ai2Var.u = s35Var3;
        } else {
            s35Var2.u = s35Var3;
        }
        s35 s35Var4 = s35Var.u;
        if (s35Var4 == null) {
            ai2Var.v = s35Var2;
        } else {
            s35Var4.v = s35Var2;
        }
        s35Var.w = true;
    }

    public final void g(ds7 ds7Var) {
        ds7Var.getClass();
        c("setCurrentState");
        e(ds7Var);
    }

    public final void h() {
        Object obj = ((WeakReference) this.d.t).get();
        if (obj == null) {
            ds.r("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        ns7 ns7Var = (ns7) obj;
        while (true) {
            ai2 ai2Var = this.c;
            if (((y3a) ai2Var.t).e == 0) {
                break;
            }
            s35 s35Var = (s35) ai2Var.u;
            if (s35Var == null) {
                vbd.m("Collection is empty.");
                return;
            }
            ds7 ds7Var = s35Var.t.a;
            s35 s35Var2 = (s35) ai2Var.v;
            if (s35Var2 == null) {
                vbd.m("Collection is empty.");
                return;
            }
            ds7 ds7Var2 = s35Var2.t.a;
            if (ds7Var == ds7Var2 && this.i == ds7Var2) {
                break;
            }
            this.g = false;
            ds7 ds7Var3 = this.i;
            if (s35Var == null) {
                vbd.m("Collection is empty.");
                return;
            }
            if (ds7Var3.compareTo(ds7Var) < 0) {
                ai2 ai2Var2 = this.c;
                fu6 fu6Var = new fu6((Object) this, (Object) ns7Var, (byte) 10);
                ai2Var2.getClass();
                for (s35 s35Var3 = (s35) ai2Var2.v; s35Var3 != null; s35Var3 = s35Var3.v) {
                    if (!s35Var3.w) {
                        fu6Var.j(s35Var3);
                    }
                }
            }
            s35 s35Var4 = (s35) this.c.v;
            if (!this.g && s35Var4 != null && this.i.compareTo(s35Var4.t.a) > 0) {
                ai2 ai2Var3 = this.c;
                ju0 ju0Var = new ju0((Object) this, (Object) ns7Var, (byte) 22);
                ai2Var3.getClass();
                for (s35 s35Var5 = (s35) ai2Var3.u; s35Var5 != null; s35Var5 = s35Var5.u) {
                    if (!s35Var5.w) {
                        ju0Var.j(s35Var5);
                    }
                }
            }
        }
        this.g = false;
        this.j.j(this.i);
    }
}
