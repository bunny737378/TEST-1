package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseLongArray;
import android.view.FocusFinder;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.lifecycle.DefaultLifecycleObserver;
import com.cinopsys.movieshows.R;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final class gt extends ViewGroup implements t0b, chd, wl8, DefaultLifecycleObserver, gua, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnTouchModeChangeListener, rj5 {
    public static Class c1;
    public static Method d1;
    public static Method e1;
    public static final p3a f1 = new p3a();
    public static vs g1;
    public static Method h1;
    public static Method i1;
    public final je0 A;
    public final AtomicReference A0;
    public final ts B;
    public e04 B0;
    public q0j C;
    public final f4b C0;
    public final f4b D;
    public final f4b D0;
    public final View E;
    public n27 E0;
    public final uj5 F;
    public final tr9 F0;
    public yb3 G;
    public qy G0;
    public final ru H;
    public MotionEvent H0;
    public final g I;
    public long I0;
    public final f4b J;
    public final y9e J0;
    public final m14 K;
    public final p3a K0;
    public final sak L;
    public float L0;
    public final ci7 M;
    public float M0;
    public final a3a N;
    public float N0;
    public final c1d O;
    public float O0;
    public final f8e P;
    public final dt P0;
    public final pt Q;
    public final ts Q0;
    public bu R;
    public boolean R0;
    public final fv S;
    public ut5 S0;
    public final vr0 T;
    public final f07 T0;
    public final p3a U;
    public final ns U0;
    public p3a V;
    public final ns V0;
    public boolean W;
    public boolean W0;
    public boolean X0;
    public boolean Y0;
    public final upd Z0;
    public boolean a0;
    public View a1;
    public final ct9 b0;
    public final ct b1;
    public final vx c0;
    public final f4b d0;
    public final f4b e0;
    public final zr f0;
    public final as g0;
    public boolean h0;
    public final v0b i0;
    public boolean j0;
    public pz k0;
    public g63 l0;
    public boolean m0;
    public final pn3 n0;
    public long o0;
    public final int[] p0;
    public x03 q;
    public final float[] q0;
    public final Matrix r0;
    public final float[] s0;
    public long t;
    public final float[] t0;
    public final boolean u;
    public long u0;
    public uz6 v;
    public boolean v0;
    public us7 w;
    public long w0;
    public vs7 x;
    public gt5 x0;
    public nd4 y;
    public l4h y0;
    public rcd z;
    public i4h z0;

    public gt(Context context, x03 x03Var) {
        eh7 eh7Var;
        super(context);
        this.q = x03Var;
        this.t = 9205357640488583168L;
        byte b = 1;
        this.u = true;
        this.z = xe8.P;
        this.A = new je0();
        byte b2 = 0;
        this.B = new ts(this, b2);
        this.D = new f4b(rn3.h(context), xe8.W);
        this.F = new uj5(this, this);
        this.G = x03Var.c().k();
        this.H = new ru();
        this.I = g.x;
        this.J = tl8.B(Boolean.FALSE);
        this.K = gzf.a(new ns(this, (byte) 3));
        this.L = new sak(this);
        ci7 ci7Var = new ci7(3);
        ci7Var.g0(dhd.c);
        ci7Var.d0(getDensity());
        ci7Var.i0(getViewConfiguration());
        ci7Var.h0(new et(this).K(((uj5) getFocusOwner()).f).K(getDragAndDropManager().c));
        this.M = ci7Var;
        a3a a3aVar = q47.a;
        this.N = new a3a();
        this.O = new c1d(m17getLayoutNodes(), this);
        this.P = new f8e(getRoot(), new rp4(), m17getLayoutNodes());
        pt ptVar = new pt(this);
        this.Q = ptVar;
        this.R = new bu(this, new bt(0, this, qt.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/contentcapture/ContentCaptureSessionWrapper;", 1, (byte) 0));
        this.S = new fv(this);
        this.T = new vr0();
        this.U = new p3a();
        this.b0 = new ct9();
        ci7 root = getRoot();
        vx vxVar = new vx();
        vxVar.b = root;
        vxVar.c = new gf6((b27) root.Y.d);
        vxVar.d = new ehd((byte) 17);
        vxVar.e = new jf6();
        this.c0 = vxVar;
        this.d0 = tl8.B(new Configuration(context.getResources().getConfiguration()));
        this.e0 = tl8.B(j(qd8.e(getConfiguration().getLocales())));
        this.f0 = d() ? new zr(this, getAutofillTree()) : null;
        this.g0 = d() ? new as(new ajb(context), getSemanticsOwner(), this, getRectManager(), context.getPackageName()) : null;
        this.i0 = new v0b(new us(this, b2));
        this.n0 = new pn3(getRoot());
        this.o0 = 9223372034707292159L;
        this.p0 = new int[]{0, 0};
        this.q0 = vl8.a();
        this.r0 = new Matrix();
        this.s0 = vl8.a();
        this.t0 = vl8.a();
        this.u0 = -1L;
        this.w0 = 9187343241974906880L;
        this.A0 = new AtomicReference(null);
        this.C0 = x03Var.t;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        int[] iArr = pj5.a;
        eh7 eh7Var2 = eh7.q;
        if (layoutDirection != 0) {
            eh7Var = layoutDirection != 1 ? null : eh7.t;
        } else {
            eh7Var = eh7Var2;
        }
        this.D0 = tl8.B(eh7Var != null ? eh7Var : eh7Var2);
        this.F0 = new tr9();
        this.J0 = new y9e((byte) 12);
        this.K0 = new p3a();
        this.L0 = Float.NaN;
        this.M0 = Float.NaN;
        this.N0 = Float.NaN;
        this.O0 = Float.NaN;
        this.P0 = new dt(this, b2);
        this.Q0 = new ts(this, b);
        this.T0 = new f07(this, new us(this, b));
        this.U0 = new ns(this, b2);
        this.V0 = new ns(this, b);
        addOnAttachStateChangeListener(this.R);
        setWillNotDraw(false);
        setFocusable(true);
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            k50.a(this, 1, false);
        }
        setFocusableInTouchMode(true);
        setClipChildren(false);
        dzi.h(this, ptVar);
        setOnDragListener(getDragAndDropManager());
        if (i >= 29) {
            o50.b(this);
        }
        if (o()) {
            View view = new View(context);
            view.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
            view.setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
            this.E = view;
            addView(view, -1);
        }
        this.Z0 = i >= 31 ? new upd() : null;
        this.b1 = new ct(this);
    }

    public static final void G(gt gtVar) {
        MotionEvent motionEvent = gtVar.H0;
        if (motionEvent != null) {
            boolean z = bn1.O(9, 7, 8).contains(Integer.valueOf(motionEvent.getActionMasked())) || (motionEvent.getActionMasked() == 2 && Build.VERSION.SDK_INT >= 34 && motionEvent.getClassification() == 3);
            MotionEvent motionEvent2 = gtVar.H0;
            boolean z2 = motionEvent2 != null && motionEvent2.getButtonState() == 0;
            if (z && z2) {
                gtVar.I0 = SystemClock.uptimeMillis();
                gtVar.post(gtVar.P0);
            }
        }
        gtVar.V0.b();
    }

    public static boolean d() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public static void e(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof gt) {
                ((gt) childAt).x();
            } else if (childAt instanceof ViewGroup) {
                e((ViewGroup) childAt);
            }
        }
    }

    public static long f(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            return size;
        }
        if (mode == 0) {
            return 2147483647L;
        }
        if (mode == 1073741824) {
            long j = size;
            return (j << 32) | j;
        }
        w46.q();
        return 0L;
    }

    private final py1 getCanvasHolder() {
        return this.q.y;
    }

    private final boolean getDerivedIsAttached() {
        return ((Boolean) this.K.getValue()).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [ps] */
    /* JADX WARN: Type inference failed for: r2v1, types: [ps] */
    private final l4h getLegacyTextInputServiceAndroid() {
        l4h l4hVar = this.y0;
        if (l4hVar != null) {
            return l4hVar;
        }
        final byte b = 0;
        final byte b2 = 1;
        l4h l4hVar2 = new l4h(this, this, new Executor(this) { // from class: ps
            public final /* synthetic */ gt t;

            {
                this.t = this;
            }

            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                byte b3 = b;
                gt gtVar = this.t;
                switch (b3) {
                    case 0:
                        gt gtVarM18getOutOfFrameExecutor = gtVar.m18getOutOfFrameExecutor();
                        if (gtVarM18getOutOfFrameExecutor != null) {
                            gtVarM18getOutOfFrameExecutor.H(new yh(runnable));
                        }
                        break;
                    default:
                        gtVar.postOnAnimation(runnable);
                        break;
                }
            }
        }, new Executor(this) { // from class: ps
            public final /* synthetic */ gt t;

            {
                this.t = this;
            }

            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                byte b3 = b2;
                gt gtVar = this.t;
                switch (b3) {
                    case 0:
                        gt gtVarM18getOutOfFrameExecutor = gtVar.m18getOutOfFrameExecutor();
                        if (gtVarM18getOutOfFrameExecutor != null) {
                            gtVarM18getOutOfFrameExecutor.H(new yh(runnable));
                        }
                        break;
                    default:
                        gtVar.postOnAnimation(runnable);
                        break;
                }
            }
        });
        this.y0 = l4hVar2;
        return l4hVar2;
    }

    public static final boolean h(gt gtVar, KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public static pd8 j(qd8 qd8Var) {
        if (qd8Var.c()) {
            qd8Var = qd8.e(LocaleList.getDefault());
        }
        int size = qd8Var.a.a.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            Locale localeB = qd8Var.b(i);
            localeB.getClass();
            arrayList.add(new kd8(localeB));
        }
        return new pd8(arrayList);
    }

    public static final boolean l(gt gtVar, MotionEvent motionEvent) {
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    public static void m(ci7 ci7Var) {
        ci7Var.F();
        h4a h4aVarA = ci7Var.A();
        Object[] objArr = h4aVarA.q;
        int i = h4aVarA.u;
        for (int i2 = 0; i2 < i; i2++) {
            m((ci7) objArr[i2]);
        }
    }

    public static boolean o() {
        return Build.VERSION.SDK_INT >= 35;
    }

    public static boolean p(MotionEvent motionEvent) {
        boolean z = (Float.floatToRawIntBits(motionEvent.getX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawY()) & Integer.MAX_VALUE) >= 2139095040;
        if (!z) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i = 1; i < pointerCount; i++) {
                z = (Float.floatToRawIntBits(motionEvent.getX(i)) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY(i)) & Integer.MAX_VALUE) >= 2139095040 || (Build.VERSION.SDK_INT >= 29 && !o50.c(motionEvent, i));
                if (z) {
                    break;
                }
            }
        }
        return z;
    }

    private final void setAttached(boolean z) {
        this.J.setValue(Boolean.valueOf(z));
    }

    private void setDensity(w04 w04Var) {
        this.D.setValue(w04Var);
    }

    private void setLayoutDirection(eh7 eh7Var) {
        this.D0.setValue(eh7Var);
    }

    private void setLocaleList(pd8 pd8Var) {
        this.e0.setValue(pd8Var);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    public final void A(ci7 ci7Var, boolean z, boolean z2) {
        gi7 gi7Var = ci7Var.Z;
        s87 s87Var = s87.v;
        pn3 pn3Var = this.n0;
        if (!z) {
            pn3Var.getClass();
            int iOrdinal = gi7Var.d.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                return;
            }
            if (iOrdinal != 4) {
                qp3.c();
                return;
            }
            ci7 ci7VarV = ci7Var.v();
            boolean z3 = ci7VarV == null || ci7VarV.K();
            if (!z2) {
                if (ci7Var.r()) {
                    return;
                }
                if (ci7Var.q() && ci7Var.K() == z3 && ci7Var.K() == gi7Var.p.M) {
                    return;
                }
            }
            va9 va9Var = gi7Var.p;
            va9Var.O = true;
            va9Var.P = true;
            if (!ci7Var.j0 && va9Var.M && z3) {
                if (ci7VarV == null || (!ci7VarV.q() && !ci7VarV.r())) {
                    ((ai2) pn3Var.e).m(ci7Var, s87Var);
                }
                if (pn3Var.c) {
                    return;
                }
                I(null);
                return;
            }
            return;
        }
        ai2 ai2Var = (ai2) pn3Var.e;
        int iOrdinal2 = gi7Var.d.ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                return;
            }
            if (iOrdinal2 != 2) {
                if (iOrdinal2 == 3) {
                    return;
                }
                if (iOrdinal2 != 4) {
                    qp3.c();
                    return;
                }
            }
        }
        if ((gi7Var.e || gi7Var.f) && !z2) {
            return;
        }
        gi7Var.f = true;
        gi7Var.g = true;
        va9 va9Var2 = gi7Var.p;
        va9Var2.O = true;
        va9Var2.P = true;
        if (ci7Var.j0) {
            return;
        }
        ci7 ci7VarV2 = ci7Var.v();
        if (e77.i(ci7Var.L(), Boolean.TRUE)) {
            if (ci7VarV2 != null) {
                gi7 gi7Var2 = ci7VarV2.Z;
                if (gi7Var2.e || gi7Var2.f) {
                    if (ci7Var.K()) {
                        ai2Var.m(ci7Var, s87Var);
                    }
                }
            }
            ai2Var.m(ci7Var, s87.t);
        } else if (ci7Var.K() && (ci7VarV2 == null || (!ci7VarV2.q() && !ci7VarV2.r()))) {
            ai2Var.m(ci7Var, s87Var);
        }
        if (pn3Var.c) {
            return;
        }
        I(null);
    }

    public final void B() {
        pt ptVar = this.Q;
        ptVar.O = true;
        Handler handler = ptVar.v.getHandler();
        if (ptVar.s() && !ptVar.Z && handler != null) {
            ptVar.Z = true;
            handler.post(ptVar.b0);
        }
        bu buVar = this.R;
        buVar.x = true;
        Handler handler2 = buVar.q.getHandler();
        if (!buVar.e() || buVar.D || handler2 == null) {
            return;
        }
        buVar.D = true;
        handler2.post(buVar.E);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ae  */
    public final void C(ViewStructure viewStructure) {
        as asVarM14getAutofillManager = m14getAutofillManager();
        if (asVarM14getAutofillManager != null) {
            ci7 ci7Var = asVarM14getAutofillManager.t.a;
            AutofillId autofillId = asVarM14getAutofillManager.y;
            String str = asVarM14getAutofillManager.w;
            c1d c1dVar = asVarM14getAutofillManager.v;
            q7b.a0(viewStructure, ci7Var, autofillId, str, c1dVar);
            Object[] objArr = rka.a;
            p3a p3aVar = new p3a(2);
            p3aVar.b(ci7Var);
            p3aVar.b(viewStructure);
            while (p3aVar.k()) {
                Object objM = p3aVar.m(p3aVar.b - 1);
                objM.getClass();
                ViewStructure viewStructure2 = (ViewStructure) objM;
                Object objM2 = p3aVar.m(p3aVar.b - 1);
                objM2.getClass();
                g4a g4aVar = (g4a) ((ci7) objM2).o();
                int i = g4aVar.q.u;
                for (int i2 = 0; i2 < i; i2++) {
                    ci7 ci7Var2 = (ci7) g4aVar.get(i2);
                    if (!ci7Var2.j0 && ci7Var2.J() && ci7Var2.K()) {
                        w7e w7eVarX = ci7Var2.x();
                        if (w7eVarX != null) {
                            y3a y3aVar = w7eVarX.q;
                            if (y3aVar.b(u7e.g) || y3aVar.b(u7e.h) || y3aVar.b(i8e.r) || y3aVar.b(i8e.s) || (Build.VERSION.SDK_INT >= 34 && y3aVar.b(d26.e))) {
                                ViewStructure viewStructureV = bs.v(viewStructure2, bs.a(viewStructure2));
                                q7b.a0(viewStructureV, ci7Var2, asVarM14getAutofillManager.y, str, c1dVar);
                                p3aVar.b(ci7Var2);
                                p3aVar.b(viewStructureV);
                            } else {
                                p3aVar.b(ci7Var2);
                                p3aVar.b(viewStructure2);
                            }
                        } else {
                            p3aVar.b(ci7Var2);
                            p3aVar.b(viewStructure2);
                        }
                    }
                }
            }
        }
        zr autofill = getAutofill();
        if (autofill != null) {
            bs.y(autofill, viewStructure);
        }
    }

    public final void D() {
        if (this.v0) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.u0) {
            this.u0 = jCurrentAnimationTimeMillis;
            int i = Build.VERSION.SDK_INT;
            int[] iArr = this.p0;
            float[] fArr = this.s0;
            if (i >= 29) {
                o50.a(this, fArr, this.r0, iArr);
            } else {
                h50.a(this, fArr, this.q0, iArr);
            }
            leg.w0(fArr, this.t0);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            view.getLocationOnScreen(iArr);
            float f = iArr[0];
            float f2 = iArr[1];
            view.getLocationInWindow(iArr);
            this.w0 = (((long) Float.floatToRawIntBits(f - iArr[0])) << 32) | (((long) Float.floatToRawIntBits(f2 - iArr[1])) & 4294967295L);
        }
    }

    public final void E(MotionEvent motionEvent) {
        this.u0 = AnimationUtils.currentAnimationTimeMillis();
        int i = Build.VERSION.SDK_INT;
        float[] fArr = this.s0;
        int[] iArr = this.p0;
        if (i >= 29) {
            o50.a(this, fArr, this.r0, iArr);
        } else {
            h50.a(this, fArr, this.q0, iArr);
        }
        leg.w0(fArr, this.t0);
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long jB = vl8.b((((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L), fArr);
        float rawX = motionEvent.getRawX() - Float.intBitsToFloat((int) (jB >> 32));
        float rawY = motionEvent.getRawY() - Float.intBitsToFloat((int) (jB & 4294967295L));
        this.w0 = (((long) Float.floatToRawIntBits(rawX)) << 32) | (((long) Float.floatToRawIntBits(rawY)) & 4294967295L);
    }

    public final boolean F() {
        if (isFocused()) {
            return true;
        }
        return super.requestFocus(130, null);
    }

    public final void H(et5 et5Var) {
        je0 je0Var = this.A;
        boolean zIsEmpty = je0Var.isEmpty();
        je0Var.addLast(et5Var);
        if (zIsEmpty) {
            Handler handler = getHandler();
            if (handler != null) {
                handler.postAtFrontOfQueue(this.B);
            } else {
                ds.i("schedule is called when outOfFrameExecutor is not available (view is detached)");
            }
        }
    }

    public final void I(ci7 ci7Var) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (ci7Var != null) {
            while (ci7Var != null && ci7Var.s() == ai7.q) {
                if (!this.m0) {
                    ci7 ci7VarV = ci7Var.v();
                    if (ci7VarV == null) {
                        break;
                    }
                    long j = ((b27) ci7VarV.Y.d).v;
                    if (g63.f(j) && g63.e(j)) {
                        break;
                    }
                }
                ci7Var = ci7Var.v();
            }
            if (ci7Var == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long J(long j) {
        D();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (this.w0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (this.w0 & 4294967295L));
        return vl8.b((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), this.t0);
    }

    public final int K(MotionEvent motionEvent) {
        Object obj;
        if (this.W0) {
            this.W0 = false;
            lp7 lp7Var = this.q.x;
            int metaState = motionEvent.getMetaState();
            f4b f4bVar = d9k.a;
            sqh.q().setValue(new rmb(metaState));
        }
        ct9 ct9Var = this.b0;
        w1 w1VarC = ct9Var.c(this, motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        vx vxVar = this.c0;
        if (w1VarC == null) {
            if (!vxVar.a) {
                ((jg8) ((ehd) vxVar.d).q).a();
                ((gf6) vxVar.c).c();
            }
            return dbb.f(false, false, false);
        }
        ArrayList arrayList = (ArrayList) w1VarC.a0();
        int size = arrayList.size() - 1;
        if (size < 0) {
            obj = null;
            break;
        }
        while (true) {
            int i = size - 1;
            obj = arrayList.get(size);
            if (!((lmb) obj).a() || (actionMasked != 0 && actionMasked != 5)) {
                if (i < 0) {
                    obj = null;
                    break;
                }
                size = i;
            } else {
                break;
            }
        }
        lmb lmbVar = (lmb) obj;
        if (lmbVar != null) {
            this.t = lmbVar.f();
        }
        int iC = vxVar.c(w1VarC, this, q(motionEvent, w1VarC.M()));
        w1VarC.r0();
        if ((actionMasked != 0 && actionMasked != 5) || (iC & 1) != 0) {
            return iC;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        ct9Var.c.delete(pointerId);
        ct9Var.b.delete(pointerId);
        return iC;
    }

    public final void L(MotionEvent motionEvent, int i, long j, boolean z) {
        boolean z2;
        int i2;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i != 9 && i != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        boolean z3 = i == 9 || i == 7 || i == 10;
        if (z3 && Build.VERSION.SDK_INT >= 34 && motionEvent.getClassification() == 3) {
            i2 = 0;
            z2 = true;
        } else {
            z2 = false;
            i2 = 0;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i3 = i2; i3 < pointerCount; i3++) {
            pointerPropertiesArr[i3] = new MotionEvent.PointerProperties();
        }
        int i4 = 1;
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i5 = i2; i5 < pointerCount; i5++) {
            pointerCoordsArr[i5] = new MotionEvent.PointerCoords();
        }
        int i6 = i2;
        while (i6 < pointerCount) {
            int i7 = ((actionIndex < 0 || actionIndex > i6) ? i2 : i4) + i6;
            motionEvent.getPointerProperties(i7, pointerPropertiesArr[i6]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i6];
            motionEvent.getPointerCoords(i7, pointerCoords);
            long jT = t((((long) Float.floatToRawIntBits(pointerCoords.x)) << 32) | (((long) Float.floatToRawIntBits(pointerCoords.y)) & 4294967295L));
            pointerCoords.x = Float.intBitsToFloat((int) (jT >> 32));
            pointerCoords.y = Float.intBitsToFloat((int) (jT & 4294967295L));
            if (z2) {
                pointerCoords.setAxisValue(50, 0.0f);
                pointerCoords.setAxisValue(51, 0.0f);
            }
            i6++;
            i2 = 0;
            i4 = 1;
        }
        int buttonState = z ? 0 : motionEvent.getButtonState();
        long downTime = motionEvent.getDownTime() == motionEvent.getEventTime() ? j : motionEvent.getDownTime();
        MotionEvent motionEventA = Build.VERSION.SDK_INT >= 34 ? t50.a(downTime, j, i, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), buttonState, motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags(), (z3 || Build.VERSION.SDK_INT < 29) ? 0 : motionEvent.getClassification()) : MotionEvent.obtain(downTime, j, i, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), buttonState, motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        w1 w1VarC = this.b0.c(this, motionEventA);
        w1VarC.getClass();
        this.c0.c(w1VarC, this, true);
        motionEventA.recycle();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void M(ut5 ut5Var, la3 la3Var) {
        ft ftVar;
        if (la3Var instanceof ft) {
            ftVar = (ft) la3Var;
            int i = ftVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ftVar.x = i - Integer.MIN_VALUE;
            } else {
                ftVar = new ft(this, la3Var);
            }
        } else {
            ftVar = new ft(this, la3Var);
        }
        Object obj = ftVar.v;
        int i2 = ftVar.x;
        if (i2 == 0) {
            d26.N(obj);
            rs rsVar = new rs(this, (byte) 0);
            ftVar.x = 1;
            if (bv3.q(ftVar, new lg0((Object) rsVar, (Object) this.A0, (Object) ut5Var, (ja3) null, (byte) 16)) == jc3.q) {
                return;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            d26.N(obj);
        }
        qp3.j();
    }

    public final void N(Configuration configuration) {
        Configuration configuration2 = getConfiguration();
        if (e77.i(configuration2, configuration)) {
            return;
        }
        setConfiguration(new Configuration(configuration));
        if (configuration2.fontScale != configuration.fontScale || configuration2.densityDpi != configuration.densityDpi) {
            setDensity(rn3.h(getContext().createConfigurationContext(configuration)));
        }
        qd8 qd8VarE = qd8.e(configuration.getLocales());
        if (qd8.e(configuration2.getLocales()).equals(qd8VarE)) {
            return;
        }
        setLocaleList(j(qd8VarE));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0056  */
    public final void O() {
        boolean z;
        int i;
        int[] iArr = this.p0;
        getLocationOnScreen(iArr);
        long j = this.o0;
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        int i4 = iArr[0];
        if (i2 == i4 && i3 == iArr[1] && this.u0 >= 0) {
            z = false;
        } else {
            this.o0 = (((long) i4) << 32) | (((long) iArr[1]) & 4294967295L);
            if (i2 == Integer.MAX_VALUE || i3 == Integer.MAX_VALUE) {
                z = false;
            } else {
                h4a h4aVarA = getRoot().A();
                Object[] objArr = h4aVarA.q;
                int i5 = h4aVarA.u;
                for (int i6 = 0; i6 < i5; i6++) {
                    ((ci7) objArr[i6]).Z.p.L0();
                }
                z = true;
            }
        }
        D();
        View rootView = this.a1;
        if (rootView == null) {
            rootView = getRootView();
            this.a1 = rootView;
        }
        c1d rectManager = getRectManager();
        long j2 = this.o0;
        long J = bv3.J(this.w0);
        int width = rootView.getWidth();
        int height = rootView.getHeight();
        rectManager.getClass();
        float[] fArr = this.s0;
        if (fArr.length < 16) {
            i = 0;
        } else {
            i = ((((((((((fArr[0] == 1.0f ? 1 : 0) & (fArr[1] == 0.0f ? 1 : 0)) & (fArr[2] == 0.0f ? 1 : 0)) & (fArr[4] == 0.0f ? 1 : 0)) & (fArr[5] == 1.0f ? 1 : 0)) & (fArr[6] == 0.0f ? 1 : 0)) & (fArr[8] == 0.0f ? 1 : 0)) & (fArr[9] == 0.0f ? 1 : 0)) & (fArr[10] == 1.0f ? 1 : 0)) << 1) | ((fArr[12] == 0.0f ? 1 : 0) & (fArr[13] == 0.0f ? 1 : 0) & (fArr[14] == 0.0f ? 1 : 0) & (fArr[15] == 1.0f ? 1 : 0));
        }
        i8h i8hVar = rectManager.d;
        if ((i & 2) != 0) {
            fArr = null;
        }
        rectManager.g = i8hVar.b(j2, J, fArr, width, height) || rectManager.g;
        this.n0.b(z);
        getRectManager().a();
    }

    public final void P(float f) {
        if (o()) {
            if (f > 0.0f) {
                if (Float.isNaN(this.L0) || f > this.L0) {
                    this.L0 = f;
                    return;
                }
                return;
            }
            if (f < 0.0f) {
                if (Float.isNaN(this.M0) || f < this.M0) {
                    this.M0 = f;
                }
            }
        }
    }

    @Override // defpackage.rj5
    public final void a(lk5 lk5Var, lk5 lk5Var2) {
        aca acaVar;
        boolean z;
        aca acaVar2;
        boolean z2;
        if (lk5Var != null) {
            lk5 lk5Var3 = lk5Var;
            if (!lk5Var3.q.F) {
                j17.c("visitAncestors called on an unattached node");
            }
            rr9 rr9Var = lk5Var3.q;
            ci7 ci7VarS = rn3.S(lk5Var);
            z3a z3aVar = null;
            ArrayList arrayList = null;
            while (ci7VarS != null) {
                if ((((rr9) ci7VarS.Y.g).v & 2097152) != 0) {
                    while (rr9Var != null) {
                        if ((rr9Var.u & 2097152) != 0) {
                            rr9 rr9VarK = rr9Var;
                            h4a h4aVar = null;
                            while (rr9VarK != null) {
                                if (rr9VarK instanceof d07) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(rr9VarK);
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (z2 && (rr9VarK.u & 2097152) != 0 && (rr9VarK instanceof sz3)) {
                                    int i = 0;
                                    for (rr9 rr9Var2 = ((sz3) rr9VarK).H; rr9Var2 != null; rr9Var2 = rr9Var2.x) {
                                        if ((rr9Var2.u & 2097152) != 0) {
                                            i++;
                                            if (i == 1) {
                                                rr9VarK = rr9Var2;
                                            } else {
                                                if (h4aVar == null) {
                                                    h4aVar = new h4a(0, new rr9[16]);
                                                }
                                                if (rr9VarK != null) {
                                                    h4aVar.b(rr9VarK);
                                                    rr9VarK = null;
                                                }
                                                h4aVar.b(rr9Var2);
                                            }
                                        }
                                    }
                                    if (i != 1) {
                                    }
                                }
                                rr9VarK = rn3.K(h4aVar);
                            }
                        }
                        rr9Var = rr9Var.w;
                    }
                }
                ci7VarS = ci7VarS.v();
                rr9Var = (ci7VarS == null || (acaVar2 = ci7VarS.Y) == null) ? null : (oxg) acaVar2.f;
            }
            if (arrayList != null) {
                if (lk5Var2 != null) {
                    if (!lk5Var2.q.F) {
                        j17.c("visitAncestors called on an unattached node");
                    }
                    rr9 rr9Var3 = lk5Var2.q;
                    ci7 ci7VarS2 = rn3.S(lk5Var2);
                    z3a z3aVar2 = null;
                    while (ci7VarS2 != null) {
                        if ((((rr9) ci7VarS2.Y.g).v & 2097152) != 0) {
                            while (rr9Var3 != null) {
                                if ((rr9Var3.u & 2097152) != 0) {
                                    rr9 rr9VarK2 = rr9Var3;
                                    h4a h4aVar2 = null;
                                    while (rr9VarK2 != null) {
                                        if (rr9VarK2 instanceof d07) {
                                            if (z3aVar2 == null) {
                                                z3a z3aVar3 = eod.a;
                                                z3aVar2 = new z3a();
                                            }
                                            z3aVar2.a(rr9VarK2);
                                            z = false;
                                        } else {
                                            z = true;
                                        }
                                        if (z && (rr9VarK2.u & 2097152) != 0 && (rr9VarK2 instanceof sz3)) {
                                            int i2 = 0;
                                            for (rr9 rr9Var4 = ((sz3) rr9VarK2).H; rr9Var4 != null; rr9Var4 = rr9Var4.x) {
                                                if ((rr9Var4.u & 2097152) != 0) {
                                                    i2++;
                                                    if (i2 == 1) {
                                                        rr9VarK2 = rr9Var4;
                                                    } else {
                                                        if (h4aVar2 == null) {
                                                            h4aVar2 = new h4a(0, new rr9[16]);
                                                        }
                                                        if (rr9VarK2 != null) {
                                                            h4aVar2.b(rr9VarK2);
                                                            rr9VarK2 = null;
                                                        }
                                                        h4aVar2.b(rr9Var4);
                                                    }
                                                }
                                            }
                                            if (i2 != 1) {
                                            }
                                        }
                                        rr9VarK2 = rn3.K(h4aVar2);
                                    }
                                }
                                rr9Var3 = rr9Var3.w;
                            }
                        }
                        ci7VarS2 = ci7VarS2.v();
                        rr9Var3 = (ci7VarS2 == null || (acaVar = ci7VarS2.Y) == null) ? null : (oxg) acaVar.f;
                    }
                    z3aVar = z3aVar2;
                }
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    d07 d07Var = (d07) arrayList.get(i3);
                    if (!(z3aVar != null ? z3aVar.c(d07Var) : false)) {
                        d07Var.B0();
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        lk5 lk5Var = ((uj5) getFocusOwner()).d;
        if (!lk5Var.F) {
            return;
        }
        if (!lk5Var.q.F) {
            j17.c("visitSubtreeIf called on an unattached node");
        }
        h4a h4aVar = new h4a(0, new rr9[16]);
        rr9 rr9Var = lk5Var.q;
        rr9 rr9Var2 = rr9Var.x;
        if (rr9Var2 == null) {
            rn3.p(h4aVar, rr9Var);
        } else {
            h4aVar.b(rr9Var2);
        }
        while (true) {
            int i3 = h4aVar.u;
            if (i3 == 0) {
                return;
            }
            rr9 rr9Var3 = (rr9) h4aVar.m(i3 - 1);
            if ((rr9Var3.v & 1024) != 0) {
                for (rr9 rr9Var4 = rr9Var3; rr9Var4 != null && rr9Var4.F; rr9Var4 = rr9Var4.x) {
                    if ((rr9Var4.u & 1024) != 0) {
                        rr9 rr9VarK = rr9Var4;
                        h4a h4aVar2 = null;
                        while (rr9VarK != null) {
                            if (rr9VarK instanceof lk5) {
                                lk5 lk5Var2 = (lk5) rr9VarK;
                                if (lk5Var2.F && lk5Var2.v1().c()) {
                                    super.addFocusables(arrayList, i, i2);
                                    lk5 lk5Var3 = ((uj5) getFocusOwner()).d;
                                    if (lk5Var3.F) {
                                        if (!lk5Var3.q.F) {
                                            j17.c("visitSubtreeIf called on an unattached node");
                                        }
                                        h4a h4aVar3 = new h4a(0, new rr9[16]);
                                        rr9 rr9Var5 = lk5Var3.q;
                                        rr9 rr9Var6 = rr9Var5.x;
                                        if (rr9Var6 == null) {
                                            rn3.p(h4aVar3, rr9Var5);
                                        } else {
                                            h4aVar3.b(rr9Var6);
                                        }
                                        while (true) {
                                            int i4 = h4aVar3.u;
                                            if (i4 == 0) {
                                                break;
                                            }
                                            rr9 rr9Var7 = (rr9) h4aVar3.m(i4 - 1);
                                            if ((rr9Var7.v & 1024) != 0) {
                                                for (rr9 rr9Var8 = rr9Var7; rr9Var8 != null && rr9Var8.F; rr9Var8 = rr9Var8.x) {
                                                    if ((rr9Var8.u & 1024) != 0) {
                                                        rr9 rr9VarK2 = rr9Var8;
                                                        h4a h4aVar4 = null;
                                                        while (rr9VarK2 != null) {
                                                            if (rr9VarK2 instanceof lk5) {
                                                                lk5 lk5Var4 = (lk5) rr9VarK2;
                                                                if (lk5Var4.F) {
                                                                    xj5 xj5VarV1 = lk5Var4.v1();
                                                                    if (lk5Var4.F && !lk5Var4.G && xj5VarV1.c()) {
                                                                        return;
                                                                    }
                                                                }
                                                            } else if ((rr9VarK2.u & 1024) != 0 && (rr9VarK2 instanceof sz3)) {
                                                                int i5 = 0;
                                                                for (rr9 rr9Var9 = ((sz3) rr9VarK2).H; rr9Var9 != null; rr9Var9 = rr9Var9.x) {
                                                                    if ((rr9Var9.u & 1024) != 0) {
                                                                        i5++;
                                                                        if (i5 == 1) {
                                                                            rr9VarK2 = rr9Var9;
                                                                        } else {
                                                                            if (h4aVar4 == null) {
                                                                                h4aVar4 = new h4a(0, new rr9[16]);
                                                                            }
                                                                            if (rr9VarK2 != null) {
                                                                                h4aVar4.b(rr9VarK2);
                                                                                rr9VarK2 = null;
                                                                            }
                                                                            h4aVar4.b(rr9Var9);
                                                                        }
                                                                    }
                                                                }
                                                                if (i5 != 1) {
                                                                }
                                                            }
                                                            rr9VarK2 = rn3.K(h4aVar4);
                                                        }
                                                    }
                                                }
                                            }
                                            rn3.p(h4aVar3, rr9Var7);
                                        }
                                    }
                                    if (arrayList != null) {
                                        arrayList.remove(this);
                                        return;
                                    }
                                    return;
                                }
                            } else if ((rr9VarK.u & 1024) != 0 && (rr9VarK instanceof sz3)) {
                                int i6 = 0;
                                for (rr9 rr9Var10 = ((sz3) rr9VarK).H; rr9Var10 != null; rr9Var10 = rr9Var10.x) {
                                    if ((rr9Var10.u & 1024) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            rr9VarK = rr9Var10;
                                        } else {
                                            if (h4aVar2 == null) {
                                                h4aVar2 = new h4a(0, new rr9[16]);
                                            }
                                            if (rr9VarK != null) {
                                                h4aVar2.b(rr9VarK);
                                                rr9VarK = null;
                                            }
                                            h4aVar2.b(rr9Var10);
                                        }
                                    }
                                }
                                if (i6 != 1) {
                                }
                            }
                            rr9VarK = rn3.K(h4aVar2);
                        }
                    }
                }
            }
            rn3.p(h4aVar, rr9Var3);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        if (d()) {
            as asVarM14getAutofillManager = m14getAutofillManager();
            if (asVarM14getAutofillManager != null) {
                asVarM14getAutofillManager.b(sparseArray);
            }
            zr autofill = getAutofill();
            if (autofill != null) {
                bs.x(autofill, sparseArray);
            }
        }
    }

    public final void b(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        int iD;
        pt ptVar = this.Q;
        if (e77.i(str, ptVar.U)) {
            int iD2 = ptVar.S.d(i, -1);
            if (iD2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iD2);
                return;
            }
            return;
        }
        if (!e77.i(str, ptVar.V) || (iD = ptVar.T.d(i, -1)) == -1) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, iD);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.Q.i(i, this.t, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.Q.i(i, this.t, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        p3a p3aVar = this.U;
        if (!isAttachedToWindow()) {
            m(getRoot());
        }
        u(true);
        xyf.h().m();
        this.W = true;
        Trace.beginSection("AndroidOwner:draw");
        try {
            py1 canvasHolder = getCanvasHolder();
            fs fsVar = canvasHolder.a;
            Canvas canvas2 = fsVar.a;
            fsVar.a = canvas;
            getRoot().j(fsVar, null);
            canvasHolder.a.a = canvas2;
            if (p3aVar.k()) {
                int i = p3aVar.b;
                for (int i2 = 0; i2 < i; i2++) {
                    ((m56) ((s0b) p3aVar.h(i2))).g();
                }
            }
            int i3 = mzi.q;
            p3aVar.e();
            this.W = false;
            Trace.endSection();
            p3a p3aVar2 = this.V;
            if (p3aVar2 != null) {
                p3aVar.c(p3aVar2);
                p3aVar2.e();
            }
            if (o()) {
                if (Float.compare(this.L0, this.N0) != 0) {
                    float f = this.L0;
                    this.N0 = f;
                    w50.b(this, f);
                }
                View view = this.E;
                if (view != null) {
                    if (Float.compare(this.M0, this.O0) != 0) {
                        float f2 = this.M0;
                        this.O0 = f2;
                        w50.b(view, f2);
                    }
                    if (!Float.isNaN(this.M0)) {
                        view.invalidate();
                        drawChild(canvas, view, getDrawingTime());
                    }
                }
                this.L0 = Float.NaN;
                this.M0 = Float.NaN;
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v39 */
    /* JADX WARN: Type inference failed for: r10v40 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27, types: [rr9] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29, types: [rr9] */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31, types: [h4a] */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v56, types: [rr9] */
    /* JADX WARN: Type inference failed for: r4v57 */
    /* JADX WARN: Type inference failed for: r4v58, types: [rr9] */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29, types: [h4a] */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r5v61, types: [h4a] */
    /* JADX WARN: Type inference failed for: r5v62 */
    /* JADX WARN: Type inference failed for: r5v63, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v64 */
    /* JADX WARN: Type inference failed for: r5v65 */
    /* JADX WARN: Type inference failed for: r5v66 */
    /* JADX WARN: Type inference failed for: r5v67 */
    /* JADX WARN: Type inference failed for: r5v68 */
    /* JADX WARN: Type inference failed for: r5v69 */
    /* JADX WARN: Type inference failed for: r5v72 */
    /* JADX WARN: Type inference failed for: r5v73 */
    /* JADX WARN: Type inference failed for: r5v74 */
    /* JADX WARN: Type inference failed for: r5v75 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v47 */
    /* JADX WARN: Type inference failed for: r6v48, types: [h4a] */
    /* JADX WARN: Type inference failed for: r6v58 */
    /* JADX WARN: Type inference failed for: r6v59 */
    /* JADX WARN: Type inference failed for: r6v60 */
    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        int i;
        iv ivVar;
        long jValueAt;
        long eventTime;
        boolean zC;
        long j;
        d07 d07Var;
        aca acaVar;
        boolean z;
        ?? K;
        aca acaVar2;
        int i2;
        boolean z2;
        boolean z3;
        d07 d07Var2;
        boolean z4;
        int size;
        int size2;
        aca acaVar3;
        boolean z5;
        ?? K2;
        aca acaVar4;
        ?? r10;
        ys ysVar;
        int size3;
        aca acaVar5;
        boolean z6;
        rr9 rr9VarK;
        aca acaVar6;
        gt gtVar = this;
        if (gtVar.R0) {
            ts tsVar = gtVar.Q0;
            gtVar.removeCallbacks(tsVar);
            if (motionEvent.getActionMasked() == 8) {
                gtVar.R0 = false;
            } else {
                tsVar.run();
            }
        }
        if (p(motionEvent) || !gtVar.isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 8) {
            byte b = 4;
            if (!motionEvent.isFromSource(4194304)) {
                motionEvent.getSource();
                return (k(motionEvent) & 4) != 0;
            }
            ViewConfiguration viewConfiguration = ViewConfiguration.get(gtVar.getContext());
            motionEvent.getAxisValue(26);
            gzi.c(viewConfiguration, gtVar.getContext());
            gzi.b(viewConfiguration, gtVar.getContext());
            motionEvent.getEventTime();
            motionEvent.getDeviceId();
            sj5 focusOwner = gtVar.getFocusOwner();
            e5 e5Var = new e5(gtVar, motionEvent, b);
            uj5 uj5Var = (uj5) focusOwner;
            if (uj5Var.e.e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching rotary event while the focus system is invalidated.");
                return false;
            }
            lk5 lk5VarM = gq4.M(uj5Var.d);
            if (lk5VarM != null) {
                if (!lk5VarM.q.F) {
                    j17.c("visitAncestors called on an unattached node");
                }
                rr9 rr9Var = lk5VarM.q;
                ci7 ci7VarS = rn3.S(lk5VarM);
                loop0: while (true) {
                    if (ci7VarS == null) {
                        rr9VarK = null;
                        break;
                    }
                    if ((((rr9) ci7VarS.Y.g).v & 16384) != 0) {
                        while (rr9Var != null) {
                            if ((rr9Var.u & 16384) != 0) {
                                rr9VarK = rr9Var;
                                h4a h4aVar = null;
                                while (rr9VarK != null) {
                                    if (rr9VarK instanceof ys) {
                                        break loop0;
                                    }
                                    if ((rr9VarK.u & 16384) != 0 && (rr9VarK instanceof sz3)) {
                                        int i3 = 0;
                                        for (rr9 rr9Var2 = ((sz3) rr9VarK).H; rr9Var2 != null; rr9Var2 = rr9Var2.x) {
                                            if ((rr9Var2.u & 16384) != 0) {
                                                i3++;
                                                if (i3 == 1) {
                                                    rr9VarK = rr9Var2;
                                                } else {
                                                    if (h4aVar == null) {
                                                        h4aVar = new h4a(0, new rr9[16]);
                                                    }
                                                    if (rr9VarK != null) {
                                                        h4aVar.b(rr9VarK);
                                                        rr9VarK = null;
                                                    }
                                                    h4aVar.b(rr9Var2);
                                                }
                                            }
                                        }
                                        if (i3 != 1) {
                                        }
                                    }
                                    rr9VarK = rn3.K(h4aVar);
                                }
                            }
                            rr9Var = rr9Var.w;
                        }
                    }
                    ci7VarS = ci7VarS.v();
                    rr9Var = (ci7VarS == null || (acaVar6 = ci7VarS.Y) == null) ? null : (oxg) acaVar6.f;
                }
                ysVar = (ys) rr9VarK;
            } else {
                ysVar = null;
            }
            if (ysVar != null) {
                if (!ysVar.q.F) {
                    j17.c("visitAncestors called on an unattached node");
                }
                rr9 rr9Var3 = ysVar.q.w;
                ci7 ci7VarS2 = rn3.S(ysVar);
                ArrayList arrayList = null;
                while (ci7VarS2 != null) {
                    if ((((rr9) ci7VarS2.Y.g).v & 16384) != 0) {
                        while (rr9Var3 != null) {
                            if ((rr9Var3.u & 16384) != 0) {
                                rr9 rr9VarK2 = rr9Var3;
                                h4a h4aVar2 = null;
                                while (rr9VarK2 != null) {
                                    if (rr9VarK2 instanceof ys) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(rr9VarK2);
                                        z6 = false;
                                    } else {
                                        z6 = true;
                                    }
                                    if (z6 && (rr9VarK2.u & 16384) != 0 && (rr9VarK2 instanceof sz3)) {
                                        int i4 = 0;
                                        for (rr9 rr9Var4 = ((sz3) rr9VarK2).H; rr9Var4 != null; rr9Var4 = rr9Var4.x) {
                                            if ((rr9Var4.u & 16384) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    rr9VarK2 = rr9Var4;
                                                } else {
                                                    if (h4aVar2 == null) {
                                                        h4aVar2 = new h4a(0, new rr9[16]);
                                                    }
                                                    if (rr9VarK2 != null) {
                                                        h4aVar2.b(rr9VarK2);
                                                        rr9VarK2 = null;
                                                    }
                                                    h4aVar2.b(rr9Var4);
                                                }
                                            }
                                        }
                                        if (i4 != 1) {
                                        }
                                    }
                                    rr9VarK2 = rn3.K(h4aVar2);
                                }
                            }
                            rr9Var3 = rr9Var3.w;
                        }
                    }
                    ci7VarS2 = ci7VarS2.v();
                    rr9Var3 = (ci7VarS2 == null || (acaVar5 = ci7VarS2.Y) == null) ? null : (oxg) acaVar5.f;
                }
                if (arrayList != null && (size3 = arrayList.size() - 1) >= 0) {
                    while (true) {
                        int i5 = size3 - 1;
                        ((ys) arrayList.get(size3)).getClass();
                        if (i5 < 0) {
                            break;
                        }
                        size3 = i5;
                    }
                }
                rr9 rr9VarK3 = ysVar.q;
                h4a h4aVar3 = null;
                while (rr9VarK3 != null) {
                    if (!(rr9VarK3 instanceof ys) && (rr9VarK3.u & 16384) != 0 && (rr9VarK3 instanceof sz3)) {
                        int i6 = 0;
                        for (rr9 rr9Var5 = ((sz3) rr9VarK3).H; rr9Var5 != null; rr9Var5 = rr9Var5.x) {
                            if ((rr9Var5.u & 16384) != 0) {
                                i6++;
                                if (i6 == 1) {
                                    rr9VarK3 = rr9Var5;
                                } else {
                                    if (h4aVar3 == null) {
                                        h4aVar3 = new h4a(0, new rr9[16]);
                                    }
                                    if (rr9VarK3 != null) {
                                        h4aVar3.b(rr9VarK3);
                                        rr9VarK3 = null;
                                    }
                                    h4aVar3.b(rr9Var5);
                                }
                            }
                        }
                        if (i6 != 1) {
                        }
                    }
                    rr9VarK3 = rn3.K(h4aVar3);
                }
                if (!((Boolean) e5Var.b()).booleanValue()) {
                    rr9 rr9VarK4 = ysVar.q;
                    h4a h4aVar4 = null;
                    while (rr9VarK4 != null) {
                        if (!(rr9VarK4 instanceof ys) && (rr9VarK4.u & 16384) != 0 && (rr9VarK4 instanceof sz3)) {
                            int i7 = 0;
                            for (rr9 rr9Var6 = ((sz3) rr9VarK4).H; rr9Var6 != null; rr9Var6 = rr9Var6.x) {
                                if ((rr9Var6.u & 16384) != 0) {
                                    i7++;
                                    if (i7 == 1) {
                                        rr9VarK4 = rr9Var6;
                                    } else {
                                        if (h4aVar4 == null) {
                                            h4aVar4 = new h4a(0, new rr9[16]);
                                        }
                                        if (rr9VarK4 != null) {
                                            h4aVar4.b(rr9VarK4);
                                            rr9VarK4 = null;
                                        }
                                        h4aVar4.b(rr9Var6);
                                    }
                                }
                            }
                            if (i7 != 1) {
                            }
                        }
                        rr9VarK4 = rn3.K(h4aVar4);
                    }
                    if (arrayList != null) {
                        int size4 = arrayList.size();
                        for (int i8 = 0; i8 < size4; i8++) {
                            ((ys) arrayList.get(i8)).getClass();
                        }
                    }
                }
            }
        }
        int i9 = 2097152;
        if (!motionEvent.isFromSource(2097152)) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        uz6 uz6Var = gtVar.v;
        ct9 ct9Var = gtVar.b0;
        jg8 jg8Var = ct9Var.e;
        SparseLongArray sparseLongArray = ct9Var.b;
        int actionMasked = motionEvent.getActionMasked();
        ct9Var.b(motionEvent);
        if (actionMasked == 3) {
            sparseLongArray.clear();
            ct9Var.c.clear();
            i = 2097152;
            ivVar = null;
        } else {
            ct9Var.a(motionEvent);
            int actionIndex = actionMasked != 1 ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
            boolean z7 = actionMasked == 0 || actionMasked == 2 || actionMasked == 5;
            int pointerCount = motionEvent.getPointerCount();
            ArrayList arrayList2 = new ArrayList(pointerCount);
            int i10 = 0;
            while (i10 < pointerCount) {
                int pointerId = motionEvent.getPointerId(i10);
                int iIndexOfKey = sparseLongArray.indexOfKey(pointerId);
                if (iIndexOfKey >= 0) {
                    jValueAt = sparseLongArray.valueAt(iIndexOfKey);
                } else {
                    long j2 = ct9Var.a;
                    ct9Var.a = j2 + 1;
                    sparseLongArray.put(pointerId, j2);
                    jValueAt = j2;
                }
                ct9 ct9Var2 = ct9Var;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(motionEvent.getX(i10))) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getY(i10))) & 4294967295L);
                boolean z8 = i10 != actionIndex;
                bt9 bt9Var = (bt9) jg8Var.b(jValueAt);
                if (i10 == actionIndex) {
                    jg8Var.e(jValueAt);
                } else if (z7) {
                    jg8Var.d(jValueAt, bt9.a(bt9.b(motionEvent.getEventTime(), jFloatToRawIntBits)));
                }
                long eventTime2 = motionEvent.getEventTime();
                SparseLongArray sparseLongArray2 = sparseLongArray;
                float pressure = motionEvent.getPressure(i10);
                if (bt9Var != 0) {
                    eventTime = bt9.e(bt9Var.f());
                    long jD = bt9.d(bt9Var.f());
                    zC = bt9.c(bt9Var.f());
                    j = jD;
                } else {
                    eventTime = motionEvent.getEventTime();
                    zC = false;
                    j = jFloatToRawIntBits;
                }
                int i11 = actionIndex;
                ArrayList arrayList3 = arrayList2;
                int i12 = pointerCount;
                arrayList3.add(rpe.n(jValueAt, eventTime2, jFloatToRawIntBits, z8, pressure, eventTime, j, zC, motionEvent, i10));
                i10++;
                arrayList2 = arrayList3;
                jg8Var = jg8Var;
                actionIndex = i11;
                pointerCount = i12;
                i9 = 2097152;
                uz6Var = uz6Var;
                sparseLongArray = sparseLongArray2;
                ct9Var = ct9Var2;
            }
            i = i9;
            uz6 uz6Var2 = uz6Var;
            ArrayList arrayList4 = arrayList2;
            ct9Var.e(motionEvent);
            ivVar = new iv(arrayList4, uz6Var2 != null ? uz6Var2.a : rpe.Q(motionEvent), motionEvent);
            gtVar = this;
        }
        f07 f07Var = gtVar.T0;
        if (ivVar == null) {
            lk5 lk5VarG = ((uj5) gtVar.getFocusOwner()).g();
            if (lk5VarG != null) {
                if (!lk5VarG.q.F) {
                    j17.c("visitAncestors called on an unattached node");
                }
                rr9 rr9Var7 = lk5VarG.q;
                ci7 ci7VarS3 = rn3.S(lk5VarG);
                loop26: while (true) {
                    if (ci7VarS3 == null) {
                        K = 0;
                        break;
                    }
                    if ((((rr9) ci7VarS3.Y.g).v & i) != 0) {
                        while (rr9Var7 != null) {
                            if ((rr9Var7.u & i) != 0) {
                                K = rr9Var7;
                                ?? r4 = 0;
                                while (K != 0) {
                                    if (K instanceof d07) {
                                        break loop26;
                                    }
                                    if ((K.u & i) != 0 && (K instanceof sz3)) {
                                        rr9 rr9Var8 = ((sz3) K).H;
                                        ?? h4aVar5 = r4;
                                        ?? r5 = K;
                                        int i13 = 0;
                                        while (rr9Var8 != null) {
                                            if ((rr9Var8.u & i) != 0) {
                                                i13++;
                                                h4aVar5 = h4aVar5;
                                                if (i13 == 1) {
                                                    r5 = rr9Var8;
                                                } else {
                                                    if (h4aVar5 == 0) {
                                                        h4aVar5 = new h4a(0, new rr9[16]);
                                                    }
                                                    if (r5 != 0) {
                                                        h4aVar5.b(r5);
                                                        r5 = 0;
                                                    }
                                                    h4aVar5.b(rr9Var8);
                                                }
                                            }
                                            rr9Var8 = rr9Var8.x;
                                            r5 = r5;
                                            h4aVar5 = h4aVar5;
                                        }
                                        if (i13 == 1) {
                                            K = r5;
                                            r4 = h4aVar5;
                                        } else {
                                            r4 = h4aVar5;
                                        }
                                    }
                                    K = rn3.K(r4);
                                }
                            }
                            rr9Var7 = rr9Var7.w;
                        }
                    }
                    ci7VarS3 = ci7VarS3.v();
                    rr9Var7 = (ci7VarS3 == null || (acaVar2 = ci7VarS3.Y) == null) ? null : (oxg) acaVar2.f;
                }
                d07Var = (d07) K;
            } else {
                d07Var = null;
            }
            if (d07Var != null) {
                rr9 rr9Var9 = (rr9) d07Var;
                if (!rr9Var9.q.F) {
                    j17.c("visitAncestors called on an unattached node");
                }
                rr9 rr9Var10 = rr9Var9.q.w;
                ci7 ci7VarS4 = rn3.S(d07Var);
                ArrayList arrayList5 = null;
                while (ci7VarS4 != null) {
                    if ((((rr9) ci7VarS4.Y.g).v & i) != 0) {
                        while (rr9Var10 != null) {
                            if ((rr9Var10.u & i) != 0) {
                                rr9 rr9VarK5 = rr9Var10;
                                h4a h4aVar6 = null;
                                while (rr9VarK5 != null) {
                                    if (rr9VarK5 instanceof d07) {
                                        if (arrayList5 == null) {
                                            arrayList5 = new ArrayList();
                                        }
                                        arrayList5.add(rr9VarK5);
                                        arrayList5 = arrayList5;
                                        z = false;
                                    } else {
                                        arrayList5 = arrayList5;
                                        z = true;
                                    }
                                    if (z && (rr9VarK5.u & i) != 0 && (rr9VarK5 instanceof sz3)) {
                                        h4a h4aVar7 = h4aVar6;
                                        rr9 rr9Var11 = rr9VarK5;
                                        int i14 = 0;
                                        for (rr9 rr9Var12 = ((sz3) rr9VarK5).H; rr9Var12 != null; rr9Var12 = rr9Var12.x) {
                                            if ((rr9Var12.u & i) != 0) {
                                                i14++;
                                                if (i14 == 1) {
                                                    rr9Var11 = rr9Var12;
                                                } else {
                                                    if (h4aVar7 == null) {
                                                        h4aVar7 = new h4a(0, new rr9[16]);
                                                    }
                                                    if (rr9Var11 != null) {
                                                        h4aVar7.b(rr9Var11);
                                                        rr9Var11 = null;
                                                    }
                                                    h4aVar7.b(rr9Var12);
                                                }
                                            }
                                        }
                                        if (i14 == 1) {
                                            rr9VarK5 = rr9Var11;
                                            h4aVar6 = h4aVar7;
                                        } else {
                                            h4aVar6 = h4aVar7;
                                        }
                                    }
                                    rr9VarK5 = rn3.K(h4aVar6);
                                }
                            }
                            rr9Var10 = rr9Var10.w;
                        }
                    }
                    ci7VarS4 = ci7VarS4.v();
                    rr9Var10 = (ci7VarS4 == null || (acaVar = ci7VarS4.Y) == null) ? null : (oxg) acaVar.f;
                }
                d07Var.B0();
                if (arrayList5 != null) {
                    int size5 = arrayList5.size();
                    for (int i15 = 0; i15 < size5; i15++) {
                        ((d07) arrayList5.get(i15)).B0();
                    }
                }
            }
            f07Var.a = 0;
            f07Var.b = true;
            return true;
        }
        uj5 uj5Var2 = (uj5) gtVar.getFocusOwner();
        if (!uj5Var2.e.e) {
            lk5 lk5VarG2 = uj5Var2.g();
            if (lk5VarG2 != null) {
                if (!lk5VarG2.q.F) {
                    j17.c("visitAncestors called on an unattached node");
                }
                rr9 rr9Var13 = lk5VarG2.q;
                ci7 ci7VarS5 = rn3.S(lk5VarG2);
                loop14: while (true) {
                    if (ci7VarS5 == null) {
                        K2 = 0;
                        break;
                    }
                    if ((((rr9) ci7VarS5.Y.g).v & i) != 0) {
                        while (rr9Var13 != null) {
                            if ((rr9Var13.u & i) != 0) {
                                K2 = rr9Var13;
                                ?? r6 = 0;
                                while (K2 != 0) {
                                    if (K2 instanceof d07) {
                                        break loop14;
                                    }
                                    if ((K2.u & i) != 0 && (K2 instanceof sz3)) {
                                        rr9 rr9Var14 = ((sz3) K2).H;
                                        ?? h4aVar8 = r6;
                                        ?? r7 = K2;
                                        int i16 = 0;
                                        while (rr9Var14 != null) {
                                            if ((rr9Var14.u & i) != 0) {
                                                i16++;
                                                h4aVar8 = h4aVar8;
                                                if (i16 == 1) {
                                                    r7 = rr9Var14;
                                                } else {
                                                    if (h4aVar8 == 0) {
                                                        h4aVar8 = new h4a(0, new rr9[16]);
                                                    }
                                                    if (r7 != 0) {
                                                        h4aVar8.b(r7);
                                                        r7 = 0;
                                                    }
                                                    h4aVar8.b(rr9Var14);
                                                }
                                            }
                                            rr9Var14 = rr9Var14.x;
                                            r7 = r7;
                                            h4aVar8 = h4aVar8;
                                        }
                                        if (i16 == 1) {
                                            K2 = r7;
                                            r6 = h4aVar8;
                                        } else {
                                            r6 = h4aVar8;
                                        }
                                    }
                                    K2 = rn3.K(r6);
                                }
                            }
                            rr9Var13 = rr9Var13.w;
                        }
                    }
                    ci7VarS5 = ci7VarS5.v();
                    rr9Var13 = (ci7VarS5 == null || (acaVar4 = ci7VarS5.Y) == null) ? null : (oxg) acaVar4.f;
                }
                i2 = 16;
                z2 = false;
                z3 = true;
                d07Var2 = (d07) K2;
            } else {
                i2 = 16;
                z2 = false;
                z3 = true;
                d07Var2 = null;
            }
            if (d07Var2 != null) {
                rr9 rr9Var15 = (rr9) d07Var2;
                if (!rr9Var15.q.F) {
                    j17.c("visitAncestors called on an unattached node");
                }
                rr9 rr9Var16 = rr9Var15.q.w;
                ci7 ci7VarS6 = rn3.S(d07Var2);
                ArrayList arrayList6 = null;
                while (ci7VarS6 != null) {
                    if ((((rr9) ci7VarS6.Y.g).v & i) != 0) {
                        while (rr9Var16 != null) {
                            if ((rr9Var16.u & i) != 0) {
                                rr9 rr9VarK6 = rr9Var16;
                                h4a h4aVar9 = null;
                                while (rr9VarK6 != null) {
                                    if (rr9VarK6 instanceof d07) {
                                        if (arrayList6 == null) {
                                            arrayList6 = new ArrayList();
                                        }
                                        arrayList6.add(rr9VarK6);
                                        arrayList6 = arrayList6;
                                        z5 = z2 ? 1 : 0;
                                    } else {
                                        arrayList6 = arrayList6;
                                        z5 = z3;
                                    }
                                    if (z5 && (rr9VarK6.u & i) != 0 && (rr9VarK6 instanceof sz3)) {
                                        h4a h4aVar10 = h4aVar9;
                                        rr9 rr9Var17 = rr9VarK6;
                                        int i17 = z2 ? 1 : 0;
                                        for (rr9 rr9Var18 = ((sz3) rr9VarK6).H; rr9Var18 != null; rr9Var18 = rr9Var18.x) {
                                            if ((rr9Var18.u & i) != 0) {
                                                i17++;
                                                if (i17 == z3) {
                                                    rr9Var17 = rr9Var18;
                                                } else {
                                                    if (h4aVar10 == null) {
                                                        h4aVar10 = new h4a(z2 ? 1 : 0, new rr9[i2]);
                                                    }
                                                    if (rr9Var17 != null) {
                                                        h4aVar10.b(rr9Var17);
                                                        rr9Var17 = null;
                                                    }
                                                    h4aVar10.b(rr9Var18);
                                                }
                                            }
                                        }
                                        if (i17 == z3) {
                                            rr9VarK6 = rr9Var17;
                                            h4aVar9 = h4aVar10;
                                        } else {
                                            h4aVar9 = h4aVar10;
                                        }
                                    }
                                    rr9VarK6 = rn3.K(h4aVar9);
                                }
                            }
                            rr9Var16 = rr9Var16.w;
                        }
                    }
                    ci7VarS6 = ci7VarS6.v();
                    rr9Var16 = (ci7VarS6 == null || (acaVar3 = ci7VarS6.Y) == null) ? null : (oxg) acaVar3.f;
                }
                cmb cmbVar = cmb.q;
                if (arrayList6 != null && (size2 = arrayList6.size() - 1) >= 0) {
                    while (true) {
                        int i18 = size2 - 1;
                        ((d07) arrayList6.get(size2)).I(ivVar, cmbVar);
                        if (i18 < 0) {
                            break;
                        }
                        size2 = i18;
                    }
                }
                d07Var2.I(ivVar, cmbVar);
                cmb cmbVar2 = cmb.t;
                d07Var2.I(ivVar, cmbVar2);
                if (arrayList6 != null) {
                    int size6 = arrayList6.size();
                    for (int i19 = z2 ? 1 : 0; i19 < size6; i19++) {
                        ((d07) arrayList6.get(i19)).I(ivVar, cmbVar2);
                    }
                }
                cmb cmbVar3 = cmb.u;
                if (arrayList6 != null && (size = arrayList6.size() - 1) >= 0) {
                    while (true) {
                        int i20 = size - 1;
                        ((d07) arrayList6.get(size)).I(ivVar, cmbVar3);
                        if (i20 < 0) {
                            break;
                        }
                        size = i20;
                    }
                }
                d07Var2.I(ivVar, cmbVar3);
            }
            ArrayList arrayList7 = (ArrayList) ivVar.g();
            int size7 = arrayList7.size();
            int i21 = z2 ? 1 : 0;
            while (true) {
                if (i21 >= size7) {
                    z4 = z2 ? 1 : 0;
                    r10 = z2;
                    break;
                }
                if (((vz6) arrayList7.get(i21)).f()) {
                    z4 = z3;
                    r10 = z2;
                    break;
                }
                i21++;
            }
        } else {
            System.out.println((Object) "FocusRelatedWarning: Dispatching indirect pointer event while the focus system is invalidated.");
            z4 = false;
            r10 = 0;
            z3 = true;
        }
        f07Var.getClass();
        MotionEvent motionEventP = rpe.P(ivVar);
        int action = motionEventP.getAction();
        if (action == 0) {
            f07Var.a = ivVar.j();
            f07Var.b = r10;
        } else if ((action == z3 || action == 2) && z4) {
            f07Var.a = r10;
            f07Var.b = z3;
        }
        gt gtVar2 = (gt) f07Var.c;
        GestureDetector gestureDetector = (GestureDetector) f07Var.e;
        if (gestureDetector == null) {
            gestureDetector = new GestureDetector(gtVar2.getContext(), (e07) f07Var.f, gtVar2.getHandler());
            f07Var.e = gestureDetector;
        }
        gestureDetector.onTouchEvent(motionEventP);
        return z3;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0159  */
    /* JADX WARN: Code duplicated, block: B:70:0x016a  */
    /* JADX WARN: Code duplicated, block: B:71:0x016c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0174  */
    /* JADX WARN: Code duplicated, block: B:83:0x018f  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a0  */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01a4, code lost:
    
        if (r(r24) == false) goto L88;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchHoverEvent(android.view.MotionEvent r24) {
        /*
            Method dump skipped, instruction units count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gt.dispatchHoverEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return ((uj5) getFocusOwner()).e(keyEvent, new e5(this, keyEvent, (byte) 3));
        }
        lp7 lp7Var = this.q.x;
        int metaState = keyEvent.getMetaState();
        f4b f4bVar = d9k.a;
        sqh.q().setValue(new rmb(metaState));
        return ((uj5) getFocusOwner()).e(keyEvent, new ee4((byte) 26)) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        aca acaVar;
        if (isFocused()) {
            uj5 uj5Var = (uj5) getFocusOwner();
            if (uj5Var.e.e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            } else {
                lk5 lk5VarM = gq4.M(uj5Var.d);
                if (lk5VarM != null) {
                    if (!lk5VarM.q.F) {
                        j17.c("visitAncestors called on an unattached node");
                    }
                    rr9 rr9Var = lk5VarM.q;
                    ci7 ci7VarS = rn3.S(lk5VarM);
                    while (ci7VarS != null) {
                        if ((((rr9) ci7VarS.Y.g).v & 131072) != 0) {
                            while (rr9Var != null) {
                                if ((rr9Var.u & 131072) != 0) {
                                    rr9 rr9VarK = rr9Var;
                                    h4a h4aVar = null;
                                    while (rr9VarK != null) {
                                        if ((rr9VarK.u & 131072) != 0 && (rr9VarK instanceof sz3)) {
                                            int i = 0;
                                            for (rr9 rr9Var2 = ((sz3) rr9VarK).H; rr9Var2 != null; rr9Var2 = rr9Var2.x) {
                                                if ((rr9Var2.u & 131072) != 0) {
                                                    i++;
                                                    if (i == 1) {
                                                        rr9VarK = rr9Var2;
                                                    } else {
                                                        if (h4aVar == null) {
                                                            h4aVar = new h4a(0, new rr9[16]);
                                                        }
                                                        if (rr9VarK != null) {
                                                            h4aVar.b(rr9VarK);
                                                            rr9VarK = null;
                                                        }
                                                        h4aVar.b(rr9Var2);
                                                    }
                                                }
                                            }
                                            if (i != 1) {
                                            }
                                        }
                                        rr9VarK = rn3.K(h4aVar);
                                    }
                                }
                                rr9Var = rr9Var.w;
                            }
                        }
                        ci7VarS = ci7VarS.v();
                        rr9Var = (ci7VarS == null || (acaVar = ci7VarS.Y) == null) ? null : (oxg) acaVar.f;
                    }
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        if (d()) {
            this.Y0 = true;
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                this.Y0 = false;
                C(viewStructure);
            } catch (Throwable th) {
                this.Y0 = false;
                throw th;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT < 28) {
            i50.a(viewStructure, getView());
        } else {
            super.dispatchProvideStructure(viewStructure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) throws Throwable {
        Object objA;
        lk5 lk5VarG;
        if (this.R0) {
            ts tsVar = this.Q0;
            removeCallbacks(tsVar);
            MotionEvent motionEvent2 = this.H0;
            motionEvent2.getClass();
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.R0 = false;
            } else {
                tsVar.run();
            }
        }
        if (!p(motionEvent) && isAttachedToWindow()) {
            if (motionEvent.getActionMasked() == 2) {
                r(motionEvent);
            }
            int iK = k(motionEvent);
            if ((iK & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            boolean z = motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5;
            boolean z2 = motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584);
            if (z && z2) {
                Object parent = getParent();
                View view = parent instanceof View ? (View) parent : null;
                if (view == null || (objA = view.getTag(R.id.auto_clear_focus_behavior_tag)) == null) {
                    objA = om0.a(1);
                }
                if (objA.equals(om0.a(1)) && (lk5VarG = ((uj5) getFocusOwner()).g()) != null) {
                    gca gcaVarR = rn3.R(lk5VarG);
                    if (!i53.t(gcaVarR).W(gcaVarR, true).a((((long) Float.floatToRawIntBits(motionEvent.getX())) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getY())) & 4294967295L))) {
                        sj5.a(getFocusOwner());
                    }
                }
            }
            if ((iK & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final View findViewByAccessibilityIdTraversal(int i) throws IllegalAccessException, InvocationTargetException {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return bn1.C(this, i);
            }
            Method declaredMethod = i1;
            if (declaredMethod == null) {
                declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
                i1 = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        b1d b1dVarA;
        if (view == null || this.n0.b) {
            return super.focusSearch(view, i);
        }
        View rootView = getRootView();
        rootView.getClass();
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus((ViewGroup) rootView, view, i);
        if (viewFindNextFocus == null || !qt.k(this, viewFindNextFocus)) {
            viewFindNextFocus = null;
        }
        if (view == this) {
            lk5 lk5VarM = gq4.M(((uj5) getFocusOwner()).d);
            b1dVarA = lk5VarM != null ? gq4.N(lk5VarM) : null;
            if (b1dVarA == null) {
                b1dVarA = pj5.a(view, this);
            }
        } else {
            b1dVarA = pj5.a(view, this);
        }
        fj5 fj5VarD = pj5.d(i);
        int iD = fj5VarD != null ? fj5VarD.d() : 6;
        o1d o1dVar = new o1d();
        if (((uj5) getFocusOwner()).f(iD, b1dVarA, new os(o1dVar, (byte) 0)) == null) {
            return view;
        }
        if (o1dVar.q == null) {
            if (viewFindNextFocus == null) {
                return super.focusSearch(view, i);
            }
        } else if (viewFindNextFocus == null || as4.O(iD) || sqh.u(gq4.N((lk5) o1dVar.q), pj5.a(viewFindNextFocus, this), b1dVarA, iD)) {
            return this;
        }
        return viewFindNextFocus;
    }

    public final s0b g(ut5 ut5Var, bca bcaVar, j56 j56Var) {
        h4a h4aVar;
        Object obj;
        if (j56Var != null) {
            return new m56(j56Var, null, this, ut5Var, bcaVar);
        }
        while (true) {
            y9e y9eVar = this.J0;
            ReferenceQueue referenceQueue = (ReferenceQueue) y9eVar.u;
            h4aVar = (h4a) y9eVar.t;
            Reference referencePoll = referenceQueue.poll();
            if (referencePoll == null) {
                break;
            }
            h4aVar.l(referencePoll);
        }
        do {
            int i = h4aVar.u;
            if (i == 0) {
                obj = null;
                break;
            }
            obj = ((Reference) h4aVar.m(i - 1)).get();
        } while (obj == null);
        s0b s0bVar = (s0b) obj;
        if (s0bVar == null) {
            return new m56(getGraphicsContext().b(), getGraphicsContext(), this, ut5Var, bcaVar);
        }
        m56 m56Var = (m56) s0bVar;
        f56 f56Var = m56Var.t;
        if (f56Var == null) {
            throw lra.g("currently reuse is only supported when we manage the layer lifecycle");
        }
        if (!m56Var.q.s) {
            j17.a("layer should have been released before reuse");
        }
        m56Var.q = f56Var.b();
        m56Var.y = false;
        m56Var.v = ut5Var;
        m56Var.w = bcaVar;
        m56Var.I = false;
        m56Var.J = false;
        m56Var.K = true;
        vl8.e(m56Var.z);
        float[] fArr = m56Var.A;
        if (fArr != null) {
            vl8.e(fArr);
        }
        m56Var.G = v7h.I(0.5f, 0.5f);
        m56Var.L = false;
        m56Var.x = 9223372034707292159L;
        m56Var.H = null;
        m56Var.F = 0;
        return s0bVar;
    }

    public t4 getAccessibilityManager() {
        return this.q.l;
    }

    public final pz getAndroidViewsHandler$androidx_compose_ui_ui() {
        pz pzVar = this.k0;
        if (pzVar != null) {
            return pzVar;
        }
        pz pzVar2 = new pz(getContext());
        addView(pzVar2, -1);
        requestLayout();
        this.k0 = pzVar2;
        return pzVar2;
    }

    public vr0 getAutofillTree() {
        return this.T;
    }

    public fi2 getClipboard() {
        return this.q.r;
    }

    public gi2 getClipboardManager() {
        return this.q.q;
    }

    public final x03 getComposeViewContext() {
        return this.q;
    }

    public final boolean getComposeViewContextIncrementedDuringInit$androidx_compose_ui_ui() {
        return this.X0;
    }

    public final Configuration getConfiguration() {
        return (Configuration) this.d0.getValue();
    }

    public final bu getContentCaptureManager$androidx_compose_ui_ui() {
        return this.R;
    }

    public yb3 getCoroutineContext() {
        return this.G;
    }

    public w04 getDensity() {
        return (w04) this.D.getValue();
    }

    public b1d getEmbeddedViewFocusRect() {
        if (isFocused()) {
            lk5 lk5VarM = gq4.M(((uj5) getFocusOwner()).d);
            if (lk5VarM != null) {
                return gq4.N(lk5VarM);
            }
            return null;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return pj5.a(viewFindFocus, this);
        }
        return null;
    }

    public sj5 getFocusOwner() {
        return this.F;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        b1d embeddedViewFocusRect = getEmbeddedViewFocusRect();
        if (embeddedViewFocusRect != null) {
            rect.left = Math.round(embeddedViewFocusRect.a);
            rect.top = Math.round(embeddedViewFocusRect.b);
            rect.right = Math.round(embeddedViewFocusRect.c);
            rect.bottom = Math.round(embeddedViewFocusRect.d);
            return;
        }
        if (e77.i(((uj5) getFocusOwner()).f(6, null, new mh((byte) 12)), Boolean.TRUE)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    public fn5 getFontFamilyResolver() {
        return (fn5) this.C0.getValue();
    }

    public bn5 getFontLoader() {
        return this.q.s;
    }

    public final us7 getFrameEndScheduler$androidx_compose_ui_ui() {
        return this.w;
    }

    public f56 getGraphicsContext() {
        return this.S;
    }

    public p56 getGraphicsResourceCache() {
        x03 x03Var = this.q;
        p56 p56Var = x03Var.i;
        if (p56Var != null) {
            return p56Var;
        }
        p56 p56Var2 = new p56();
        x03Var.i = p56Var2;
        return p56Var2;
    }

    public l76 getHapticFeedBack() {
        return this.q.u;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return ((ai2) this.n0.e).X() || !this.A.isEmpty();
    }

    public final q0j getHostDefaultProvider() {
        q0j q0jVar = this.C;
        if (q0jVar != null) {
            return q0jVar;
        }
        q0j q0jVar2 = new q0j(this);
        this.C = q0jVar2;
        return q0jVar2;
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return 1;
    }

    public n27 getInputModeManager() {
        n27 n27Var = this.E0;
        if (n27Var == null) {
            n27Var = new n27(isInTouchMode() ? 1 : 2);
            this.E0 = n27Var;
        }
        return n27Var;
    }

    public final x27 getInsetsListener() {
        return null;
    }

    public final sak getInsetsWatcher() {
        return this.L;
    }

    public final long getLastMatrixRecalculationAnimationTime$androidx_compose_ui_ui() {
        return this.u0;
    }

    @Override // android.view.View, android.view.ViewParent
    public eh7 getLayoutDirection() {
        return (eh7) this.D0.getValue();
    }

    public pd8 getLocaleList() {
        return (pd8) this.e0.getValue();
    }

    public long getMeasureIteration() {
        if (this.n0.b) {
            return 1L;
        }
        j17.a("measureIteration should be only used during the measure/layout pass");
        return 1L;
    }

    public tr9 getModifierLocalManager() {
        return this.F0;
    }

    /* JADX INFO: renamed from: getOutOfFrameExecutor, reason: merged with bridge method [inline-methods] */
    public gt m18getOutOfFrameExecutor() {
        if (isAttachedToWindow()) {
            return this;
        }
        return null;
    }

    public kib getPlacementScope() {
        return new pg8(this, (byte) 1);
    }

    public final ut5 getPlayNavigationSoundEffect$androidx_compose_ui_ui() {
        ut5 ut5Var = this.S0;
        if (ut5Var != null) {
            return ut5Var;
        }
        u9i u9iVar = new u9i(this, (byte) 10);
        this.S0 = u9iVar;
        return u9iVar;
    }

    public hmb getPointerIconService() {
        return this.b1;
    }

    /* JADX INFO: renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$androidx_compose_ui_ui, reason: not valid java name */
    public final uz6 m11x814dba84() {
        return this.v;
    }

    public c1d getRectManager() {
        return this.O;
    }

    public rcd getRetainedValuesStore() {
        return this.z;
    }

    public ci7 getRoot() {
        return this.M;
    }

    public final nd4 getSavedStateRegistry() {
        nd4 nd4Var = this.y;
        if (nd4Var != null) {
            return nd4Var;
        }
        x03 x03Var = this.q;
        x03Var.g();
        cnd cndVar = x03Var.e;
        cndVar.getClass();
        Object parent = getParent();
        parent.getClass();
        View view = (View) parent;
        Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
        Map mapA = null;
        String strValueOf = tag instanceof String ? (String) tag : null;
        if (strValueOf == null) {
            strValueOf = String.valueOf(view.getId());
        }
        String strP = bjb.p("SaveableStateRegistry:", strValueOf);
        pq6 pq6VarF = cndVar.f();
        Bundle bundleO = pq6VarF.o(strP);
        if (bundleO != null) {
            Class clsB = r1d.a(z3b.class).b();
            clsB.getClass();
            z3b z3bVar = (z3b) ((Parcelable) bv3.y(bundleO, "androidx.compose.ui.platform.DisposableSaveableStateRegistry", clsB));
            mapA = z3bVar != null ? z3bVar.a() : null;
            if (mapA == null) {
                mapA = np4.q;
            }
        }
        xd2 xd2Var = new xd2((byte) 21);
        zk4 zk4Var = jkd.a;
        ikd ikdVar = new ikd(xd2Var, mapA);
        boolean z = false;
        if (pq6VarF.z(strP) == null) {
            try {
                pq6VarF.H(strP, new iw2(ikdVar, (byte) 1));
                z = true;
            } catch (IllegalArgumentException unused) {
            }
        }
        nd4 nd4Var2 = new nd4(ikdVar, new od4(z, pq6VarF, strP));
        this.y = nd4Var2;
        return nd4Var2;
    }

    public final boolean getScrollCaptureInProgress() {
        upd updVar;
        if (Build.VERSION.SDK_INT >= 31 && (updVar = this.Z0) != null && ((Boolean) updVar.a.getValue()).booleanValue()) {
            return true;
        }
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof gt) {
                return ((gt) parent).getScrollCaptureInProgress();
            }
        }
        return false;
    }

    public f8e getSemanticsOwner() {
        return this.P;
    }

    public ei7 getSharedDrawScope() {
        return this.q.w;
    }

    public boolean getShowLayoutBounds() {
        return Build.VERSION.SDK_INT >= 30 ? q50.a(this) : this.j0;
    }

    public v0b getSnapshotObserver() {
        return this.i0;
    }

    public e1g getSoftwareKeyboardController() {
        e04 e04Var = this.B0;
        if (e04Var != null) {
            return e04Var;
        }
        e04 e04Var2 = new e04(getTextInputService());
        this.B0 = e04Var2;
        return e04Var2;
    }

    public k1g getSoundEffect() {
        x03 x03Var = this.q;
        ox oxVar = x03Var.E;
        if (oxVar != null) {
            return oxVar;
        }
        ox oxVar2 = new ox(x03Var.a);
        x03Var.E = oxVar2;
        return oxVar2;
    }

    public kyg getTaskDispatchers() {
        return this.I;
    }

    public i4h getTextInputService() {
        i4h i4hVar = this.z0;
        if (i4hVar != null) {
            return i4hVar;
        }
        i4h i4hVar2 = new i4h(getLegacyTextInputServiceAndroid());
        this.z0 = i4hVar2;
        return i4hVar2;
    }

    public z5h getTextToolbar() {
        qy qyVar = this.G0;
        if (qyVar != null) {
            return qyVar;
        }
        qy qyVar2 = new qy(this);
        this.G0 = qyVar2;
        return qyVar2;
    }

    public final bhd getUncaughtExceptionHandler$androidx_compose_ui_ui() {
        return null;
    }

    public lsi getUriHandler() {
        x03 x03Var = this.q;
        zy zyVar = x03Var.p;
        if (zyVar != null) {
            return zyVar;
        }
        zy zyVar2 = new zy(x03Var.a.getContext());
        x03Var.p = zyVar2;
        return zyVar2;
    }

    public fzi getViewConfiguration() {
        return this.q.v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Window getWindow$androidx_compose_ui_ui() {
        Window window;
        z13 z13Var = st.a;
        View composeView$androidx_compose_ui_ui = this;
        while (true) {
            if (composeView$androidx_compose_ui_ui == 0) {
                window = null;
                break;
            }
            if (composeView$androidx_compose_ui_ui instanceof w64) {
                window = ((w64) composeView$androidx_compose_ui_ui).getWindow();
                break;
            }
            if (composeView$androidx_compose_ui_ui instanceof nnb) {
                composeView$androidx_compose_ui_ui = ((nnb) composeView$androidx_compose_ui_ui).getComposeView$androidx_compose_ui_ui();
            } else {
                Object parent = composeView$androidx_compose_ui_ui.getParent();
                composeView$androidx_compose_ui_ui = parent instanceof View ? (View) parent : 0;
            }
        }
        if (window != null) {
            return window;
        }
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return ((Activity) context).getWindow();
            }
        }
        return null;
    }

    public c9k getWindowInfo() {
        return this.q.x;
    }

    public final aoi get_uiMediaScope$androidx_compose_ui_ui() {
        return null;
    }

    public final void i(ci7 ci7Var, boolean z) {
        this.n0.g(ci7Var, z);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    public final int k(MotionEvent motionEvent) throws Throwable {
        MotionEvent motionEvent2;
        gt gtVar;
        int actionMasked;
        gt gtVar2 = this;
        gtVar2.removeCallbacks(gtVar2.P0);
        try {
            E(motionEvent);
            gtVar2.v0 = true;
            gtVar2.u(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent3 = gtVar2.H0;
                boolean z = motionEvent3 != null && motionEvent3.getToolType(0) == 3;
                vx vxVar = gtVar2.c0;
                if (motionEvent3 == null) {
                    motionEvent2 = motionEvent3;
                } else {
                    if (!((motionEvent3.getSource() == motionEvent.getSource() && motionEvent3.getToolType(0) == motionEvent.getToolType(0)) ? false : true)) {
                        motionEvent2 = motionEvent3;
                    } else if (motionEvent3.getButtonState() != 0 || (actionMasked = motionEvent3.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                        motionEvent2 = motionEvent3;
                        if (!vxVar.a) {
                            ((jg8) ((ehd) vxVar.d).q).a();
                            ((gf6) vxVar.c).c();
                        }
                    } else if (motionEvent3.getActionMasked() == 10 || !z) {
                        motionEvent2 = motionEvent3;
                    } else {
                        gtVar2.L(motionEvent3, 10, motionEvent3.getEventTime(), true);
                        motionEvent2 = motionEvent3;
                    }
                }
                boolean z2 = motionEvent.getToolType(0) == 3;
                if (!z && z2 && actionMasked2 != 3 && actionMasked2 != 9 && gtVar2.q(motionEvent, amb.q)) {
                    gtVar2.L(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                boolean z3 = (actionMasked2 != 8 || (motionEvent.getButtonState() != 0) || motionEvent2 == null || motionEvent2.isFromSource(4098)) ? false : true;
                MotionEvent motionEvent4 = gtVar2.H0;
                if (motionEvent4 != null && motionEvent4.getAction() == 10) {
                    MotionEvent motionEvent5 = gtVar2.H0;
                    int pointerId = motionEvent5 != null ? motionEvent5.getPointerId(0) : -1;
                    int action = motionEvent.getAction();
                    ct9 ct9Var = gtVar2.b0;
                    if (action == 9 && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            ct9Var.c.delete(pointerId);
                            ct9Var.b.delete(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent6 = gtVar2.H0;
                        float x = motionEvent6 != null ? motionEvent6.getX() : Float.NaN;
                        MotionEvent motionEvent7 = gtVar2.H0;
                        boolean z4 = (x == motionEvent.getX() && (motionEvent7 != null ? motionEvent7.getY() : Float.NaN) == motionEvent.getY()) ? false : true;
                        MotionEvent motionEvent8 = gtVar2.H0;
                        boolean z5 = (motionEvent8 != null ? motionEvent8.getEventTime() : -1L) != motionEvent.getEventTime();
                        if (z4 || z5) {
                            if (pointerId >= 0) {
                                ct9Var.c.delete(pointerId);
                                ct9Var.b.delete(pointerId);
                            }
                            gf6 gf6Var = (gf6) vxVar.c;
                            if (gf6Var.d) {
                                gf6Var.d = true;
                            } else {
                                gf6Var.g.a.i();
                            }
                        }
                    }
                }
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                gtVar2.H0 = MotionEvent.obtainNoHistory(motionEvent);
                if (z3) {
                    try {
                        gtVar2.L(motionEvent, 10, motionEvent.getEventTime(), true);
                    } catch (Throwable th) {
                        th = th;
                        Trace.endSection();
                        throw th;
                    }
                }
                int iK = K(motionEvent);
                try {
                    Trace.endSection();
                    if ((iK & 4) == 0 && z3) {
                        gf6 gf6Var2 = (gf6) vxVar.c;
                        if (gf6Var2.d) {
                            gf6Var2.d = true;
                        } else {
                            gf6Var2.g.a.i();
                        }
                        gtVar = this;
                        gtVar.L(motionEvent, 9, motionEvent.getEventTime(), true);
                    } else {
                        gtVar = this;
                    }
                    gtVar.v0 = false;
                    return iK;
                } catch (Throwable th2) {
                    th = th2;
                    gtVar2 = this;
                    gtVar2.v0 = false;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final void n(ci7 ci7Var) {
        this.n0.u(ci7Var, false);
        h4a h4aVarA = ci7Var.A();
        Object[] objArr = h4aVarA.q;
        int i = h4aVarA.u;
        for (int i2 = 0; i2 < i; i2++) {
            n((ci7) objArr[i2]);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        rcd rcdVar;
        Object obj;
        super.onAttachedToWindow();
        if (!getRoot().J()) {
            getRoot().d(this);
        }
        setAttached(true);
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(bn1.F());
        }
        sak sakVar = this.L;
        if (sakVar != null) {
            sakVar.onViewAttachedToWindow(this);
        }
        if (!this.X0) {
            this.q.e();
        }
        int i = 0;
        this.X0 = false;
        n(getRoot());
        m(getRoot());
        getSnapshotObserver().a.e();
        gt gtVarM18getOutOfFrameExecutor = m18getOutOfFrameExecutor();
        if (gtVarM18getOutOfFrameExecutor == null) {
            ds.r("Expected the view to be attached to window.");
            return;
        }
        gtVarM18getOutOfFrameExecutor.H(new ns(this, (byte) 2));
        this.q.d();
        x03 x03Var = this.q;
        x03Var.g();
        wzi wziVar = x03Var.f;
        us7 us7Var = this.w;
        if (wziVar == null || us7Var == null) {
            rcdVar = null;
        } else {
            uzi uziVarE = wziVar.e();
            tzi tziVar = new tzi();
            ug3 ug3Var = ug3.b;
            uziVarE.getClass();
            ug3Var.getClass();
            gy0 gy0Var = new gy0(uziVarE, tziVar, ug3Var);
            kg2 kg2VarA = r1d.a(ws7.class);
            String strC = kg2VarA.c();
            if (strC == null) {
                ds.i("Local and anonymous classes can not be ViewModels");
                return;
            }
            ws7 ws7Var = (ws7) gy0Var.x(kg2VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strC));
            Object parent = getParent();
            parent.getClass();
            int id = ((View) parent).getId();
            a3a a3aVar = ws7Var.b;
            Object objB = a3aVar.b(id);
            if (objB == null) {
                objB = new p3a(1);
                a3aVar.j(id, objB);
            }
            p3a p3aVar = (p3a) objB;
            Object[] objArr = p3aVar.a;
            int i2 = p3aVar.b;
            while (true) {
                if (i >= i2) {
                    obj = null;
                    break;
                }
                obj = objArr[i];
                if (!((vs7) obj).c) {
                    break;
                } else {
                    i++;
                }
            }
            vs7 vs7Var = (vs7) obj;
            if (vs7Var == null) {
                vs7Var = new vs7();
                p3aVar.b(vs7Var);
            }
            vs7Var.c = true;
            this.x = vs7Var;
            rcdVar = vs7Var.b;
        }
        if (rcdVar == null) {
            rcdVar = xe8.P;
        }
        this.z = rcdVar;
        gt5 gt5Var = this.x0;
        if (gt5Var != null) {
            gt5Var.j(this.q);
            this.x0 = null;
        }
        ss7 ss7VarH = this.q.d().h();
        ss7VarH.a(this);
        ss7VarH.a(this.R);
        getInputModeManager().a.setValue(new l27(isInTouchMode() ? 1 : 2));
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        getViewTreeObserver().addOnScrollChangedListener(this);
        getViewTreeObserver().addOnTouchModeChangeListener(this);
        if (Build.VERSION.SDK_INT >= 31) {
            s50.c(this);
        }
        as asVarM14getAutofillManager = m14getAutofillManager();
        if (asVarM14getAutofillManager != null) {
            ((uj5) getFocusOwner()).h.b(asVarM14getAutofillManager);
            getSemanticsOwner().d.b(asVarM14getAutofillManager);
        }
        ((uj5) getFocusOwner()).h.b(this);
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        ebe ebeVar = (ebe) this.A0.get();
        lw lwVar = (lw) (ebeVar != null ? ebeVar.b : null);
        if (lwVar == null) {
            return getLegacyTextInputServiceAndroid().e;
        }
        ebe ebeVar2 = (ebe) lwVar.v.get();
        k27 k27Var = (k27) (ebeVar2 != null ? ebeVar2.b : null);
        return k27Var != null && k27Var.b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        N(configuration);
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        ebe ebeVar = (ebe) this.A0.get();
        lw lwVar = (lw) (ebeVar != null ? ebeVar.b : null);
        if (lwVar == null) {
            l4h legacyTextInputServiceAndroid = getLegacyTextInputServiceAndroid();
            if (legacyTextInputServiceAndroid.e) {
                z6e.k0(editorInfo, legacyTextInputServiceAndroid.i, legacyTextInputServiceAndroid.h);
                z6e.J(editorInfo);
                x0d x0dVar = new x0d(legacyTextInputServiceAndroid.h, new z8a(legacyTextInputServiceAndroid, (byte) 8), legacyTextInputServiceAndroid.i.c);
                legacyTextInputServiceAndroid.j.add(new WeakReference(x0dVar));
                return x0dVar;
            }
        } else {
            ebe ebeVar2 = (ebe) lwVar.v.get();
            k27 k27Var = (k27) (ebeVar2 != null ? ebeVar2.b : null);
            if (k27Var != null) {
                return k27Var.a(editorInfo);
            }
        }
        return null;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        bu buVar = this.R;
        buVar.getClass();
        zt.s(buVar, jArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setAttached(false);
        f07 f07Var = this.T0;
        f07Var.a = 0;
        f07Var.b = true;
        GestureDetector gestureDetector = (GestureDetector) f07Var.e;
        if (gestureDetector != null) {
            MotionEvent motionEventObtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
            gestureDetector.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
        }
        sak sakVar = this.L;
        if (sakVar != null) {
            sakVar.onViewDetachedFromWindow(this);
        }
        View view = this.E;
        if (o() && view != null) {
            removeView(view);
        }
        int i = Build.VERSION.SDK_INT;
        if (i > 28) {
            p3a p3aVar = f1;
            synchronized (p3aVar) {
                p3aVar.l(this);
            }
        }
        this.q.b();
        pzf pzfVar = getSnapshotObserver().a;
        pzfVar.f();
        pzfVar.a();
        ss7 ss7VarH = this.q.d().h();
        ss7VarH.f(this.R);
        ss7VarH.f(this);
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
        getViewTreeObserver().removeOnScrollChangedListener(this);
        getViewTreeObserver().removeOnTouchModeChangeListener(this);
        vs7 vs7Var = this.x;
        if (vs7Var != null) {
            vs7Var.c = false;
        }
        this.x = null;
        if (i >= 31) {
            s50.a(this);
        }
        as asVarM14getAutofillManager = m14getAutofillManager();
        if (asVarM14getAutofillManager != null) {
            getSemanticsOwner().d.l(asVarM14getAutofillManager);
            ((uj5) getFocusOwner()).h.l(asVarM14getAutofillManager);
        }
        c1d rectManager = getRectManager();
        rectManager.g = rectManager.d.b(0L, 0L, null, 0, 0);
        getRectManager().a();
        c1d rectManager2 = getRectManager();
        n0 n0Var = rectManager2.i;
        if (n0Var != null) {
            rectManager2.b.removeCallbacks(n0Var);
            rectManager2.i = null;
        }
        ((uj5) getFocusOwner()).h.l(this);
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z || hasFocus()) {
            return;
        }
        uj5 uj5Var = (uj5) getFocusOwner();
        dq4.B(uj5Var.d, true);
        if (uj5Var.g() != null) {
            lk5 lk5VarG = uj5Var.g();
            uj5Var.j(null);
            if (lk5VarG != null) {
                lk5VarG.u1(gk5.q, gk5.u);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.u0 = 0L;
        O();
        int i = Build.VERSION.SDK_INT;
        if (32 > i || i >= 34) {
            return;
        }
        N(getResources().getConfiguration());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Trace.beginSection("AndroidOwner:onLayout");
        try {
            this.u0 = 0L;
            this.n0.n(this.U0);
            this.l0 = null;
            O();
            pz pzVar = this.k0;
            if (pzVar != null) {
                Trace.beginSection("AndroidOwner:viewLayout");
                try {
                    pzVar.layout(0, 0, i3 - i, i4 - i2);
                    Trace.endSection();
                } finally {
                    Trace.endSection();
                }
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        pn3 pn3Var = this.n0;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!getRoot().J()) {
                getRoot().d(this);
            }
            if (!isAttachedToWindow()) {
                n(getRoot());
            }
            long jF = f(i);
            long jF2 = f(i2);
            long jZ = ual.z((int) (jF >>> 32), (int) (jF & 4294967295L), (int) (jF2 >>> 32), (int) (jF2 & 4294967295L));
            g63 g63Var = this.l0;
            if (g63Var == null) {
                this.l0 = new g63(jZ);
                this.m0 = false;
            } else if (!g63.b(g63Var.a, jZ)) {
                this.m0 = true;
            }
            pn3Var.v(jZ);
            pn3Var.p();
            setMeasuredDimension(getRoot().Z.p.q, getRoot().Z.p.t);
            pz pzVar = this.k0;
            if (pzVar != null) {
                Trace.beginSection("AndroidOwner:androidViewMeasure");
                try {
                    pzVar.measure(View.MeasureSpec.makeMeasureSpec(getRoot().Z.p.q, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().Z.p.t, 1073741824));
                    Trace.endSection();
                } finally {
                    Trace.endSection();
                }
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        if (!d() || viewStructure == null || this.Y0) {
            return;
        }
        C(viewStructure);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        mw mwVar;
        int toolType = motionEvent.getToolType(i);
        return (motionEvent.isFromSource(8194) || !motionEvent.isFromSource(16386) || !(toolType == 2 || toolType == 4) || (mwVar = ((ct) getPointerIconService()).a) == null) ? super.onResolvePointerIcon(motionEvent, i) : j50.c(getContext(), mwVar);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(ns7 ns7Var) {
        hy1 hy1VarA;
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(bn1.F());
        }
        vs7 vs7Var = this.x;
        if (vs7Var != null) {
            us7 us7Var = this.w;
            us7Var.getClass();
            ui8 ui8Var = (ui8) vs7Var.a.q;
            if (!ui8Var.q || ui8Var.u) {
                return;
            }
            try {
                hy1VarA = us7Var.a(new qs7(vs7Var, (byte) 1));
            } catch (CancellationException unused) {
                if (!ui8Var.t) {
                    if (ui8Var.u) {
                        hpb.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    ui8Var.a();
                    ui8Var.u = true;
                }
                hy1VarA = null;
            }
            hy1 hy1Var = vs7Var.d;
            if (hy1Var != null) {
                hy1Var.cancel();
            }
            vs7Var.d = hy1VarA;
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        eh7 eh7Var;
        if (this.u) {
            int[] iArr = pj5.a;
            eh7 eh7Var2 = eh7.q;
            if (i != 0) {
                eh7Var = i != 1 ? null : eh7.t;
            } else {
                eh7Var = eh7Var2;
            }
            if (eh7Var != null) {
                eh7Var2 = eh7Var;
            }
            setLayoutDirection(eh7Var2);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        upd updVar;
        if (Build.VERSION.SDK_INT < 31 || (updVar = this.Z0) == null) {
            return;
        }
        updVar.a(this, getSemanticsOwner(), getCoroutineContext(), consumer);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        O();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(ns7 ns7Var) {
        vs7 vs7Var = this.x;
        if (vs7Var != null) {
            ui8 ui8Var = (ui8) vs7Var.a.q;
            if (ui8Var.q && !ui8Var.u) {
                hy1 hy1Var = vs7Var.d;
                if (hy1Var != null) {
                    hy1Var.cancel();
                }
                vs7Var.d = null;
                return;
            }
            if (ui8Var.t) {
                return;
            }
            if (!ui8Var.u) {
                hpb.a("ManagedValuesStore tried to leave composition twice. Is the store installed in multiple places?");
            }
            if (!ui8Var.v.i()) {
                hpb.a("Attempted to start retaining exited values with pending exited values");
            }
            ui8Var.u = false;
        }
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public final void onTouchModeChanged(boolean z) {
        getInputModeManager().a.setValue(new l27(z ? 1 : 2));
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        bu buVar = this.R;
        buVar.getClass();
        zt.u(buVar, longSparseArray);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        boolean zF;
        this.W0 = true;
        super.onWindowFocusChanged(z);
        if (!z || Build.VERSION.SDK_INT >= 30 || getShowLayoutBounds() == (zF = bn1.F())) {
            return;
        }
        setShowLayoutBounds(zF);
        m(getRoot());
    }

    public final boolean q(MotionEvent motionEvent, amb ambVar) {
        if (ambVar == amb.w) {
            return true;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return 0.0f <= x && x <= ((float) getWidth()) && 0.0f <= y && y <= ((float) getHeight());
    }

    public final boolean r(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.H0) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        byte b = 1;
        if (!isFocused()) {
            fj5 fj5VarD = pj5.d(i);
            int iD = fj5VarD != null ? fj5VarD.d() : 7;
            Boolean boolF = ((uj5) getFocusOwner()).f(iD, rect != null ? new b1d(rect.left, rect.top, rect.right, rect.bottom) : null, new ss(iD, (byte) 0));
            Boolean bool = Boolean.TRUE;
            if (!e77.i(boolF, bool)) {
                if (!e77.i(((uj5) getFocusOwner()).f(iD, null, new ss(iD, b)), bool)) {
                    if (hasFocus() && as4.O(iD)) {
                        return ((uj5) getFocusOwner()).i(iD);
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final void s(float[] fArr) {
        D();
        vl8.h(fArr, this.s0);
        qt.P(fArr, Float.intBitsToFloat((int) (this.w0 >> 32)), Float.intBitsToFloat((int) (this.w0 & 4294967295L)), this.q0);
    }

    public void setAccessibilityEventBatchIntervalMillis(long j) {
        this.Q.z = j;
    }

    public final void setComposeViewContext(x03 x03Var) {
        x03 x03Var2 = this.q;
        if (x03Var == x03Var2) {
            return;
        }
        if (isAttachedToWindow()) {
            x03Var2.b();
            x03Var.e();
            if (x03Var.d() != x03Var2.d()) {
                ss7 ss7VarH = x03Var2.d().h();
                ss7VarH.f(this.R);
                ss7VarH.f(this);
                ss7 ss7VarH2 = x03Var.d().h();
                ss7VarH2.a(this);
                ss7VarH2.a(this.R);
            }
        }
        this.q = x03Var;
        setCoroutineContext(x03Var.c().k());
        this.w = new at(x03Var.c());
    }

    public final void setComposeViewContextIncrementedDuringInit$androidx_compose_ui_ui(boolean z) {
        this.X0 = z;
    }

    public final void setConfiguration(Configuration configuration) {
        this.d0.setValue(configuration);
    }

    public final void setContentCaptureManager$androidx_compose_ui_ui(bu buVar) {
        this.R = buVar;
    }

    public void setCoroutineContext(yb3 yb3Var) {
        this.G = yb3Var;
    }

    public final void setFrameEndScheduler$androidx_compose_ui_ui(us7 us7Var) {
        this.w = us7Var;
    }

    public final void setLastMatrixRecalculationAnimationTime$androidx_compose_ui_ui(long j) {
        this.u0 = j;
    }

    public final void setOnReadyForComposition(gt5 gt5Var) {
        getDerivedIsAttached();
        if (isAttachedToWindow() || this.X0) {
            gt5Var.j(this.q);
        } else {
            this.x0 = gt5Var;
        }
    }

    public final void setPlayNavigationSoundEffect$androidx_compose_ui_ui(ut5 ut5Var) {
        this.S0 = ut5Var;
    }

    /* JADX INFO: renamed from: setPrimaryDirectionalMotionAxisOverride-r2epLt8$androidx_compose_ui_ui, reason: not valid java name */
    public final void m12x1bdbc61b(uz6 uz6Var) {
        this.v = uz6Var;
    }

    public void setShowLayoutBounds(boolean z) {
        this.j0 = z;
    }

    public void setUncaughtExceptionHandler(bhd bhdVar) {
        this.n0.getClass();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final long t(long j) {
        D();
        long jB = vl8.b(j, this.s0);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.w0 >> 32)) + Float.intBitsToFloat((int) (jB >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.w0 & 4294967295L)) + Float.intBitsToFloat((int) (jB & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    public final void u(boolean z) {
        pn3 pn3Var = this.n0;
        if (((ai2) pn3Var.e).X() || ((h4a) ((pq6) pn3Var.f).t).u != 0) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            try {
                if (pn3Var.n(z ? this.U0 : this.V0)) {
                    requestLayout();
                }
                pn3Var.b(false);
                getRectManager().a();
                if (this.a0) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.a0 = false;
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
    }

    public final void v(ci7 ci7Var, long j) {
        pn3 pn3Var = this.n0;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            pn3Var.o(ci7Var, j);
            if (!((ai2) pn3Var.e).X()) {
                pn3Var.b(false);
                getRectManager().a();
                this.V0.b();
                if (this.a0) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.a0 = false;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    public final boolean w(int i) {
        if (!fj5.b(i, 7) && !fj5.b(i, 8)) {
            Integer numC = pj5.c(i);
            if (numC == null) {
                throw lra.g("Invalid focus direction");
            }
            int iIntValue = numC.intValue();
            lk5 lk5VarG = ((uj5) getFocusOwner()).g();
            if (lk5VarG == null) {
                ds.r("findNextViewInEmbeddedView called when owner does not have anything focused.");
                return false;
            }
            Integer numC2 = pj5.c(i);
            if (numC2 == null) {
                throw lra.g("Invalid focus direction");
            }
            int iIntValue2 = numC2.intValue();
            hzi hziVar = rn3.S(lk5VarG).H;
            View interopView = hziVar != null ? hziVar.getInteropView() : null;
            View viewFindFocus = findFocus();
            FocusFinder focusFinder = FocusFinder.getInstance();
            View rootView = getRootView();
            rootView.getClass();
            View viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, viewFindFocus, iIntValue2);
            if (viewFindNextFocus == null || interopView == null || !qt.k(interopView, viewFindNextFocus)) {
                viewFindNextFocus = null;
            }
            if (viewFindNextFocus != null) {
                return pj5.b(viewFindNextFocus, Integer.valueOf(iIntValue), null);
            }
        }
        return false;
    }

    public final void x() {
        p3a p3aVar;
        as asVarM14getAutofillManager;
        Object[] objArr;
        if (this.h0) {
            pzf pzfVar = getSnapshotObserver().a;
            x5a x5aVar = new x5a((byte) 13);
            synchronized (pzfVar.g) {
                h4a h4aVar = pzfVar.f;
                int i = h4aVar.u;
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    objArr = h4aVar.q;
                    if (i2 >= i) {
                        break;
                    }
                    ozf ozfVar = (ozf) objArr[i2];
                    ozfVar.g(x5aVar);
                    if (!(ozfVar.a().e != 0)) {
                        i3++;
                    } else if (i3 > 0) {
                        Object[] objArr2 = h4aVar.q;
                        objArr2[i2 - i3] = objArr2[i2];
                    }
                    i2++;
                }
                int i4 = i - i3;
                Arrays.fill(objArr, i4, i, (Object) null);
                h4aVar.u = i4;
            }
            this.h0 = false;
        }
        pz pzVar = this.k0;
        if (pzVar != null) {
            e(pzVar);
        }
        if (d() && (asVarM14getAutofillManager = m14getAutofillManager()) != null) {
            b3a b3aVar = asVarM14getAutofillManager.z;
            if (b3aVar.d == 0 && asVarM14getAutofillManager.A) {
                asVarM14getAutofillManager.q.a();
                asVarM14getAutofillManager.A = false;
            }
            if (b3aVar.d != 0) {
                asVarM14getAutofillManager.A = true;
            }
        }
        while (this.K0.k() && this.K0.h(0) != null) {
            int i5 = this.K0.b;
            int i6 = 0;
            while (true) {
                p3aVar = this.K0;
                if (i6 < i5) {
                    et5 et5Var = (et5) p3aVar.h(i6);
                    this.K0.p(i6, null);
                    if (et5Var != null) {
                        et5Var.b();
                    }
                    i6++;
                }
            }
            p3aVar.n(0, i5);
        }
    }

    public final void y(ci7 ci7Var) {
        pt ptVar = this.Q;
        ptVar.O = true;
        if (ptVar.s()) {
            ptVar.u(ci7Var);
        }
        bu buVar = this.R;
        buVar.x = true;
        if (buVar.e()) {
            buVar.y.j(woi.a);
        }
    }

    public final void z(ci7 ci7Var, boolean z, boolean z2, boolean z3) {
        ci7 ci7VarV;
        ci7 ci7VarV2;
        pn3 pn3Var = this.n0;
        if (!z) {
            if (pn3Var.u(ci7Var, z2) && z3) {
                I(ci7Var);
                return;
            }
            return;
        }
        ai2 ai2Var = (ai2) pn3Var.e;
        ci7 ci7Var2 = ci7Var.A;
        gi7 gi7Var = ci7Var.Z;
        if (ci7Var2 == null) {
            j17.c("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int iOrdinal = gi7Var.d.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return;
            }
            if (iOrdinal != 2 && iOrdinal != 3) {
                if (iOrdinal != 4) {
                    qp3.c();
                    return;
                }
                if (!gi7Var.e || z2) {
                    gi7Var.e = true;
                    gi7Var.p.N = true;
                    if (ci7Var.j0) {
                        return;
                    }
                    if ((e77.i(ci7Var.L(), Boolean.TRUE) || pn3.i(ci7Var)) && ((ci7VarV = ci7Var.v()) == null || !ci7VarV.Z.e)) {
                        ai2Var.m(ci7Var, s87.q);
                    } else if ((ci7Var.K() || pn3.j(ci7Var)) && ((ci7VarV2 = ci7Var.v()) == null || !ci7VarV2.r())) {
                        ai2Var.m(ci7Var, s87.u);
                    }
                    if (pn3Var.c || !z3) {
                        return;
                    }
                    I(ci7Var);
                    return;
                }
                return;
            }
        }
        ((h4a) pn3Var.h).b(new ta9(ci7Var, true, z2));
    }

    public zr getAutofill() {
        return this.f0;
    }

    /* JADX INFO: renamed from: getAutofillManager, reason: merged with bridge method [inline-methods] */
    public as m14getAutofillManager() {
        return this.g0;
    }

    public ru getDragAndDropManager() {
        return this.H;
    }

    /* JADX INFO: renamed from: getLayoutNodes, reason: merged with bridge method [inline-methods] */
    public a3a m17getLayoutNodes() {
        return this.N;
    }

    /* JADX INFO: renamed from: getUiMediaScope, reason: merged with bridge method [inline-methods] */
    public aoi m19getUiMediaScope() {
        return null;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i;
        layoutParamsGenerateDefaultLayoutParams.height = i2;
        addViewInLayout(view, -1, layoutParamsGenerateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }

    public static /* synthetic */ void getAndroidViewsHandler$androidx_compose_ui_ui$annotations() {
    }

    @g14
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$androidx_compose_ui_ui$annotations() {
    }

    public static /* synthetic */ void getPlayNavigationSoundEffect$androidx_compose_ui_ui$annotations() {
    }

    /* JADX INFO: renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$androidx_compose_ui_ui$annotations, reason: not valid java name */
    public static /* synthetic */ void m10xffbed104() {
    }

    public static /* synthetic */ void getRoot$annotations() {
    }

    @g14
    public static /* synthetic */ void getTextInputService$annotations() {
    }

    public static /* synthetic */ void getUiMediaScope$annotations() {
    }

    public static /* synthetic */ void getWindowInfo$annotations() {
    }

    public static /* synthetic */ void get_uiMediaScope$androidx_compose_ui_ui$annotations() {
    }

    public chd getRootForTest() {
        return this;
    }

    public View getView() {
        return this;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    public final void setUncaughtExceptionHandler$androidx_compose_ui_ui(bhd bhdVar) {
    }

    public final void set_uiMediaScope$androidx_compose_ui_ui(aoi aoiVar) {
    }
}
