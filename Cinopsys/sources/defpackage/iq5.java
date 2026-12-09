package defpackage;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public abstract class iq5 implements ComponentCallbacks, View.OnCreateContextMenuListener, ns7, wzi, q76, cnd {
    public static final Object j0 = new Object();
    public int A;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public wq5 J;
    public kq5 K;
    public iq5 M;
    public int N;
    public int O;
    public String P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean U;
    public ViewGroup V;
    public boolean W;
    public hq5 Y;
    public boolean Z;
    public boolean a0;
    public String b0;
    public ds7 c0;
    public ss7 d0;
    public final d3a e0;
    public dnd f0;
    public pq6 g0;
    public final ArrayList h0;
    public final fq5 i0;
    public Bundle t;
    public SparseArray u;
    public Bundle v;
    public Bundle x;
    public iq5 y;
    public int q = -1;
    public String w = UUID.randomUUID().toString();
    public String z = null;
    public Boolean B = null;
    public wq5 L = new wq5();
    public final boolean T = true;
    public boolean X = true;

    public iq5() {
        new m70((Object) this, (byte) 5);
        this.c0 = ds7.w;
        this.e0 = new d3a();
        this.h0 = new ArrayList();
        this.i0 = new fq5(this);
        v();
    }

    public static iq5 x(Context context, String str) {
        try {
            return (iq5) rq5.b(context.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new at3(lra.p("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e, (byte) 2);
        } catch (InstantiationException e2) {
            throw new at3(lra.p("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2, (byte) 2);
        } catch (NoSuchMethodException e3) {
            throw new at3(lra.p("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3, (byte) 2);
        } catch (InvocationTargetException e4) {
            throw new at3(lra.p("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4, (byte) 2);
        }
    }

    public final boolean A() {
        return this.I > 0;
    }

    public final boolean B() {
        if (!this.T) {
            return false;
        }
        if (this.J != null) {
            iq5 iq5Var = this.M;
            if (!(iq5Var == null ? true : iq5Var.B())) {
                return false;
            }
        }
        return true;
    }

    public final void C() {
        this.L.K();
    }

    public final void D(int i, int i2, Intent intent) {
        if (wq5.F(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void E(Context context) {
        this.U = true;
        kq5 kq5Var = this.K;
        if ((kq5Var == null ? null : kq5Var.u) != null) {
            this.U = true;
        }
    }

    public abstract void F(Bundle bundle);

    public abstract void G();

    public abstract void H();

    public LayoutInflater I(Bundle bundle) {
        kq5 kq5Var = this.K;
        if (kq5Var == null) {
            ds.r("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        lq5 lq5Var = kq5Var.y;
        LayoutInflater layoutInflaterCloneInContext = lq5Var.getLayoutInflater().cloneInContext(lq5Var);
        layoutInflaterCloneInContext.setFactory2(this.L.f);
        return layoutInflaterCloneInContext;
    }

    public final void J() {
        this.U = true;
        kq5 kq5Var = this.K;
        if ((kq5Var == null ? null : kq5Var.u) != null) {
            this.U = true;
        }
    }

    public abstract void K(Bundle bundle);

    public abstract void L();

    public abstract void M();

    public final void N() {
        this.U = true;
    }

    public final boolean O() {
        if (this.Q) {
            return false;
        }
        return this.L.i();
    }

    public final boolean P() {
        if (this.Q) {
            return false;
        }
        return this.L.j();
    }

    public void Q(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.L.K();
        this.H = true;
        e();
    }

    public final void R() {
        this.U = true;
    }

    public final boolean S() {
        if (this.Q) {
            return false;
        }
        return this.L.o();
    }

    public final void T() {
        if (this.Q) {
            return;
        }
        this.L.p();
    }

    public final boolean U() {
        if (this.Q) {
            return false;
        }
        return this.L.s();
    }

    public final void V() {
        this.J.getClass();
        boolean zI = wq5.I(this);
        Boolean bool = this.B;
        if (bool == null || bool.booleanValue() != zI) {
            this.B = Boolean.valueOf(zI);
            wq5 wq5Var = this.L;
            wq5Var.Z();
            wq5Var.q(wq5Var.w);
        }
    }

    public final Context W() {
        kq5 kq5Var = this.K;
        Context context = kq5Var == null ? null : kq5Var.v;
        if (context != null) {
            return context;
        }
        qp3.h(this, " not attached to a context.", "Fragment ");
        return null;
    }

    public final void X(int i, int i2, int i3, int i4) {
        if (this.Y == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        i().b = i;
        i().c = i2;
        i().d = i3;
        i().e = i4;
    }

    public final void Y(boolean z) {
        if (this.Y == null) {
            return;
        }
        i().a = z;
    }

    @Override // defpackage.q76
    public final szi a() {
        Application application = null;
        if (this.J == null) {
            ds.r("Can't access ViewModels from detached fragment");
            return null;
        }
        dnd dndVar = this.f0;
        if (dndVar != null) {
            return dndVar;
        }
        for (Context applicationContext = W().getApplicationContext(); applicationContext instanceof ContextWrapper; applicationContext = ((ContextWrapper) applicationContext).getBaseContext()) {
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
        }
        if (application == null && wq5.F(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + W().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        dnd dndVar2 = new dnd(application, this, this.x);
        this.f0 = dndVar2;
        return dndVar2;
    }

    @Override // defpackage.q76
    public final x2a c() {
        Application application;
        Context applicationContext = W().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && wq5.F(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + W().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        x2a x2aVar = new x2a(0);
        LinkedHashMap linkedHashMap = x2aVar.a;
        if (application != null) {
            linkedHashMap.put(rzi.d, application);
        }
        linkedHashMap.put(bn1.e, this);
        linkedHashMap.put(bn1.f, this);
        Bundle bundle = this.x;
        if (bundle != null) {
            linkedHashMap.put(bn1.g, bundle);
        }
        return x2aVar;
    }

    public abstract ayc d();

    @Override // defpackage.wzi
    public final uzi e() {
        if (this.J == null) {
            ds.r("Can't access ViewModels from detached fragment");
            return null;
        }
        if (p() == 1) {
            ds.r("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap map = this.J.L.d;
        uzi uziVar = (uzi) map.get(this.w);
        if (uziVar != null) {
            return uziVar;
        }
        uzi uziVar2 = new uzi();
        map.put(this.w, uziVar2);
        return uziVar2;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // defpackage.cnd
    public final pq6 f() {
        return (pq6) this.g0.u;
    }

    public final void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.N));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.O));
        printWriter.print(" mTag=");
        printWriter.println(this.P);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.q);
        printWriter.print(" mWho=");
        printWriter.print(this.w);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.I);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.C);
        printWriter.print(" mRemoving=");
        printWriter.print(this.D);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.E);
        printWriter.print(" mInLayout=");
        printWriter.println(this.F);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.Q);
        printWriter.print(" mDetached=");
        printWriter.print(this.R);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.T);
        printWriter.print(" mHasMenu=");
        printWriter.println(false);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.S);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.X);
        if (this.J != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.J);
        }
        if (this.K != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.K);
        }
        if (this.M != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.M);
        }
        if (this.x != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.x);
        }
        if (this.t != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.t);
        }
        if (this.u != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.u);
        }
        if (this.v != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.v);
        }
        iq5 iq5VarR = this.y;
        if (iq5VarR == null) {
            wq5 wq5Var = this.J;
            iq5VarR = (wq5Var == null || (str2 = this.z) == null) ? null : wq5Var.c.r(str2);
        }
        if (iq5VarR != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(iq5VarR);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.A);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(s());
        if (m() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(m());
        }
        if (n() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(n());
        }
        if (t() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(t());
        }
        if (u() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(u());
        }
        if (this.V != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.V);
        }
        kq5 kq5Var = this.K;
        if ((kq5Var != null ? kq5Var.v : null) != null) {
            oj8.m0(this).j0(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.L + ":");
        this.L.v(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // defpackage.ns7
    public final ss7 h() {
        return this.d0;
    }

    public final hq5 i() {
        hq5 hq5Var = this.Y;
        if (hq5Var != null) {
            return hq5Var;
        }
        hq5 hq5Var2 = new hq5();
        Object obj = j0;
        hq5Var2.f = obj;
        hq5Var2.g = obj;
        hq5Var2.h = obj;
        hq5Var2.i = null;
        this.Y = hq5Var2;
        return hq5Var2;
    }

    public final iq5 j(String str) {
        return str.equals(this.w) ? this : this.L.c.s(str);
    }

    public final lq5 k() {
        kq5 kq5Var = this.K;
        if (kq5Var == null) {
            return null;
        }
        return kq5Var.u;
    }

    public final wq5 l() {
        if (this.K != null) {
            return this.L;
        }
        qp3.h(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    public final int m() {
        hq5 hq5Var = this.Y;
        if (hq5Var == null) {
            return 0;
        }
        return hq5Var.b;
    }

    public final int n() {
        hq5 hq5Var = this.Y;
        if (hq5Var == null) {
            return 0;
        }
        return hq5Var.c;
    }

    public final lq5 o() {
        kq5 kq5Var = this.K;
        if (kq5Var == null) {
            return null;
        }
        return kq5Var.y;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.U = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        lq5 lq5VarK = k();
        if (lq5VarK != null) {
            lq5VarK.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            qp3.h(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.U = true;
    }

    public final int p() {
        ds7 ds7Var = this.c0;
        return (ds7Var == ds7.t || this.M == null) ? ds7Var.ordinal() : Math.min(ds7Var.ordinal(), this.M.p());
    }

    public final iq5 q() {
        return this.M;
    }

    public final wq5 r() {
        wq5 wq5Var = this.J;
        if (wq5Var != null) {
            return wq5Var;
        }
        qp3.h(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    public final boolean s() {
        hq5 hq5Var = this.Y;
        if (hq5Var == null) {
            return false;
        }
        return hq5Var.a;
    }

    public final int t() {
        hq5 hq5Var = this.Y;
        if (hq5Var == null) {
            return 0;
        }
        return hq5Var.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.w);
        if (this.N != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.N));
        }
        if (this.P != null) {
            sb.append(" tag=");
            sb.append(this.P);
        }
        sb.append(")");
        return sb.toString();
    }

    public final int u() {
        hq5 hq5Var = this.Y;
        if (hq5Var == null) {
            return 0;
        }
        return hq5Var.e;
    }

    public final void v() {
        this.d0 = new ss7(this, true);
        this.g0 = new pq6(new bnd(this, new qs7(this, (byte) 21)), (byte) 28);
        this.f0 = null;
        ArrayList arrayList = this.h0;
        fq5 fq5Var = this.i0;
        if (arrayList.contains(fq5Var)) {
            return;
        }
        if (this.q < 0) {
            arrayList.add(fq5Var);
            return;
        }
        iq5 iq5Var = fq5Var.a;
        ((bnd) iq5Var.g0.t).a();
        bn1.A(iq5Var);
    }

    public final void w() {
        v();
        this.b0 = this.w;
        this.w = UUID.randomUUID().toString();
        this.C = false;
        this.D = false;
        this.E = false;
        this.F = false;
        this.G = false;
        this.I = 0;
        this.J = null;
        this.L = new wq5();
        this.K = null;
        this.N = 0;
        this.O = 0;
        this.P = null;
        this.Q = false;
        this.R = false;
    }

    public final boolean y() {
        return this.K != null && this.C;
    }

    public final boolean z() {
        if (this.Q) {
            return true;
        }
        if (this.J != null) {
            iq5 iq5Var = this.M;
            if (iq5Var == null ? false : iq5Var.z()) {
                return true;
            }
        }
        return false;
    }
}
