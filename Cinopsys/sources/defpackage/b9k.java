package defpackage;

import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class b9k implements rc {
    public static final AccelerateInterpolator y = new AccelerateInterpolator();
    public static final DecelerateInterpolator z = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public lv3 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public a9k i;
    public a9k j;
    public j27 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public g0j s;
    public boolean t;
    public boolean u;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final z8k v = new z8k(this, 0);
    public final z8k w = new z8k(this, 1);
    public final vmb x = new vmb((Object) this, (byte) 15);

    public b9k(Activity activity, boolean z2) {
        View decorView = activity.getWindow().getDecorView();
        f(decorView);
        if (z2) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z2) {
        e0j e0jVarK;
        e0j e0jVarK2;
        boolean z3 = this.q;
        if (z2) {
            if (!z3) {
                this.q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                n(false);
            }
        } else if (z3) {
            this.q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            n(false);
        }
        boolean zIsLaidOut = this.d.isLaidOut();
        lv3 lv3Var = this.e;
        if (!zIsLaidOut) {
            if (z2) {
                ((zph) lv3Var).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((zph) lv3Var).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z2) {
            zph zphVar = (zph) lv3Var;
            e0jVarK = dzi.a(zphVar.a);
            e0jVarK.a(0.0f);
            e0jVarK.c(100L);
            e0jVarK.d(new yph(zphVar, 4));
            e0jVarK2 = this.f.k(0, 200L);
        } else {
            zph zphVar2 = (zph) lv3Var;
            e0j e0jVarA = dzi.a(zphVar2.a);
            e0jVarA.a(1.0f);
            e0jVarA.c(200L);
            e0jVarA.d(new yph(zphVar2, 0));
            e0jVarK = this.f.k(8, 100L);
            e0jVarK2 = e0jVarA;
        }
        g0j g0jVar = new g0j();
        ArrayList arrayList = g0jVar.a;
        arrayList.add(e0jVarK);
        View view = (View) e0jVarK.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) e0jVarK2.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(e0jVarK2);
        g0jVar.b();
    }

    public final boolean b() {
        rph rphVar;
        lv3 lv3Var = this.e;
        if (lv3Var == null || (rphVar = ((zph) lv3Var).a.g0) == null || rphVar.t == null) {
            return false;
        }
        rph rphVar2 = ((zph) lv3Var).a.g0;
        zj9 zj9Var = rphVar2 == null ? null : rphVar2.t;
        if (zj9Var == null) {
            return true;
        }
        zj9Var.collapseActionView();
        return true;
    }

    public final void c(boolean z2) {
        if (z2 != this.l) {
            this.l = z2;
            ArrayList arrayList = this.m;
            if (arrayList.size() <= 0) {
                return;
            }
            arrayList.get(0).getClass();
            w46.o();
        }
    }

    public final int d() {
        return ((zph) this.e).b;
    }

    public final Context e() {
        if (this.b == null) {
            TypedValue typedValue = new TypedValue();
            this.a.getTheme().resolveAttribute(com.cinopsys.movieshows.R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.b = new ContextThemeWrapper(this.a, i);
            } else {
                this.b = this.a;
            }
        }
        return this.b;
    }

    public final void f(View view) {
        lv3 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.cinopsys.movieshows.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.cinopsys.movieshows.R.id.action_bar);
        if (callbackFindViewById instanceof lv3) {
            wrapper = (lv3) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.e = wrapper;
        this.f = (ActionBarContextView) view.findViewById(com.cinopsys.movieshows.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.cinopsys.movieshows.R.id.action_bar_container);
        this.d = actionBarContainer;
        lv3 lv3Var = this.e;
        if (lv3Var == null || this.f == null || actionBarContainer == null) {
            ds.r(b9k.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((zph) lv3Var).a.getContext();
        this.a = context;
        if ((((zph) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        j(context.getResources().getBoolean(com.cinopsys.movieshows.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.a.obtainStyledAttributes(null, ppc.a, com.cinopsys.movieshows.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.y) {
                ds.r("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.u = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = dzi.a;
            actionBarContainer2.setElevation(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void g() {
        j(this.a.getResources().getBoolean(com.cinopsys.movieshows.R.bool.abc_action_bar_embed_tabs));
    }

    public final boolean h(int i, KeyEvent keyEvent) {
        uj9 uj9Var;
        a9k a9kVar = this.i;
        if (a9kVar == null || (uj9Var = a9kVar.v) == null) {
            return false;
        }
        uj9Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return uj9Var.performShortcut(i, keyEvent, 0);
    }

    public final void i(boolean z2) {
        if (this.h) {
            return;
        }
        int i = z2 ? 4 : 0;
        zph zphVar = (zph) this.e;
        int i2 = zphVar.b;
        this.h = true;
        zphVar.a((i & 4) | (i2 & (-5)));
    }

    public final void j(boolean z2) {
        if (z2) {
            this.d.setTabContainer(null);
            ((zph) this.e).getClass();
        } else {
            ((zph) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((zph) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
    }

    public final void k(boolean z2) {
        g0j g0jVar;
        this.t = z2;
        if (z2 || (g0jVar = this.s) == null) {
            return;
        }
        g0jVar.a();
    }

    public final void l(CharSequence charSequence) {
        zph zphVar = (zph) this.e;
        if (zphVar.g) {
            return;
        }
        Toolbar toolbar = zphVar.a;
        zphVar.h = charSequence;
        if ((zphVar.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (zphVar.g) {
                dzi.i(toolbar.getRootView(), charSequence);
            }
        }
    }

    public final a9k m(j27 j27Var) {
        a9k a9kVar = this.i;
        if (a9kVar != null) {
            a9kVar.a();
        }
        this.c.setHideOnContentScrollEnabled(false);
        this.f.e();
        a9k a9kVar2 = new a9k(this, this.f.getContext(), j27Var);
        uj9 uj9Var = a9kVar2.v;
        uj9Var.z();
        try {
            boolean zD = ((gi) a9kVar2.w.t).d(a9kVar2, uj9Var);
            uj9Var.y();
            if (!zD) {
                return null;
            }
            this.i = a9kVar2;
            a9kVar2.i();
            this.f.c(a9kVar2);
            a(true);
            return a9kVar2;
        } catch (Throwable th) {
            uj9Var.y();
            throw th;
        }
    }

    public final void n(boolean z2) {
        boolean z3 = this.q || !this.p;
        boolean z4 = this.r;
        final vmb vmbVar = this.x;
        View view = this.g;
        if (!z3) {
            if (z4) {
                this.r = false;
                g0j g0jVar = this.s;
                if (g0jVar != null) {
                    g0jVar.a();
                }
                int i = this.n;
                z8k z8kVar = this.v;
                if (i != 0 || (!this.t && !z2)) {
                    z8kVar.c();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                g0j g0jVar2 = new g0j();
                float f = -this.d.getHeight();
                if (z2) {
                    int[] iArr = {0, 0};
                    this.d.getLocationInWindow(iArr);
                    f -= iArr[1];
                }
                e0j e0jVarA = dzi.a(this.d);
                e0jVarA.e(f);
                final View view2 = (View) e0jVarA.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(vmbVar != null ? new ValueAnimator.AnimatorUpdateListener(view2) { // from class: d0j
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            ((View) ((b9k) this.a.t).d.getParent()).invalidate();
                        }
                    } : null);
                }
                boolean z5 = g0jVar2.e;
                ArrayList arrayList = g0jVar2.a;
                if (!z5) {
                    arrayList.add(e0jVarA);
                }
                if (this.o && view != null) {
                    e0j e0jVarA2 = dzi.a(view);
                    e0jVarA2.e(f);
                    if (!g0jVar2.e) {
                        arrayList.add(e0jVarA2);
                    }
                }
                boolean z6 = g0jVar2.e;
                if (!z6) {
                    g0jVar2.c = y;
                }
                if (!z6) {
                    g0jVar2.b = 250L;
                }
                if (!z6) {
                    g0jVar2.d = z8kVar;
                }
                this.s = g0jVar2;
                g0jVar2.b();
                return;
            }
            return;
        }
        if (z4) {
            return;
        }
        this.r = true;
        g0j g0jVar3 = this.s;
        if (g0jVar3 != null) {
            g0jVar3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        z8k z8kVar2 = this.w;
        if (i2 == 0 && (this.t || z2)) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z2) {
                int[] iArr2 = {0, 0};
                this.d.getLocationInWindow(iArr2);
                f2 -= iArr2[1];
            }
            this.d.setTranslationY(f2);
            g0j g0jVar4 = new g0j();
            e0j e0jVarA3 = dzi.a(this.d);
            e0jVarA3.e(0.0f);
            final View view3 = (View) e0jVarA3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(vmbVar != null ? new ValueAnimator.AnimatorUpdateListener(view3) { // from class: d0j
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        ((View) ((b9k) this.a.t).d.getParent()).invalidate();
                    }
                } : null);
            }
            boolean z7 = g0jVar4.e;
            ArrayList arrayList2 = g0jVar4.a;
            if (!z7) {
                arrayList2.add(e0jVarA3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                e0j e0jVarA4 = dzi.a(view);
                e0jVarA4.e(0.0f);
                if (!g0jVar4.e) {
                    arrayList2.add(e0jVarA4);
                }
            }
            boolean z8 = g0jVar4.e;
            if (!z8) {
                g0jVar4.c = z;
            }
            if (!z8) {
                g0jVar4.b = 250L;
            }
            if (!z8) {
                g0jVar4.d = z8kVar2;
            }
            this.s = g0jVar4;
            g0jVar4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            z8kVar2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = dzi.a;
            actionBarOverlayLayout.requestApplyInsets();
        }
    }

    public b9k(Dialog dialog) {
        f(dialog.getWindow().getDecorView());
    }
}
