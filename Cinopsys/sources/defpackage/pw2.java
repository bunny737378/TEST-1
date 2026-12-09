package defpackage;

import android.app.Application;
import android.app.PictureInPictureUiState;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import com.cinopsys.movieshows.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class pw2 extends ow2 implements wzi, q76, cnd, ioa, d6a, dh, ct5 {
    public final nw2 A;
    public final CopyOnWriteArrayList B;
    public final CopyOnWriteArrayList C;
    public final CopyOnWriteArrayList D;
    public final CopyOnWriteArrayList E;
    public final CopyOnWriteArrayList F;
    public final CopyOnWriteArrayList G;
    public final CopyOnWriteArrayList H;
    public boolean I;
    public boolean J;
    public final cvg K;
    public final cvg L;
    public final cvg M;
    public final u93 t;
    public final ai2 u;
    public final pq6 v;
    public uzi w;
    public final lw2 x;
    public final cvg y;
    public final AtomicInteger z;

    public pw2() {
        u93 u93Var = new u93();
        u93Var.b = new CopyOnWriteArraySet();
        this.t = u93Var;
        final byte b = 0;
        this.u = new ai2(new ew2(this, (byte) 0));
        bnd bndVar = new bnd(this, new qs7(this, (byte) 21));
        pq6 pq6Var = new pq6(bndVar, (byte) 28);
        this.v = pq6Var;
        this.x = new lw2(this);
        final byte b2 = 1;
        this.y = new cvg(new fw2(this, b2));
        this.z = new AtomicInteger();
        this.A = new nw2(this);
        this.B = new CopyOnWriteArrayList();
        this.C = new CopyOnWriteArrayList();
        this.D = new CopyOnWriteArrayList();
        this.E = new CopyOnWriteArrayList();
        this.F = new CopyOnWriteArrayList();
        this.G = new CopyOnWriteArrayList();
        this.H = new CopyOnWriteArrayList();
        this.K = new cvg(new fw2(this, (byte) 2));
        ss7 ss7Var = this.q;
        if (ss7Var == null) {
            ds.r("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
            throw null;
        }
        ss7Var.a(new ls7(this) { // from class: hw2
            public final /* synthetic */ pw2 t;

            {
                this.t = this;
            }

            @Override // defpackage.ls7
            public final void c(ns7 ns7Var, cs7 cs7Var) {
                Window window;
                View viewPeekDecorView;
                byte b3 = b;
                pw2 pw2Var = this.t;
                switch (b3) {
                    case 0:
                        if (cs7Var == cs7.ON_STOP && (window = pw2Var.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        if (cs7Var == cs7.ON_DESTROY) {
                            pw2Var.t.a = null;
                            if (!pw2Var.isChangingConfigurations()) {
                                pw2Var.e().a();
                            }
                            lw2 lw2Var = pw2Var.x;
                            pw2 pw2Var2 = lw2Var.v;
                            pw2Var2.getWindow().getDecorView().removeCallbacks(lw2Var);
                            pw2Var2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(lw2Var);
                        }
                        break;
                }
            }
        });
        this.q.a(new ls7(this) { // from class: hw2
            public final /* synthetic */ pw2 t;

            {
                this.t = this;
            }

            @Override // defpackage.ls7
            public final void c(ns7 ns7Var, cs7 cs7Var) {
                Window window;
                View viewPeekDecorView;
                byte b3 = b2;
                pw2 pw2Var = this.t;
                switch (b3) {
                    case 0:
                        if (cs7Var == cs7.ON_STOP && (window = pw2Var.getWindow()) != null && (viewPeekDecorView = window.peekDecorView()) != null) {
                            viewPeekDecorView.cancelPendingInputEvents();
                            break;
                        }
                        break;
                    default:
                        if (cs7Var == cs7.ON_DESTROY) {
                            pw2Var.t.a = null;
                            if (!pw2Var.isChangingConfigurations()) {
                                pw2Var.e().a();
                            }
                            lw2 lw2Var = pw2Var.x;
                            pw2 pw2Var2 = lw2Var.v;
                            pw2Var2.getWindow().getDecorView().removeCallbacks(lw2Var);
                            pw2Var2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(lw2Var);
                        }
                        break;
                }
            }
        });
        this.q.a(new a1d(this, b2));
        bndVar.a();
        bn1.A(this);
        ((pq6) pq6Var.u).H("android:support:activity-result", new iw2(this, b));
        j(new jw2(this, b));
        this.L = new cvg(new fw2(this, (byte) 3));
        this.M = new cvg(new fw2(this, (byte) 4));
    }

    public static final void i(goa goaVar, pw2 pw2Var, ns7 ns7Var, cs7 cs7Var) {
        if (cs7Var == cs7.ON_CREATE) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = pw2Var.getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            goaVar.c(onBackInvokedDispatcher);
        }
    }

    public static final void l(pw2 pw2Var) {
        try {
            super.onBackPressed();
        } catch (IllegalStateException e) {
            if (!e77.i(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e;
            }
        } catch (NullPointerException e2) {
            if (!e77.i(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e2;
            }
        }
    }

    @Override // defpackage.q76
    public final szi a() {
        return (szi) this.L.getValue();
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        k();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.x.a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.ioa
    public final goa b() {
        return (goa) this.M.getValue();
    }

    @Override // defpackage.q76
    public final x2a c() {
        x2a x2aVar = new x2a(0);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = x2aVar.a;
        if (application != null) {
            linkedHashMap.put(rzi.d, getApplication());
        }
        linkedHashMap.put(bn1.e, this);
        linkedHashMap.put(bn1.f, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(bn1.g, extras);
        }
        return x2aVar;
    }

    @Override // defpackage.dh
    public final nw2 d() {
        return this.A;
    }

    @Override // defpackage.wzi
    public final uzi e() {
        if (getApplication() == null) {
            ds.r("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        uzi uziVar = this.w;
        if (uziVar == null) {
            kw2 kw2Var = (kw2) getLastNonConfigurationInstance();
            if (kw2Var != null) {
                this.w = kw2Var.a;
            }
            uziVar = this.w;
            if (uziVar == null) {
                uziVar = new uzi();
                this.w = uziVar;
            }
        }
        uziVar.getClass();
        return uziVar;
    }

    @Override // defpackage.cnd
    public final pq6 f() {
        return (pq6) this.v.u;
    }

    @Override // defpackage.d6a
    public final c6a getNavigationEventDispatcher() {
        return b().b().c;
    }

    @Override // defpackage.ns7
    public final ss7 h() {
        return this.q;
    }

    public final void j(moa moaVar) {
        u93 u93Var = this.t;
        u93Var.getClass();
        pw2 pw2Var = (pw2) u93Var.a;
        if (pw2Var != null) {
            moaVar.a(pw2Var);
        }
        ((CopyOnWriteArraySet) u93Var.b).add(moaVar);
    }

    public final void k() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        decorView5.setTag(R.id.report_drawn, this);
        View decorView6 = getWindow().getDecorView();
        decorView6.getClass();
        decorView6.setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
    }

    public final zg m(final pg pgVar, final lg lgVar) {
        final nw2 nw2Var = this.A;
        nw2Var.getClass();
        final String str = "activity_rq#" + this.z.getAndIncrement();
        LinkedHashMap linkedHashMap = nw2Var.c;
        ss7 ss7Var = this.q;
        if (ss7Var.i.compareTo(ds7.v) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(this);
            ds7 ds7Var = ss7Var.i;
            sb.append(" is attempting to register while current state is ");
            sb.append(ds7Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString().toString());
        }
        nw2Var.d(str);
        yg ygVar = (yg) linkedHashMap.get(str);
        if (ygVar == null) {
            ygVar = new yg(ss7Var);
        }
        ls7 ls7Var = new ls7() { // from class: vg
            @Override // defpackage.ls7
            public final void c(ns7 ns7Var, cs7 cs7Var) {
                cs7 cs7Var2 = cs7.ON_START;
                nw2 nw2Var2 = nw2Var;
                String str2 = str;
                if (cs7Var2 != cs7Var) {
                    if (cs7.ON_STOP == cs7Var) {
                        nw2Var2.e.remove(str2);
                        return;
                    } else {
                        if (cs7.ON_DESTROY == cs7Var) {
                            nw2Var2.e(str2);
                            return;
                        }
                        return;
                    }
                }
                LinkedHashMap linkedHashMap2 = nw2Var2.e;
                Bundle bundle = nw2Var2.g;
                LinkedHashMap linkedHashMap3 = nw2Var2.f;
                lg lgVar2 = lgVar;
                linkedHashMap2.put(str2, new xg(lgVar2, pgVar));
                if (linkedHashMap3.containsKey(str2)) {
                    Object obj = linkedHashMap3.get(str2);
                    linkedHashMap3.remove(str2);
                    lgVar2.c(obj);
                }
                kg kgVar = (kg) bv3.y(bundle, str2, kg.class);
                if (kgVar != null) {
                    bundle.remove(str2);
                    lgVar2.c(new kg(kgVar.t, kgVar.q));
                }
            }
        };
        ygVar.a.a(ls7Var);
        ygVar.b.add(ls7Var);
        linkedHashMap.put(str, ygVar);
        return new zg(nw2Var, str, pgVar, (byte) 0);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.A.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        ((a84) this.K.getValue()).a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        Iterator it = this.B.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((r63) it.next()).accept(configuration);
        }
    }

    @Override // defpackage.ow2, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.v.C(bundle);
        u93 u93Var = this.t;
        u93Var.getClass();
        u93Var.a = this;
        Iterator it = ((CopyOnWriteArraySet) u93Var.b).iterator();
        while (it.hasNext()) {
            ((moa) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i = v9d.t;
        t9d.b(this);
        getPackageManager().hasSystemFeature("android.software.picture_in_picture");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.u.u).iterator();
        while (it.hasNext()) {
            ((qq5) it.next()).a.j();
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        menuItem.getClass();
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            Iterator it = ((CopyOnWriteArrayList) this.u.u).iterator();
            while (it.hasNext()) {
                if (((qq5) it.next()).a.o()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.I = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.I = false;
            Iterator it = this.E.iterator();
            it.getClass();
            while (it.hasNext()) {
                ((r63) it.next()).accept(new g2a(z, configuration));
            }
        } catch (Throwable th) {
            this.I = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Iterator it = this.D.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((r63) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        menu.getClass();
        Iterator it = ((CopyOnWriteArrayList) this.u.u).iterator();
        while (it.hasNext()) {
            ((qq5) it.next()).a.p();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.J = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.J = false;
            Iterator it = this.F.iterator();
            it.getClass();
            while (it.hasNext()) {
                ((r63) it.next()).accept(new xhb(z, configuration));
            }
        } catch (Throwable th) {
            this.J = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        pictureInPictureUiState.getClass();
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        er4 er4VarA = wm4.a(pictureInPictureUiState);
        Iterator it = this.G.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((r63) it.next()).accept(er4VarA);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.u.u).iterator();
        while (it.hasNext()) {
            ((qq5) it.next()).a.s();
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        if (this.A.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        kw2 kw2Var;
        uzi uziVar = this.w;
        if (uziVar == null && (kw2Var = (kw2) getLastNonConfigurationInstance()) != null) {
            uziVar = kw2Var.a;
        }
        if (uziVar == null) {
            return null;
        }
        kw2 kw2Var2 = new kw2();
        kw2Var2.a = uziVar;
        return kw2Var2;
    }

    @Override // defpackage.ow2, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        ss7 ss7Var = this.q;
        if (ss7Var != null) {
            ss7Var.getClass();
            ss7Var.g(ds7.u);
        }
        super.onSaveInstanceState(bundle);
        this.v.D(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.C.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((r63) it.next()).accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.H.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (d26.C()) {
                Trace.beginSection("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            ((bt5) this.y.getValue()).a();
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        k();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.x.a(decorView);
        super.setContentView(i);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        intent.getClass();
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        intent.getClass();
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        k();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.x.a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        k();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.x.a(decorView);
        super.setContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        if (this.I) {
            return;
        }
        Iterator it = this.E.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((r63) it.next()).accept(new g2a(z));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.J) {
            return;
        }
        Iterator it = this.F.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((r63) it.next()).accept(new xhb(z));
        }
    }
}
