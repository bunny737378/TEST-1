package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ContentFrameLayout;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class t70 extends k70 implements sj9, LayoutInflater.Factory2 {
    public static final rrf x0 = new rrf(0);
    public static final int[] y0 = {R.attr.windowBackground};
    public static final boolean z0 = !"robolectric".equals(Build.FINGERPRINT);
    public final Object B;
    public final Context C;
    public Window D;
    public o70 E;
    public b9k F;
    public ggg G;
    public CharSequence H;
    public ActionBarOverlayLayout I;
    public ztk J;
    public vjk K;
    public ke L;
    public ActionBarContextView M;
    public PopupWindow N;
    public m70 O;
    public boolean Q;
    public ViewGroup R;
    public TextView S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public boolean a0;
    public s70[] b0;
    public s70 c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public Configuration h0;
    public final int i0;
    public int j0;
    public int k0;
    public boolean l0;
    public p70 m0;
    public p70 n0;
    public boolean o0;
    public int p0;
    public boolean r0;
    public Rect s0;
    public Rect t0;
    public j90 u0;
    public OnBackInvokedDispatcher v0;
    public n70 w0;
    public e0j P = null;
    public final dt q0 = new dt(this, 1);

    public t70(Context context, Window window, d70 d70Var, Object obj) {
        y60 y60Var = null;
        this.i0 = -100;
        this.C = context;
        this.B = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (!(context instanceof y60)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    y60Var = (y60) context;
                    break;
                }
            }
            if (y60Var != null) {
                this.i0 = ((t70) y60Var.p()).i0;
            }
        }
        if (this.i0 == -100) {
            String name = this.B.getClass().getName();
            rrf rrfVar = x0;
            Integer num = (Integer) rrfVar.get(name);
            if (num != null) {
                this.i0 = num.intValue();
                rrfVar.remove(this.B.getClass().getName());
            }
        }
        if (window != null) {
            s(window);
        }
        w70.c();
    }

    public static qd8 t(Context context) {
        qd8 qd8Var;
        if (Build.VERSION.SDK_INT >= 33 || (qd8Var = k70.u) == null) {
            return null;
        }
        qd8 qd8VarA = qd8.a(context.getApplicationContext().getResources().getConfiguration().getLocales().toLanguageTags());
        qd8 qd8VarN = gk7.n(qd8Var, qd8VarA);
        return qd8VarN.c() ? qd8VarA : qd8VarN;
    }

    public static Configuration x(Context context, int i, qd8 qd8Var, Configuration configuration, boolean z) {
        int i2;
        if (i == 1) {
            i2 = 16;
        } else if (i != 2) {
            i2 = z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i2 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (qd8Var != null) {
            configuration2.setLocales(LocaleList.forLanguageTags(qd8Var.d()));
        }
        return configuration2;
    }

    public final void A() {
        ViewGroup viewGroup;
        if (this.Q) {
            return;
        }
        Context context = this.C;
        int[] iArr = ppc.j;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            ds.r("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        byte b = 1;
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            k(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            k(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            k(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            k(10);
        }
        this.Y = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        B();
        this.D.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.Z) {
            viewGroup = this.X ? (ViewGroup) layoutInflaterFrom.inflate(com.cinopsys.movieshows.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.cinopsys.movieshows.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.Y) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.cinopsys.movieshows.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.W = false;
            this.V = false;
        } else if (this.V) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.cinopsys.movieshows.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new ea3(context, typedValue.resourceId) : context).inflate(com.cinopsys.movieshows.R.layout.abc_screen_toolbar, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(com.cinopsys.movieshows.R.id.decor_content_parent);
            this.I = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.D.getCallback());
            if (this.W) {
                this.I.l(109);
            }
            if (this.T) {
                this.I.l(2);
            }
            if (this.U) {
                this.I.l(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            StringBuilder sb = new StringBuilder("AppCompat does not support the current theme features: { windowActionBar: ");
            sb.append(this.V);
            sb.append(", windowActionBarOverlay: ");
            sb.append(this.W);
            sb.append(", android:windowIsFloating: ");
            sb.append(this.Y);
            sb.append(", windowActionModeOverlay: ");
            sb.append(this.X);
            sb.append(", windowNoTitle: ");
            ds.i(lra.r(sb, this.Z, " }"));
            return;
        }
        vgl vglVar = new vgl(this, b);
        WeakHashMap weakHashMap = dzi.a;
        wyi.c(viewGroup, vglVar);
        if (this.I == null) {
            this.S = (TextView) viewGroup.findViewById(com.cinopsys.movieshows.R.id.title);
        }
        boolean z = r0j.a;
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException e) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.cinopsys.movieshows.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.D.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.D.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new ehd(this));
        this.R = viewGroup;
        Object obj = this.B;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.H;
        if (!TextUtils.isEmpty(title)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.I;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(title);
            } else {
                b9k b9kVar = this.F;
                if (b9kVar != null) {
                    b9kVar.l(title);
                } else {
                    TextView textView = this.S;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.R.findViewById(R.id.content);
        View decorView = this.D.getDecorView();
        contentFrameLayout2.y.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.Q = true;
        s70 s70VarC = C(0);
        if (this.g0 || s70VarC.h != null) {
            return;
        }
        E(108);
    }

    public final void B() {
        if (this.D == null) {
            Object obj = this.B;
            if (obj instanceof Activity) {
                s(((Activity) obj).getWindow());
            }
        }
        if (this.D != null) {
            return;
        }
        ds.r("We have not been given a Window");
    }

    public final s70 C(int i) {
        s70[] s70VarArr = this.b0;
        if (s70VarArr == null || s70VarArr.length <= i) {
            s70[] s70VarArr2 = new s70[i + 1];
            if (s70VarArr != null) {
                System.arraycopy(s70VarArr, 0, s70VarArr2, 0, s70VarArr.length);
            }
            this.b0 = s70VarArr2;
            s70VarArr = s70VarArr2;
        }
        s70 s70Var = s70VarArr[i];
        if (s70Var != null) {
            return s70Var;
        }
        s70 s70Var2 = new s70();
        s70Var2.a = i;
        s70Var2.n = false;
        s70VarArr[i] = s70Var2;
        return s70Var2;
    }

    public final void D() {
        b9k b9kVar;
        A();
        if (this.V && (b9kVar = this.F) == null) {
            Object obj = this.B;
            if (obj instanceof Activity) {
                b9kVar = new b9k((Activity) obj, this.W);
                this.F = b9kVar;
            } else if (obj instanceof Dialog) {
                b9kVar = new b9k((Dialog) obj);
                this.F = b9kVar;
            }
            if (b9kVar != null) {
                b9kVar.i(this.r0);
            }
        }
    }

    public final void E(int i) {
        this.p0 |= 1 << i;
        if (this.o0) {
            return;
        }
        View decorView = this.D.getDecorView();
        WeakHashMap weakHashMap = dzi.a;
        decorView.postOnAnimation(this.q0);
        this.o0 = true;
    }

    public final int F(Context context, int i) {
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            ds.r("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return 0;
                        }
                        p70 p70Var = this.n0;
                        if (p70Var == null) {
                            p70Var = new p70(this, context);
                            this.n0 = p70Var;
                        }
                        return p70Var.v();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    p70 p70Var2 = this.m0;
                    if (p70Var2 == null) {
                        p70Var2 = new p70(this, w1.U(context));
                        this.m0 = p70Var2;
                    }
                    return p70Var2.v();
                }
            }
            return i;
        }
        return -1;
    }

    public final boolean G() {
        boolean z = this.d0;
        this.d0 = false;
        s70 s70VarC = C(0);
        if (!s70VarC.m) {
            ke keVar = this.L;
            if (keVar != null) {
                keVar.a();
                return true;
            }
            D();
            b9k b9kVar = this.F;
            if (b9kVar == null || !b9kVar.b()) {
                return false;
            }
        } else if (!z) {
            w(s70VarC, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x018e  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    public final void H(s70 s70Var, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        boolean z = s70Var.m;
        int i2 = s70Var.a;
        if (z || this.g0) {
            return;
        }
        Context context = this.C;
        if (i2 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.D.getCallback();
        if (callback != null && !callback.onMenuOpened(i2, s70Var.h)) {
            w(s70Var, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || !J(s70Var, keyEvent)) {
            return;
        }
        r70 r70Var = s70Var.e;
        if (r70Var != null) {
            boolean z2 = s70Var.n;
            if (!z2) {
                View view = s70Var.g;
                i = (view == null || (layoutParams = view.getLayoutParams()) == null || layoutParams.width != -1) ? -2 : -1;
            } else if (z2 && r70Var.getChildCount() > 0) {
                s70Var.e.removeAllViews();
            }
            s70Var.l = false;
            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
            layoutParams2.gravity = s70Var.c;
            layoutParams2.windowAnimations = s70Var.d;
            windowManager.addView(s70Var.e, layoutParams2);
            s70Var.m = true;
            if (i2 == 0) {
                L();
                return;
            }
            return;
        }
        D();
        b9k b9kVar = this.F;
        Context contextE = b9kVar != null ? b9kVar.e() : null;
        if (contextE != null) {
            context = contextE;
        }
        TypedValue typedValue = new TypedValue();
        Resources.Theme themeNewTheme = context.getResources().newTheme();
        themeNewTheme.setTo(context.getTheme());
        themeNewTheme.resolveAttribute(com.cinopsys.movieshows.R.attr.actionBarPopupTheme, typedValue, true);
        int i3 = typedValue.resourceId;
        if (i3 != 0) {
            themeNewTheme.applyStyle(i3, true);
        }
        themeNewTheme.resolveAttribute(com.cinopsys.movieshows.R.attr.panelMenuListTheme, typedValue, true);
        int i4 = typedValue.resourceId;
        if (i4 != 0) {
            themeNewTheme.applyStyle(i4, true);
        } else {
            themeNewTheme.applyStyle(com.cinopsys.movieshows.R.style.Theme_AppCompat_CompactMenu, true);
        }
        ea3 ea3Var = new ea3(context, 0);
        ea3Var.getTheme().setTo(themeNewTheme);
        s70Var.j = ea3Var;
        TypedArray typedArrayObtainStyledAttributes = ea3Var.obtainStyledAttributes(ppc.j);
        s70Var.b = typedArrayObtainStyledAttributes.getResourceId(86, 0);
        s70Var.d = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        s70Var.e = new r70(this, s70Var.j);
        s70Var.c = (byte) 81;
        View view2 = s70Var.g;
        if (view2 == null) {
            if (s70Var.h != null) {
                vjk vjkVar = this.K;
                if (vjkVar == null) {
                    vjkVar = new vjk(this);
                    this.K = vjkVar;
                }
                if (s70Var.i == null) {
                    v48 v48Var = new v48(s70Var.j);
                    s70Var.i = v48Var;
                    v48Var.f(vjkVar);
                    s70Var.h.b(s70Var.i);
                }
                View view3 = (View) s70Var.i.g(s70Var.e);
                s70Var.f = view3;
                if (view3 != null) {
                }
            }
            s70Var.n = true;
        }
        s70Var.f = view2;
        if (s70Var.g != null || s70Var.i.b().getCount() > 0) {
            ViewGroup.LayoutParams layoutParams3 = s70Var.f.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            s70Var.e.setBackgroundResource(s70Var.b);
            ViewParent parent = s70Var.f.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(s70Var.f);
            }
            s70Var.e.addView(s70Var.f, layoutParams3);
            if (!s70Var.f.hasFocus()) {
                s70Var.f.requestFocus();
            }
            s70Var.l = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
            layoutParams4.gravity = s70Var.c;
            layoutParams4.windowAnimations = s70Var.d;
            windowManager.addView(s70Var.e, layoutParams4);
            s70Var.m = true;
            if (i2 == 0) {
                L();
                return;
            }
            return;
        }
        s70Var.n = true;
    }

    public final boolean I(s70 s70Var, int i, KeyEvent keyEvent) {
        uj9 uj9Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((s70Var.k || J(s70Var, keyEvent)) && (uj9Var = s70Var.h) != null) {
            return uj9Var.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0108  */
    /* JADX WARN: Code duplicated, block: B:80:0x0119  */
    /* JADX WARN: Code duplicated, block: B:86:0x012a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x012c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0131  */
    /* JADX WARN: Code duplicated, block: B:91:0x013c  */
    /* JADX WARN: Code duplicated, block: B:92:0x013e  */
    public final boolean J(s70 s70Var, KeyEvent keyEvent) {
        Resources.Theme themeNewTheme;
        ActionBarOverlayLayout actionBarOverlayLayout;
        ActionBarOverlayLayout actionBarOverlayLayout2;
        Bundle bundle;
        int deviceId;
        boolean z;
        ActionBarOverlayLayout actionBarOverlayLayout3;
        ActionBarOverlayLayout actionBarOverlayLayout4;
        if (!this.g0) {
            boolean z2 = s70Var.k;
            int i = s70Var.a;
            if (z2) {
                return true;
            }
            s70 s70Var2 = this.c0;
            if (s70Var2 != null && s70Var2 != s70Var) {
                w(s70Var2, false);
            }
            Window.Callback callback = this.D.getCallback();
            if (callback != null) {
                s70Var.g = callback.onCreatePanelView(i);
            }
            boolean z3 = i == 0 || i == 108;
            if (z3 && (actionBarOverlayLayout4 = this.I) != null) {
                actionBarOverlayLayout4.r();
            }
            if (s70Var.g == null) {
                uj9 uj9Var = s70Var.h;
                if (uj9Var != null) {
                    if (s70Var.o) {
                    }
                    s70Var.h.z();
                    bundle = s70Var.p;
                    if (bundle != null) {
                        s70Var.h.t(bundle);
                        s70Var.p = null;
                    }
                    if (!callback.onPreparePanel(0, s70Var.g, s70Var.h)) {
                        if (z3 && (actionBarOverlayLayout3 = this.I) != null) {
                            actionBarOverlayLayout3.q(null, this.J);
                        }
                        s70Var.h.y();
                        return false;
                    }
                    if (keyEvent != null) {
                        deviceId = keyEvent.getDeviceId();
                    } else {
                        deviceId = -1;
                    }
                    if (KeyCharacterMap.load(deviceId).getKeyboardType() != 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    s70Var.h.setQwertyMode(z);
                    s70Var.h.y();
                } else {
                    Context context = this.C;
                    if ((i == 0 || i == 108) && this.I != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(com.cinopsys.movieshows.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            themeNewTheme.resolveAttribute(com.cinopsys.movieshows.R.attr.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme.resolveAttribute(com.cinopsys.movieshows.R.attr.actionBarWidgetTheme, typedValue, true);
                            themeNewTheme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (themeNewTheme == null) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                            }
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                        }
                        if (themeNewTheme != null) {
                            ea3 ea3Var = new ea3(context, 0);
                            ea3Var.getTheme().setTo(themeNewTheme);
                            context = ea3Var;
                        }
                    }
                    uj9 uj9Var2 = new uj9(context);
                    uj9Var2.v(this);
                    uj9 uj9Var3 = s70Var.h;
                    if (uj9Var2 != uj9Var3) {
                        if (uj9Var3 != null) {
                            uj9Var3.s(s70Var.i);
                        }
                        s70Var.h = uj9Var2;
                        v48 v48Var = s70Var.i;
                        if (v48Var != null) {
                            uj9Var2.b(v48Var);
                        }
                    }
                    uj9Var = s70Var.h;
                    if (uj9Var != null) {
                    }
                }
                if (z3 && (actionBarOverlayLayout2 = this.I) != null) {
                    ztk ztkVar = this.J;
                    if (ztkVar == null) {
                        ztkVar = new ztk((Object) this, (byte) 5);
                        this.J = ztkVar;
                    }
                    actionBarOverlayLayout2.q(uj9Var, ztkVar);
                }
                s70Var.h.z();
                if (callback.onCreatePanelMenu(i, s70Var.h)) {
                    s70Var.o = false;
                    s70Var.h.z();
                    bundle = s70Var.p;
                    if (bundle != null) {
                        s70Var.h.t(bundle);
                        s70Var.p = null;
                    }
                    if (!callback.onPreparePanel(0, s70Var.g, s70Var.h)) {
                        if (z3) {
                            actionBarOverlayLayout3.q(null, this.J);
                        }
                        s70Var.h.y();
                        return false;
                    }
                    if (keyEvent != null) {
                        deviceId = keyEvent.getDeviceId();
                    } else {
                        deviceId = -1;
                    }
                    if (KeyCharacterMap.load(deviceId).getKeyboardType() != 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    s70Var.h.setQwertyMode(z);
                    s70Var.h.y();
                } else {
                    uj9 uj9Var4 = s70Var.h;
                    if (uj9Var4 != null) {
                        if (uj9Var4 != null) {
                            uj9Var4.s(s70Var.i);
                        }
                        s70Var.h = null;
                    }
                    if (z3 && (actionBarOverlayLayout = this.I) != null) {
                        actionBarOverlayLayout.q(null, this.J);
                    }
                }
            }
            s70Var.k = true;
            s70Var.l = false;
            this.c0 = s70Var;
            return true;
        }
        return false;
    }

    public final void K() {
        if (this.Q) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void L() {
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.v0 != null && (C(0).m || this.L != null)) {
                z = true;
            }
            n70 n70Var = this.w0;
            if (z) {
                if (n70Var == null) {
                    this.w0 = i70.l(this.v0, this);
                }
            } else if (n70Var != null) {
                i70.o(this.v0, n70Var);
                this.w0 = null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0029  */
    @Override // defpackage.sj9
    public final boolean b(uj9 uj9Var, MenuItem menuItem) {
        s70 s70Var;
        Window.Callback callback = this.D.getCallback();
        if (callback != null && !this.g0) {
            uj9 uj9VarL = uj9Var.l();
            s70[] s70VarArr = this.b0;
            int length = s70VarArr != null ? s70VarArr.length : 0;
            for (int i = 0; i < length; i++) {
                s70Var = s70VarArr[i];
                if (s70Var != null && s70Var.h == uj9VarL) {
                    if (s70Var != null) {
                        return callback.onMenuItemSelected(s70Var.a, menuItem);
                    }
                }
            }
            s70Var = null;
            if (s70Var != null) {
                return callback.onMenuItemSelected(s70Var.a, menuItem);
            }
        }
        return false;
    }

    @Override // defpackage.k70
    public final void e() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.C);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof t70) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // defpackage.sj9
    public final void g(uj9 uj9Var) {
        ActionBarOverlayLayout actionBarOverlayLayout = this.I;
        if (actionBarOverlayLayout == null || !actionBarOverlayLayout.b() || (ViewConfiguration.get(this.C).hasPermanentMenuKey() && !this.I.m())) {
            s70 s70VarC = C(0);
            s70VarC.n = true;
            w(s70VarC, false);
            H(s70VarC, null);
            return;
        }
        Window.Callback callback = this.D.getCallback();
        if (this.I.n()) {
            this.I.j();
            if (this.g0) {
                return;
            }
            callback.onPanelClosed(108, C(0).h);
            return;
        }
        if (callback == null || this.g0) {
            return;
        }
        if (this.o0 && (this.p0 & 1) != 0) {
            View decorView = this.D.getDecorView();
            dt dtVar = this.q0;
            decorView.removeCallbacks(dtVar);
            dtVar.run();
        }
        s70 s70VarC2 = C(0);
        uj9 uj9Var2 = s70VarC2.h;
        if (uj9Var2 == null || s70VarC2.o || !callback.onPreparePanel(0, s70VarC2.g, uj9Var2)) {
            return;
        }
        callback.onMenuOpened(108, s70VarC2.h);
        this.I.s();
    }

    @Override // defpackage.k70
    public final void h() {
        String strB;
        this.e0 = true;
        r(false, true);
        B();
        Object obj = this.B;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strB = e77.B(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                strB = null;
            }
            if (strB != null) {
                b9k b9kVar = this.F;
                if (b9kVar == null) {
                    this.r0 = true;
                } else {
                    b9kVar.i(true);
                }
            }
            synchronized (k70.z) {
                k70.j(this);
                k70.y.add(new WeakReference(this));
            }
        }
        this.h0 = new Configuration(this.C.getResources().getConfiguration());
        this.f0 = true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    @Override // defpackage.k70
    public final void i() {
        if (this.B instanceof Activity) {
            synchronized (k70.z) {
                k70.j(this);
            }
        }
        if (this.o0) {
            this.D.getDecorView().removeCallbacks(this.q0);
        }
        this.g0 = true;
        if (this.i0 != -100) {
            Object obj = this.B;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                x0.put(this.B.getClass().getName(), Integer.valueOf(this.i0));
            } else {
                x0.remove(this.B.getClass().getName());
            }
        } else {
            x0.remove(this.B.getClass().getName());
        }
        p70 p70Var = this.m0;
        if (p70Var != null) {
            p70Var.d();
        }
        p70 p70Var2 = this.n0;
        if (p70Var2 != null) {
            p70Var2.d();
        }
    }

    @Override // defpackage.k70
    public final boolean k(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.Z && i == 108) {
            return false;
        }
        if (this.V && i == 1) {
            this.V = false;
        }
        if (i == 1) {
            K();
            this.Z = true;
            return true;
        }
        if (i == 2) {
            K();
            this.T = true;
            return true;
        }
        if (i == 5) {
            K();
            this.U = true;
            return true;
        }
        if (i == 10) {
            K();
            this.X = true;
            return true;
        }
        if (i == 108) {
            K();
            this.V = true;
            return true;
        }
        if (i != 109) {
            return this.D.requestFeature(i);
        }
        K();
        this.W = true;
        return true;
    }

    @Override // defpackage.k70
    public final void l(int i) {
        A();
        ViewGroup viewGroup = (ViewGroup) this.R.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.C).inflate(i, viewGroup);
        this.E.a(this.D.getCallback());
    }

    @Override // defpackage.k70
    public final void m(View view) {
        A();
        ViewGroup viewGroup = (ViewGroup) this.R.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.E.a(this.D.getCallback());
    }

    @Override // defpackage.k70
    public final void n(View view, ViewGroup.LayoutParams layoutParams) {
        A();
        ViewGroup viewGroup = (ViewGroup) this.R.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.E.a(this.D.getCallback());
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View g80Var;
        j90 j90Var = this.u0;
        View view2 = null;
        if (j90Var == null) {
            int[] iArr = ppc.j;
            Context context2 = this.C;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = typedArrayObtainStyledAttributes.getString(116);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                j90Var = new j90();
                this.u0 = j90Var;
            } else {
                try {
                    j90Var = (j90) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                    this.u0 = j90Var;
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    j90Var = new j90();
                    this.u0 = j90Var;
                }
            }
        }
        j90Var.getClass();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, ppc.x, 0, 0);
        byte b = 4;
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes2.recycle();
        Context ea3Var = (resourceId == 0 || ((context instanceof ea3) && ((ea3) context).a == resourceId)) ? context : new ea3(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                b = !str.equals("RatingBar") ? (byte) -1 : (byte) 0;
                break;
            case -1455429095:
                b = !str.equals("CheckedTextView") ? (byte) -1 : (byte) 1;
                break;
            case -1346021293:
                b = !str.equals("MultiAutoCompleteTextView") ? (byte) -1 : (byte) 2;
                break;
            case -938935918:
                b = !str.equals("TextView") ? (byte) -1 : (byte) 3;
                break;
            case -937446323:
                if (!str.equals("ImageButton")) {
                    b = -1;
                }
                break;
            case -658531749:
                b = !str.equals("SeekBar") ? (byte) -1 : (byte) 5;
                break;
            case -339785223:
                b = !str.equals("Spinner") ? (byte) -1 : (byte) 6;
                break;
            case 776382189:
                b = !str.equals("RadioButton") ? (byte) -1 : (byte) 7;
                break;
            case 799298502:
                b = !str.equals("ToggleButton") ? (byte) -1 : (byte) 8;
                break;
            case 1125864064:
                b = !str.equals("ImageView") ? (byte) -1 : (byte) 9;
                break;
            case 1413872058:
                b = !str.equals("AutoCompleteTextView") ? (byte) -1 : (byte) 10;
                break;
            case 1601505219:
                b = !str.equals("CheckBox") ? (byte) -1 : (byte) 11;
                break;
            case 1666676343:
                b = !str.equals("EditText") ? (byte) -1 : (byte) 12;
                break;
            case 2001146706:
                b = !str.equals("Button") ? (byte) -1 : (byte) 13;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                g80Var = new g80(ea3Var, attributeSet);
                break;
            case 1:
                g80Var = new f70(ea3Var, attributeSet);
                break;
            case 2:
                g80Var = new d80(ea3Var, attributeSet);
                break;
            case 3:
                g80Var = new d90(ea3Var, attributeSet);
                break;
            case 4:
                g80Var = new a80(ea3Var, attributeSet);
                break;
            case 5:
                g80Var = new h80(ea3Var, attributeSet);
                break;
            case 6:
                g80Var = new s80(ea3Var, attributeSet);
                break;
            case 7:
                g80Var = new f80(ea3Var, attributeSet);
                break;
            case 8:
                g80Var = new h90(ea3Var, attributeSet);
                break;
            case 9:
                g80Var = new b80(ea3Var, attributeSet);
                break;
            case 10:
                g80Var = new z60(ea3Var, attributeSet);
                break;
            case 11:
                g80Var = new e70(ea3Var, attributeSet);
                break;
            case 12:
                g80Var = new y70(ea3Var, attributeSet);
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                g80Var = new c70(ea3Var, attributeSet);
                break;
            default:
                g80Var = null;
                break;
        }
        if (g80Var == null && context != ea3Var) {
            Object[] objArr = j90Var.a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = ea3Var;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i = 0;
                    while (true) {
                        String[] strArr = j90.g;
                        if (i < 3) {
                            View viewA = j90Var.a(ea3Var, str, strArr[i]);
                            if (viewA != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewA;
                            } else {
                                i++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View viewA2 = j90Var.a(ea3Var, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewA2;
                }
            } catch (Exception unused) {
                objArr[0] = null;
                objArr[1] = null;
            } catch (Throwable th2) {
                objArr[0] = null;
                objArr[1] = null;
                throw th2;
            }
            g80Var = view2;
        }
        if (g80Var != null) {
            Context context3 = g80Var.getContext();
            if ((context3 instanceof ContextWrapper) && g80Var.hasOnClickListeners()) {
                TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, j90.c);
                String string2 = typedArrayObtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    g80Var.setOnClickListener(new i90(g80Var, string2));
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray typedArrayObtainStyledAttributes4 = ea3Var.obtainStyledAttributes(attributeSet, j90.d);
                if (typedArrayObtainStyledAttributes4.hasValue(0)) {
                    boolean z = typedArrayObtainStyledAttributes4.getBoolean(0, false);
                    WeakHashMap weakHashMap = dzi.a;
                    new syi((byte) 3).b(g80Var, Boolean.valueOf(z));
                }
                typedArrayObtainStyledAttributes4.recycle();
                TypedArray typedArrayObtainStyledAttributes5 = ea3Var.obtainStyledAttributes(attributeSet, j90.e);
                if (typedArrayObtainStyledAttributes5.hasValue(0)) {
                    dzi.i(g80Var, typedArrayObtainStyledAttributes5.getString(0));
                }
                typedArrayObtainStyledAttributes5.recycle();
                TypedArray typedArrayObtainStyledAttributes6 = ea3Var.obtainStyledAttributes(attributeSet, j90.f);
                if (typedArrayObtainStyledAttributes6.hasValue(0)) {
                    boolean z2 = typedArrayObtainStyledAttributes6.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = dzi.a;
                    new syi((byte) 0).b(g80Var, Boolean.valueOf(z2));
                }
                typedArrayObtainStyledAttributes6.recycle();
            }
        }
        return g80Var;
    }

    @Override // defpackage.k70
    public final void p(CharSequence charSequence) {
        this.H = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = this.I;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        b9k b9kVar = this.F;
        if (b9kVar != null) {
            b9kVar.l(charSequence);
            return;
        }
        TextView textView = this.S;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00f8  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean r(boolean z, boolean z2) {
        int i;
        boolean z3;
        if (this.g0) {
            return false;
        }
        int i2 = this.i0;
        if (i2 == -100) {
            i2 = k70.t;
        }
        Context context = this.C;
        int iF = F(context, i2);
        int i3 = Build.VERSION.SDK_INT;
        qd8 qd8VarT = i3 < 33 ? t(context) : null;
        if (!z2 && qd8VarT != null) {
            qd8VarT = qd8.a(context.getResources().getConfiguration().getLocales().toLanguageTags());
        }
        Configuration configurationX = x(context, iF, qd8VarT, null, false);
        boolean z4 = this.l0;
        boolean z5 = true;
        Object obj = this.B;
        if (z4 || !(obj instanceof Activity)) {
            this.l0 = true;
            i = this.k0;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i = 0;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj.getClass()), i3 >= 29 ? 269221888 : 786432);
                    if (activityInfo != null) {
                        this.k0 = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e);
                    this.k0 = 0;
                }
                this.l0 = true;
                i = this.k0;
            }
        }
        Configuration configuration = this.h0;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i4 = configuration.uiMode & 48;
        int i5 = configurationX.uiMode & 48;
        qd8 qd8VarA = qd8.a(configuration.getLocales().toLanguageTags());
        qd8 qd8VarA2 = qd8VarT == null ? null : qd8.a(configurationX.getLocales().toLanguageTags());
        int i6 = i4 != i5 ? 512 : 0;
        if (qd8VarA2 != null && !qd8VarA.equals(qd8VarA2)) {
            i6 |= 8196;
        }
        if (((~i) & i6) != 0 && z && this.e0 && ((z0 || this.f0) && (obj instanceof Activity))) {
            Activity activity = (Activity) obj;
            if (activity.isChild()) {
                z3 = false;
            } else {
                if (Build.VERSION.SDK_INT >= 31 && (i6 & 8192) != 0) {
                    activity.getWindow().getDecorView().setLayoutDirection(configurationX.getLayoutDirection());
                }
                df.s(activity);
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (z3 || i6 == 0) {
            z5 = z3;
        } else {
            boolean z6 = (i & i6) == i6;
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = i5 | (resources.getConfiguration().uiMode & (-49));
            if (qd8VarA2 != null) {
                configuration2.setLocales(LocaleList.forLanguageTags(qd8VarA2.d()));
            }
            resources.updateConfiguration(configuration2, null);
            if (Build.VERSION.SDK_INT < 26) {
                fcb.C(resources);
            }
            int i7 = this.j0;
            if (i7 != 0) {
                context.setTheme(i7);
                context.getTheme().applyStyle(this.j0, true);
            }
            if (z6 && (obj instanceof Activity)) {
                Activity activity2 = (Activity) obj;
                if (activity2 instanceof ns7) {
                    if (((ns7) activity2).h().i.compareTo(ds7.u) >= 0) {
                        activity2.onConfigurationChanged(configuration2);
                        this.D.getDecorView().dispatchConfigurationChanged(configuration2);
                    }
                } else if (this.f0 && !this.g0) {
                    activity2.onConfigurationChanged(configuration2);
                    this.D.getDecorView().dispatchConfigurationChanged(configuration2);
                }
            }
        }
        if (qd8VarA2 != null) {
            LocaleList.setDefault(LocaleList.forLanguageTags(qd8.a(context.getResources().getConfiguration().getLocales().toLanguageTags()).d()));
        }
        p70 p70Var = this.m0;
        if (i2 == 0) {
            if (p70Var == null) {
                p70Var = new p70(this, w1.U(context));
                this.m0 = p70Var;
            }
            p70Var.t();
        } else if (p70Var != null) {
            p70Var.d();
        }
        p70 p70Var2 = this.n0;
        if (i2 == 3) {
            if (p70Var2 == null) {
                p70Var2 = new p70(this, context);
                this.n0 = p70Var2;
            }
            p70Var2.t();
        } else if (p70Var2 != null) {
            p70Var2.d();
        }
        return z5;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    public final void s(Window window) {
        Drawable drawableE;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        n70 n70Var;
        int resourceId;
        if (this.D != null) {
            ds.r("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof o70) {
            ds.r("AppCompat has already installed itself into the Window");
            return;
        }
        o70 o70Var = new o70(this, callback);
        this.E = o70Var;
        window.setCallback(o70Var);
        Context context = this.C;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, y0);
        if (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawableE = null;
        } else {
            w70 w70VarA = w70.a();
            synchronized (w70VarA) {
                drawableE = w70VarA.a.e(context, resourceId, true);
            }
        }
        if (drawableE != null) {
            window.setBackgroundDrawable(drawableE);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.D = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.v0) != null) {
            return;
        }
        Object obj = this.B;
        if (onBackInvokedDispatcher != null && (n70Var = this.w0) != null) {
            i70.o(onBackInvokedDispatcher, n70Var);
            this.w0 = null;
        }
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.v0 = i70.c(activity);
            } else {
                this.v0 = null;
            }
        } else {
            this.v0 = null;
        }
        L();
    }

    public final void u(int i, s70 s70Var, uj9 uj9Var) {
        if (uj9Var == null) {
            if (s70Var == null && i >= 0) {
                s70[] s70VarArr = this.b0;
                if (i < s70VarArr.length) {
                    s70Var = s70VarArr[i];
                }
            }
            if (s70Var != null) {
                uj9Var = s70Var.h;
            }
        }
        if ((s70Var == null || s70Var.m) && !this.g0) {
            o70 o70Var = this.E;
            Window.Callback callback = this.D.getCallback();
            o70Var.getClass();
            try {
                o70Var.v = true;
                callback.onPanelClosed(i, uj9Var);
            } finally {
                o70Var.v = false;
            }
        }
    }

    public final void v(uj9 uj9Var) {
        if (this.a0) {
            return;
        }
        this.a0 = true;
        this.I.c();
        Window.Callback callback = this.D.getCallback();
        if (callback != null && !this.g0) {
            callback.onPanelClosed(108, uj9Var);
        }
        this.a0 = false;
    }

    public final void w(s70 s70Var, boolean z) {
        r70 r70Var;
        ActionBarOverlayLayout actionBarOverlayLayout;
        if (z && s70Var.a == 0 && (actionBarOverlayLayout = this.I) != null && actionBarOverlayLayout.n()) {
            v(s70Var.h);
            return;
        }
        WindowManager windowManager = (WindowManager) this.C.getSystemService("window");
        if (windowManager != null && s70Var.m && (r70Var = s70Var.e) != null) {
            windowManager.removeView(r70Var);
            if (z) {
                u(s70Var.a, s70Var, null);
            }
        }
        s70Var.k = false;
        s70Var.l = false;
        s70Var.m = false;
        s70Var.f = null;
        s70Var.n = true;
        if (this.c0 == s70Var) {
            this.c0 = null;
        }
        if (s70Var.a == 0) {
            L();
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0048 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x004a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    /* JADX WARN: Code duplicated, block: B:28:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0066  */
    /* JADX WARN: Code duplicated, block: B:35:0x006a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x006c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f4 A[RETURN] */
    public final boolean y(KeyEvent keyEvent) {
        View decorView;
        int keyCode;
        s70 s70VarC;
        ActionBarOverlayLayout actionBarOverlayLayout;
        Context context;
        boolean z;
        boolean zJ;
        boolean zJ2;
        AudioManager audioManager;
        s70 s70VarC2;
        Object obj = this.B;
        if ((!(obj instanceof pd7) && !(obj instanceof em)) || (decorView = this.D.getDecorView()) == null || !lt4.t(decorView, keyEvent)) {
            if (keyEvent.getKeyCode() == 82) {
                o70 o70Var = this.E;
                Window.Callback callback = this.D.getCallback();
                o70Var.getClass();
                try {
                    o70Var.u = true;
                    boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                    o70Var.u = false;
                    if (!zDispatchKeyEvent) {
                        keyCode = keyEvent.getKeyCode();
                        if (keyEvent.getAction() == 0) {
                            if (keyCode != 4) {
                                this.d0 = (keyEvent.getFlags() & 128) != 0;
                                return false;
                            }
                            if (keyCode == 82) {
                                if (keyEvent.getRepeatCount() == 0) {
                                    s70VarC2 = C(0);
                                    if (!s70VarC2.m) {
                                        J(s70VarC2, keyEvent);
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (keyCode != 4) {
                            if (keyCode == 82) {
                                if (this.L == null) {
                                    s70VarC = C(0);
                                    actionBarOverlayLayout = this.I;
                                    context = this.C;
                                    if (actionBarOverlayLayout != null || !actionBarOverlayLayout.b() || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                        z = s70VarC.m;
                                        if (!z || s70VarC.l) {
                                            w(s70VarC, true);
                                            zJ = z;
                                        } else if (s70VarC.k) {
                                            if (s70VarC.o) {
                                                s70VarC.k = false;
                                                zJ2 = J(s70VarC, keyEvent);
                                            } else {
                                                zJ2 = true;
                                            }
                                            if (zJ2) {
                                                H(s70VarC, keyEvent);
                                                zJ = true;
                                            } else {
                                                zJ = false;
                                            }
                                        } else {
                                            zJ = false;
                                        }
                                    } else if (this.I.n()) {
                                        zJ = this.I.j();
                                    } else if (this.g0 || !J(s70VarC, keyEvent)) {
                                        zJ = false;
                                    } else {
                                        zJ = this.I.s();
                                    }
                                    if (zJ) {
                                        audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                        if (audioManager != null) {
                                            audioManager.playSoundEffect(0);
                                            return true;
                                        }
                                        Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (G()) {
                            return false;
                        }
                    }
                } catch (Throwable th) {
                    o70Var.u = false;
                    throw th;
                }
            } else {
                keyCode = keyEvent.getKeyCode();
                if (keyEvent.getAction() == 0) {
                    if (keyCode != 4) {
                        this.d0 = (keyEvent.getFlags() & 128) != 0;
                        return false;
                    }
                    if (keyCode == 82) {
                        if (keyEvent.getRepeatCount() == 0) {
                            s70VarC2 = C(0);
                            if (!s70VarC2.m) {
                                J(s70VarC2, keyEvent);
                                return true;
                            }
                        }
                    }
                    return false;
                }
                if (keyCode != 4) {
                    if (keyCode == 82) {
                        if (this.L == null) {
                            s70VarC = C(0);
                            actionBarOverlayLayout = this.I;
                            context = this.C;
                            if (actionBarOverlayLayout != null) {
                                z = s70VarC.m;
                                if (z) {
                                    w(s70VarC, true);
                                    zJ = z;
                                } else {
                                    w(s70VarC, true);
                                    zJ = z;
                                }
                            } else {
                                z = s70VarC.m;
                                if (z) {
                                    w(s70VarC, true);
                                    zJ = z;
                                } else {
                                    w(s70VarC, true);
                                    zJ = z;
                                }
                            }
                            if (zJ) {
                                audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                if (audioManager != null) {
                                    audioManager.playSoundEffect(0);
                                    return true;
                                }
                                Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                return true;
                            }
                        }
                    }
                    return false;
                }
                if (G()) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void z(int i) {
        s70 s70VarC = C(i);
        if (s70VarC.h != null) {
            Bundle bundle = new Bundle();
            s70VarC.h.u(bundle);
            if (bundle.size() > 0) {
                s70VarC.p = bundle;
            }
            s70VarC.h.z();
            s70VarC.h.clear();
        }
        s70VarC.o = true;
        s70VarC.n = true;
        if ((i == 108 || i == 0) && this.I != null) {
            s70 s70VarC2 = C(0);
            s70VarC2.k = false;
            J(s70VarC2, null);
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
