package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public class tw2 extends Dialog implements ns7, ioa, d6a, cnd {
    public ss7 q;
    public final pq6 t;
    public final cvg u;
    public final cvg v;

    public tw2(Context context, int i) {
        super(context, i);
        this.t = new pq6(new bnd(this, new qs7(this, (byte) 21)), (byte) 28);
        final byte b = 0;
        this.u = new cvg(new et5(this) { // from class: sw2
            public final /* synthetic */ tw2 t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() {
                byte b2 = b;
                tw2 tw2Var = this.t;
                switch (b2) {
                    case 0:
                        a84 a84Var = new a84();
                        tw2Var.getNavigationEventDispatcher().b(a84Var);
                        return a84Var;
                    default:
                        return new goa(new cf(tw2Var, (byte) 6));
                }
            }
        });
        final byte b2 = 1;
        this.v = new cvg(new et5(this) { // from class: sw2
            public final /* synthetic */ tw2 t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() {
                byte b3 = b2;
                tw2 tw2Var = this.t;
                switch (b3) {
                    case 0:
                        a84 a84Var = new a84();
                        tw2Var.getNavigationEventDispatcher().b(a84Var);
                        return a84Var;
                    default:
                        return new goa(new cf(tw2Var, (byte) 6));
                }
            }
        });
    }

    public static final void d(tw2 tw2Var) {
        super.onBackPressed();
    }

    public final ss7 a() {
        ss7 ss7Var = this.q;
        if (ss7Var != null) {
            return ss7Var;
        }
        ss7 ss7Var2 = new ss7(this, true);
        this.q = ss7Var2;
        return ss7Var2;
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        c();
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.ioa
    public final goa b() {
        return (goa) this.v.getValue();
    }

    public final void c() {
        Window window = getWindow();
        window.getClass();
        View decorView = window.getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        Window window2 = getWindow();
        window2.getClass();
        View decorView2 = window2.getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        window3.getClass();
        View decorView3 = window3.getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        Window window4 = getWindow();
        window4.getClass();
        View decorView4 = window4.getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
    }

    @Override // defpackage.cnd
    public final pq6 f() {
        return (pq6) this.t.u;
    }

    @Override // defpackage.d6a
    public final c6a getNavigationEventDispatcher() {
        return b().b().c;
    }

    @Override // defpackage.ns7
    public final ss7 h() {
        return a();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        ((a84) this.u.getValue()).a();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            goa goaVarB = b();
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            goaVarB.c(onBackInvokedDispatcher);
        }
        this.t.C(bundle);
        a().d(cs7.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        bundleOnSaveInstanceState.getClass();
        this.t.D(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        a().d(cs7.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        a().d(cs7.ON_DESTROY);
        this.q = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        view.getClass();
        c();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        c();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        c();
        super.setContentView(view, layoutParams);
    }
}
