package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedDispatcher;
import com.cinopsys.movieshows.R;
import defpackage.a80;
import defpackage.ai2;
import defpackage.b80;
import defpackage.bid;
import defpackage.d90;
import defpackage.dzi;
import defpackage.fsc;
import defpackage.ge;
import defpackage.ggg;
import defpackage.lv3;
import defpackage.m70;
import defpackage.n70;
import defpackage.oc;
import defpackage.ppc;
import defpackage.qph;
import defpackage.qq5;
import defpackage.r0j;
import defpackage.rpe;
import defpackage.rph;
import defpackage.sph;
import defpackage.tph;
import defpackage.uj9;
import defpackage.uph;
import defpackage.vmb;
import defpackage.x4;
import defpackage.xph;
import defpackage.z6e;
import defpackage.z8a;
import defpackage.zj9;
import defpackage.zph;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class Toolbar extends ViewGroup {
    public View A;
    public Context B;
    public int C;
    public int D;
    public int E;
    public final int F;
    public final int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public bid L;
    public int M;
    public int N;
    public final int O;
    public CharSequence P;
    public CharSequence Q;
    public ColorStateList R;
    public ColorStateList S;
    public boolean T;
    public boolean U;
    public final ArrayList V;
    public final ArrayList W;
    public final int[] a0;
    public final ai2 b0;
    public ArrayList c0;
    public final z8a d0;
    public zph e0;
    public ge f0;
    public rph g0;
    public boolean h0;
    public n70 i0;
    public OnBackInvokedDispatcher j0;
    public boolean k0;
    public final m70 l0;
    public ActionMenuView q;
    public d90 t;
    public d90 u;
    public a80 v;
    public b80 w;
    public final Drawable x;
    public final CharSequence y;
    public a80 z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.O = 8388627;
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.a0 = new int[2];
        this.b0 = new ai2(new qph(this, (byte) 1));
        this.c0 = new ArrayList();
        this.d0 = new z8a(this, (byte) 9);
        this.l0 = new m70((Object) this, (byte) 8);
        Context context2 = getContext();
        int[] iArr = ppc.w;
        fsc fscVarN = fsc.n(context2, attributeSet, iArr, R.attr.toolbarStyle);
        dzi.g(this, context, iArr, attributeSet, (TypedArray) fscVarN.u, R.attr.toolbarStyle);
        TypedArray typedArray = (TypedArray) fscVarN.u;
        this.D = typedArray.getResourceId(28, 0);
        this.E = typedArray.getResourceId(19, 0);
        this.O = typedArray.getInteger(0, 8388627);
        this.F = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.K = dimensionPixelOffset;
        this.J = dimensionPixelOffset;
        this.I = dimensionPixelOffset;
        this.H = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.H = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.I = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.J = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.K = dimensionPixelOffset5;
        }
        this.G = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        bid bidVar = this.L;
        bidVar.h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            bidVar.e = dimensionPixelSize;
            bidVar.a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            bidVar.f = dimensionPixelSize2;
            bidVar.b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            bidVar.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.M = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.N = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.x = fscVarN.g(4);
        this.y = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.B = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableG = fscVarN.g(16);
        if (drawableG != null) {
            setNavigationIcon(drawableG);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableG2 = fscVarN.g(11);
        if (drawableG2 != null) {
            setLogo(drawableG2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(fscVarN.f(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(fscVarN.f(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        fscVarN.p();
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new ggg(getContext());
    }

    public static sph h() {
        sph sphVar = new sph(-2, -2);
        sphVar.b = (byte) 0;
        sphVar.a = 8388627;
        return sphVar;
    }

    public static sph i(ViewGroup.LayoutParams layoutParams) {
        boolean z = layoutParams instanceof sph;
        if (z) {
            sph sphVar = (sph) layoutParams;
            sph sphVar2 = new sph(sphVar);
            sphVar2.b = (byte) 0;
            sphVar2.b = sphVar.b;
            return sphVar2;
        }
        if (z) {
            sph sphVar3 = new sph((sph) layoutParams);
            sphVar3.b = (byte) 0;
            return sphVar3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            sph sphVar4 = new sph(layoutParams);
            sphVar4.b = (byte) 0;
            return sphVar4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        sph sphVar5 = new sph(marginLayoutParams);
        sphVar5.b = (byte) 0;
        ((ViewGroup.MarginLayoutParams) sphVar5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) sphVar5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) sphVar5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) sphVar5).bottomMargin = marginLayoutParams.bottomMargin;
        return sphVar5;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i, ArrayList arrayList) {
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        arrayList.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                sph sphVar = (sph) childAt.getLayoutParams();
                if (sphVar.b == 0 && s(childAt)) {
                    int i3 = sphVar.a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            View childAt2 = getChildAt(i4);
            sph sphVar2 = (sph) childAt2.getLayoutParams();
            if (sphVar2.b == 0 && s(childAt2)) {
                int i5 = sphVar2.a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i5, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z) {
        sph sphVarI;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            sphVarI = h();
        } else {
            sphVarI = !checkLayoutParams(layoutParams) ? i(layoutParams) : (sph) layoutParams;
        }
        sphVarI.b = (byte) 1;
        if (!z || this.A == null) {
            addView(view, sphVarI);
        } else {
            view.setLayoutParams(sphVarI);
            this.W.add(view);
        }
    }

    public final void c() {
        if (this.z == null) {
            a80 a80Var = new a80(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.z = a80Var;
            a80Var.setImageDrawable(this.x);
            this.z.setContentDescription(this.y);
            sph sphVarH = h();
            sphVarH.a = (this.F & 112) | 8388611;
            sphVarH.b = (byte) 2;
            this.z.setLayoutParams(sphVarH);
            this.z.setOnClickListener(new oc(this, (byte) 2));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof sph);
    }

    public final void d() {
        if (this.L == null) {
            bid bidVar = new bid();
            bidVar.a = 0;
            bidVar.b = 0;
            bidVar.c = Integer.MIN_VALUE;
            bidVar.d = Integer.MIN_VALUE;
            bidVar.e = 0;
            bidVar.f = 0;
            bidVar.g = false;
            bidVar.h = false;
            this.L = bidVar;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.q;
        if (actionMenuView.H == null) {
            uj9 uj9Var = (uj9) actionMenuView.getMenu();
            if (this.g0 == null) {
                this.g0 = new rph(this);
            }
            this.q.setExpandedActionViewsExclusive(true);
            uj9Var.c(this.g0, this.B);
            t();
        }
    }

    public final void f() {
        if (this.q == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.q = actionMenuView;
            actionMenuView.setPopupTheme(this.C);
            this.q.setOnMenuItemClickListener(this.d0);
            ActionMenuView actionMenuView2 = this.q;
            vmb vmbVar = new vmb((Object) this, (byte) 10);
            actionMenuView2.getClass();
            actionMenuView2.M = vmbVar;
            sph sphVarH = h();
            sphVarH.a = (this.F & 112) | 8388613;
            this.q.setLayoutParams(sphVarH);
            b(this.q, false);
        }
    }

    public final void g() {
        if (this.v == null) {
            this.v = new a80(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            sph sphVarH = h();
            sphVarH.a = (this.F & 112) | 8388611;
            this.v.setLayoutParams(sphVarH);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        sph sphVar = new sph(context, attributeSet);
        sphVar.a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ppc.b);
        sphVar.a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        sphVar.b = (byte) 0;
        return sphVar;
    }

    public CharSequence getCollapseContentDescription() {
        a80 a80Var = this.z;
        if (a80Var != null) {
            return a80Var.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        a80 a80Var = this.z;
        if (a80Var != null) {
            return a80Var.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        bid bidVar = this.L;
        if (bidVar != null) {
            return bidVar.g ? bidVar.a : bidVar.b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.N;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        bid bidVar = this.L;
        if (bidVar != null) {
            return bidVar.a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        bid bidVar = this.L;
        if (bidVar != null) {
            return bidVar.b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        bid bidVar = this.L;
        if (bidVar != null) {
            return bidVar.g ? bidVar.b : bidVar.a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.M;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        uj9 uj9Var;
        ActionMenuView actionMenuView = this.q;
        return (actionMenuView == null || (uj9Var = actionMenuView.H) == null || !uj9Var.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.N, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.M, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        b80 b80Var = this.w;
        if (b80Var != null) {
            return b80Var.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        b80 b80Var = this.w;
        if (b80Var != null) {
            return b80Var.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.q.getMenu();
    }

    public View getNavButtonView() {
        return this.v;
    }

    public CharSequence getNavigationContentDescription() {
        a80 a80Var = this.v;
        if (a80Var != null) {
            return a80Var.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        a80 a80Var = this.v;
        if (a80Var != null) {
            return a80Var.getDrawable();
        }
        return null;
    }

    public ge getOuterActionMenuPresenter() {
        return this.f0;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.q.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.B;
    }

    public int getPopupTheme() {
        return this.C;
    }

    public CharSequence getSubtitle() {
        return this.Q;
    }

    public final TextView getSubtitleTextView() {
        return this.u;
    }

    public CharSequence getTitle() {
        return this.P;
    }

    public int getTitleMarginBottom() {
        return this.K;
    }

    public int getTitleMarginEnd() {
        return this.I;
    }

    public int getTitleMarginStart() {
        return this.H;
    }

    public int getTitleMarginTop() {
        return this.J;
    }

    public final TextView getTitleTextView() {
        return this.t;
    }

    public lv3 getWrapper() {
        Drawable drawable;
        zph zphVar = this.e0;
        if (zphVar == null) {
            zphVar = new zph();
            zphVar.n = 0;
            zphVar.a = this;
            zphVar.h = getTitle();
            zphVar.i = getSubtitle();
            zphVar.g = zphVar.h != null;
            zphVar.f = getNavigationIcon();
            fsc fscVarN = fsc.n(getContext(), null, ppc.a, R.attr.actionBarStyle);
            TypedArray typedArray = (TypedArray) fscVarN.u;
            zphVar.o = fscVarN.g(15);
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                zphVar.g = true;
                zphVar.h = text;
                if ((zphVar.b & 8) != 0) {
                    setTitle(text);
                    if (zphVar.g) {
                        dzi.i(getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                zphVar.i = text2;
                if ((zphVar.b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable drawableG = fscVarN.g(20);
            if (drawableG != null) {
                zphVar.e = drawableG;
                zphVar.c();
            }
            Drawable drawableG2 = fscVarN.g(17);
            if (drawableG2 != null) {
                zphVar.d = drawableG2;
                zphVar.c();
            }
            if (zphVar.f == null && (drawable = zphVar.o) != null) {
                zphVar.f = drawable;
                if ((zphVar.b & 4) != 0) {
                    setNavigationIcon(drawable);
                } else {
                    setNavigationIcon((Drawable) null);
                }
            }
            zphVar.a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = zphVar.c;
                if (view != null && (zphVar.b & 16) != 0) {
                    removeView(view);
                }
                zphVar.c = viewInflate;
                if (viewInflate != null && (zphVar.b & 16) != 0) {
                    addView(viewInflate);
                }
                zphVar.a(zphVar.b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                d();
                this.L.a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.D = resourceId2;
                d90 d90Var = this.t;
                if (d90Var != null) {
                    d90Var.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.E = resourceId3;
                d90 d90Var2 = this.u;
                if (d90Var2 != null) {
                    d90Var2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            fscVarN.p();
            if (R.string.abc_action_bar_up_description != zphVar.n) {
                zphVar.n = R.string.abc_action_bar_up_description;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i = zphVar.n;
                    zphVar.j = i != 0 ? getContext().getString(i) : null;
                    zphVar.b();
                }
            }
            zphVar.j = getNavigationContentDescription();
            setNavigationOnClickListener(new xph(zphVar));
            this.e0 = zphVar;
        }
        return zphVar;
    }

    public final int j(View view, int i) {
        sph sphVar = (sph) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = sphVar.a & 112;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.O & 112;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) sphVar).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i4 = ((ViewGroup.MarginLayoutParams) sphVar).topMargin;
        if (iMax < i4) {
            iMax = i4;
        } else {
            int i5 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i6 = ((ViewGroup.MarginLayoutParams) sphVar).bottomMargin;
            if (i5 < i6) {
                iMax = Math.max(0, iMax - (i6 - i5));
            }
        }
        return paddingTop + iMax;
    }

    public final void m() {
        ArrayList arrayList = this.c0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            getMenu().removeItem(((MenuItem) obj).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.b0.u).iterator();
        while (it.hasNext()) {
            ((qq5) it.next()).a.j();
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.c0 = currentMenuItems2;
    }

    public final boolean n(View view) {
        return view.getParent() == this || this.W.contains(view);
    }

    public final int o(View view, int i, int i2, int[] iArr) {
        sph sphVar = (sph) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) sphVar).leftMargin - iArr[0];
        int iMax = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int iJ = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iJ, iMax + measuredWidth, view.getMeasuredHeight() + iJ);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) sphVar).rightMargin + iMax;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        t();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.l0);
        t();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.U = false;
        }
        if (!this.U) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.U = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.U = false;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0249  */
    /* JADX WARN: Code duplicated, block: B:101:0x026b  */
    /* JADX WARN: Code duplicated, block: B:103:0x026e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0280 A[LOOP:0: B:105:0x027e->B:106:0x0280, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x0298 A[LOOP:1: B:108:0x0296->B:109:0x0298, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:112:0x02b8 A[LOOP:2: B:111:0x02b6->B:112:0x02b8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x02fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:117:0x0303  */
    /* JADX WARN: Code duplicated, block: B:120:0x030a A[LOOP:3: B:119:0x0308->B:120:0x030a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:49:0x0116 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0118  */
    /* JADX WARN: Code duplicated, block: B:51:0x011b  */
    /* JADX WARN: Code duplicated, block: B:53:0x011f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0122  */
    /* JADX WARN: Code duplicated, block: B:66:0x0155  */
    /* JADX WARN: Code duplicated, block: B:68:0x0159  */
    /* JADX WARN: Code duplicated, block: B:70:0x016a  */
    /* JADX WARN: Code duplicated, block: B:71:0x016c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0178  */
    /* JADX WARN: Code duplicated, block: B:75:0x0184  */
    /* JADX WARN: Code duplicated, block: B:76:0x018e  */
    /* JADX WARN: Code duplicated, block: B:78:0x019b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x019d  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:86:0x01da  */
    /* JADX WARN: Code duplicated, block: B:87:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:89:0x0201  */
    /* JADX WARN: Code duplicated, block: B:91:0x0209 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x020b  */
    /* JADX WARN: Code duplicated, block: B:94:0x020f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0223  */
    /* JADX WARN: Code duplicated, block: B:98:0x0246  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iO;
        int iP;
        int iMax;
        int iMin;
        boolean zS;
        boolean zS2;
        int measuredHeight;
        d90 d90Var;
        ArrayList arrayList;
        int size;
        int iO2;
        int i5;
        int size2;
        int i6;
        int i7;
        int size3;
        int i8;
        int i9;
        int measuredWidth;
        int i10;
        int i11;
        int i12;
        int size4;
        d90 d90Var2;
        sph sphVar;
        sph sphVar2;
        int i13;
        boolean z2;
        int i14;
        int i15;
        int paddingTop;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int iMax2;
        int i22;
        int i23;
        int i24;
        int i25;
        b80 b80Var;
        View view;
        ActionMenuView actionMenuView;
        a80 a80Var;
        boolean z3 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i26 = width - paddingRight;
        int[] iArr = this.a0;
        iArr[1] = 0;
        iArr[0] = 0;
        WeakHashMap weakHashMap = dzi.a;
        int minimumHeight = getMinimumHeight();
        int iMin2 = minimumHeight >= 0 ? Math.min(minimumHeight, i4 - i2) : 0;
        if (s(this.v)) {
            a80 a80Var2 = this.v;
            if (z3) {
                iP = p(a80Var2, i26, iMin2, iArr);
                iO = paddingLeft;
            } else {
                iO = o(a80Var2, paddingLeft, iMin2, iArr);
            }
            if (s(this.z)) {
                a80Var = this.z;
                if (z3) {
                    iP = p(a80Var, iP, iMin2, iArr);
                } else {
                    iO = o(a80Var, iO, iMin2, iArr);
                }
            }
            if (s(this.q)) {
                actionMenuView = this.q;
                if (z3) {
                    iO = o(actionMenuView, iO, iMin2, iArr);
                } else {
                    iP = p(actionMenuView, iP, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iO);
            iArr[1] = Math.max(0, currentContentInsetRight - (i26 - iP));
            iMax = Math.max(iO, currentContentInsetLeft);
            iMin = Math.min(iP, i26 - currentContentInsetRight);
            if (s(this.A)) {
                view = this.A;
                if (z3) {
                    iMin = p(view, iMin, iMin2, iArr);
                } else {
                    iMax = o(view, iMax, iMin2, iArr);
                }
            }
            if (s(this.w)) {
                b80Var = this.w;
                if (z3) {
                    iMin = p(b80Var, iMin, iMin2, iArr);
                } else {
                    iMax = o(b80Var, iMax, iMin2, iArr);
                }
            }
            zS = s(this.t);
            zS2 = s(this.u);
            if (zS) {
                sph sphVar3 = (sph) this.t.getLayoutParams();
                measuredHeight = this.t.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) sphVar3).topMargin + ((ViewGroup.MarginLayoutParams) sphVar3).bottomMargin;
            } else {
                measuredHeight = 0;
            }
            if (zS2) {
                sph sphVar4 = (sph) this.u.getLayoutParams();
                measuredHeight = this.u.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) sphVar4).topMargin + ((ViewGroup.MarginLayoutParams) sphVar4).bottomMargin + measuredHeight;
            }
            if (!zS) {
                if (zS2) {
                    d90Var = this.u;
                }
                arrayList = this.V;
                a(3, arrayList);
                size = arrayList.size();
                iO2 = iMax;
                for (i5 = 0; i5 < size; i5++) {
                    iO2 = o((View) arrayList.get(i5), iO2, iMin2, iArr);
                }
                a(5, arrayList);
                size2 = arrayList.size();
                for (i6 = 0; i6 < size2; i6++) {
                    iMin = p((View) arrayList.get(i6), iMin, iMin2, iArr);
                }
                a(1, arrayList);
                int i27 = iArr[0];
                i7 = iArr[1];
                size3 = arrayList.size();
                i8 = i27;
                i9 = 0;
                measuredWidth = 0;
                while (i9 < size3) {
                    View view2 = (View) arrayList.get(i9);
                    sph sphVar5 = (sph) view2.getLayoutParams();
                    int i28 = i7;
                    int i29 = ((ViewGroup.MarginLayoutParams) sphVar5).leftMargin - i8;
                    int i30 = ((ViewGroup.MarginLayoutParams) sphVar5).rightMargin - i28;
                    int iMax3 = Math.max(0, i29);
                    int iMax4 = Math.max(0, i30);
                    int iMax5 = Math.max(0, -i29);
                    int iMax6 = Math.max(0, -i30);
                    measuredWidth += view2.getMeasuredWidth() + iMax3 + iMax4;
                    i9++;
                    i8 = iMax5;
                    i7 = iMax6;
                }
                i11 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
                i12 = measuredWidth + i11;
                if (i11 >= iO2) {
                    if (i12 > iMin) {
                        iO2 = i11 - (i12 - iMin);
                    } else {
                        iO2 = i11;
                    }
                }
                size4 = arrayList.size();
                for (i10 = 0; i10 < size4; i10++) {
                    iO2 = o((View) arrayList.get(i10), iO2, iMin2, iArr);
                }
                arrayList.clear();
            }
            d90Var = this.t;
            if (zS2) {
                d90Var2 = this.u;
            } else {
                d90Var2 = this.t;
            }
            sphVar = (sph) d90Var.getLayoutParams();
            sphVar2 = (sph) d90Var2.getLayoutParams();
            i13 = measuredHeight;
            z2 = (!zS && this.t.getMeasuredWidth() > 0) || (zS2 && this.u.getMeasuredWidth() > 0);
            i14 = this.O & 112;
            i15 = iMax;
            if (i14 != 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) sphVar).topMargin + this.J;
            } else if (i14 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i13) / 2;
                i22 = ((ViewGroup.MarginLayoutParams) sphVar).topMargin + this.J;
                if (iMax2 < i22) {
                    iMax2 = i22;
                } else {
                    i23 = (((height - paddingBottom) - i13) - iMax2) - paddingTop2;
                    i24 = ((ViewGroup.MarginLayoutParams) sphVar).bottomMargin;
                    i25 = this.K;
                    if (i23 < i24 + i25) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) sphVar2).bottomMargin + i25) - i23));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) sphVar2).bottomMargin) - this.K) - i13;
            }
            if (z3) {
                if (z2) {
                    i19 = this.H;
                } else {
                    i19 = 0;
                }
                int i31 = i19 - iArr[1];
                iMin -= Math.max(0, i31);
                iArr[1] = Math.max(0, -i31);
                if (zS) {
                    sph sphVar6 = (sph) this.t.getLayoutParams();
                    int measuredWidth2 = iMin - this.t.getMeasuredWidth();
                    int measuredHeight2 = this.t.getMeasuredHeight() + paddingTop;
                    this.t.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                    i20 = measuredWidth2 - this.I;
                    paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) sphVar6).bottomMargin;
                } else {
                    i20 = iMin;
                }
                if (zS2) {
                    int i32 = paddingTop + ((ViewGroup.MarginLayoutParams) ((sph) this.u.getLayoutParams())).topMargin;
                    this.u.layout(iMin - this.u.getMeasuredWidth(), i32, iMin, this.u.getMeasuredHeight() + i32);
                    i21 = iMin - this.I;
                } else {
                    i21 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i20, i21);
                }
                iMax = i15;
            } else {
                if (z2) {
                    i16 = this.H;
                } else {
                    i16 = 0;
                }
                int i33 = i16 - iArr[0];
                iMax = Math.max(0, i33) + i15;
                iArr[0] = Math.max(0, -i33);
                if (zS) {
                    sph sphVar7 = (sph) this.t.getLayoutParams();
                    int measuredWidth3 = this.t.getMeasuredWidth() + iMax;
                    int measuredHeight3 = this.t.getMeasuredHeight() + paddingTop;
                    this.t.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                    i17 = measuredWidth3 + this.I;
                    paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) sphVar7).bottomMargin;
                } else {
                    i17 = iMax;
                }
                if (zS2) {
                    int i34 = paddingTop + ((ViewGroup.MarginLayoutParams) ((sph) this.u.getLayoutParams())).topMargin;
                    int measuredWidth4 = this.u.getMeasuredWidth() + iMax;
                    this.u.layout(iMax, i34, measuredWidth4, this.u.getMeasuredHeight() + i34);
                    i18 = measuredWidth4 + this.I;
                } else {
                    i18 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i17, i18);
                }
            }
            arrayList = this.V;
            a(3, arrayList);
            size = arrayList.size();
            iO2 = iMax;
            while (i5 < size) {
                iO2 = o((View) arrayList.get(i5), iO2, iMin2, iArr);
            }
            a(5, arrayList);
            size2 = arrayList.size();
            while (i6 < size2) {
                iMin = p((View) arrayList.get(i6), iMin, iMin2, iArr);
            }
            a(1, arrayList);
            int i210 = iArr[0];
            i7 = iArr[1];
            size3 = arrayList.size();
            i8 = i210;
            i9 = 0;
            measuredWidth = 0;
            while (i9 < size3) {
                View view3 = (View) arrayList.get(i9);
                sph sphVar8 = (sph) view3.getLayoutParams();
                int i211 = i7;
                int i212 = ((ViewGroup.MarginLayoutParams) sphVar8).leftMargin - i8;
                int i35 = ((ViewGroup.MarginLayoutParams) sphVar8).rightMargin - i211;
                int iMax7 = Math.max(0, i212);
                int iMax8 = Math.max(0, i35);
                int iMax9 = Math.max(0, -i212);
                int iMax10 = Math.max(0, -i35);
                measuredWidth += view3.getMeasuredWidth() + iMax7 + iMax8;
                i9++;
                i8 = iMax9;
                i7 = iMax10;
            }
            i11 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i12 = measuredWidth + i11;
            if (i11 >= iO2) {
                if (i12 > iMin) {
                    iO2 = i11 - (i12 - iMin);
                } else {
                    iO2 = i11;
                }
            }
            size4 = arrayList.size();
            while (i10 < size4) {
                iO2 = o((View) arrayList.get(i10), iO2, iMin2, iArr);
            }
            arrayList.clear();
        }
        iO = paddingLeft;
        iP = i26;
        if (s(this.z)) {
            a80Var = this.z;
            if (z3) {
                iP = p(a80Var, iP, iMin2, iArr);
            } else {
                iO = o(a80Var, iO, iMin2, iArr);
            }
        }
        if (s(this.q)) {
            actionMenuView = this.q;
            if (z3) {
                iO = o(actionMenuView, iO, iMin2, iArr);
            } else {
                iP = p(actionMenuView, iP, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iO);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i26 - iP));
        iMax = Math.max(iO, currentContentInsetLeft2);
        iMin = Math.min(iP, i26 - currentContentInsetRight2);
        if (s(this.A)) {
            view = this.A;
            if (z3) {
                iMin = p(view, iMin, iMin2, iArr);
            } else {
                iMax = o(view, iMax, iMin2, iArr);
            }
        }
        if (s(this.w)) {
            b80Var = this.w;
            if (z3) {
                iMin = p(b80Var, iMin, iMin2, iArr);
            } else {
                iMax = o(b80Var, iMax, iMin2, iArr);
            }
        }
        zS = s(this.t);
        zS2 = s(this.u);
        if (zS) {
            sph sphVar9 = (sph) this.t.getLayoutParams();
            measuredHeight = this.t.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) sphVar9).topMargin + ((ViewGroup.MarginLayoutParams) sphVar9).bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (zS2) {
            sph sphVar10 = (sph) this.u.getLayoutParams();
            measuredHeight = this.u.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) sphVar10).topMargin + ((ViewGroup.MarginLayoutParams) sphVar10).bottomMargin + measuredHeight;
        }
        if (!zS) {
            if (zS2) {
                d90Var = this.u;
            }
            arrayList = this.V;
            a(3, arrayList);
            size = arrayList.size();
            iO2 = iMax;
            while (i5 < size) {
                iO2 = o((View) arrayList.get(i5), iO2, iMin2, iArr);
            }
            a(5, arrayList);
            size2 = arrayList.size();
            while (i6 < size2) {
                iMin = p((View) arrayList.get(i6), iMin, iMin2, iArr);
            }
            a(1, arrayList);
            int i213 = iArr[0];
            i7 = iArr[1];
            size3 = arrayList.size();
            i8 = i213;
            i9 = 0;
            measuredWidth = 0;
            while (i9 < size3) {
                View view4 = (View) arrayList.get(i9);
                sph sphVar11 = (sph) view4.getLayoutParams();
                int i214 = i7;
                int i215 = ((ViewGroup.MarginLayoutParams) sphVar11).leftMargin - i8;
                int i36 = ((ViewGroup.MarginLayoutParams) sphVar11).rightMargin - i214;
                int iMax11 = Math.max(0, i215);
                int iMax12 = Math.max(0, i36);
                int iMax13 = Math.max(0, -i215);
                int iMax14 = Math.max(0, -i36);
                measuredWidth += view4.getMeasuredWidth() + iMax11 + iMax12;
                i9++;
                i8 = iMax13;
                i7 = iMax14;
            }
            i11 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i12 = measuredWidth + i11;
            if (i11 >= iO2) {
                if (i12 > iMin) {
                    iO2 = i11 - (i12 - iMin);
                } else {
                    iO2 = i11;
                }
            }
            size4 = arrayList.size();
            while (i10 < size4) {
                iO2 = o((View) arrayList.get(i10), iO2, iMin2, iArr);
            }
            arrayList.clear();
        }
        d90Var = this.t;
        if (zS2) {
            d90Var2 = this.u;
        } else {
            d90Var2 = this.t;
        }
        sphVar = (sph) d90Var.getLayoutParams();
        sphVar2 = (sph) d90Var2.getLayoutParams();
        i13 = measuredHeight;
        if (zS) {
        }
        i14 = this.O & 112;
        i15 = iMax;
        if (i14 != 48) {
            paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) sphVar).topMargin + this.J;
        } else if (i14 != 80) {
            iMax2 = (((height - paddingTop2) - paddingBottom) - i13) / 2;
            i22 = ((ViewGroup.MarginLayoutParams) sphVar).topMargin + this.J;
            if (iMax2 < i22) {
                iMax2 = i22;
            } else {
                i23 = (((height - paddingBottom) - i13) - iMax2) - paddingTop2;
                i24 = ((ViewGroup.MarginLayoutParams) sphVar).bottomMargin;
                i25 = this.K;
                if (i23 < i24 + i25) {
                    iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) sphVar2).bottomMargin + i25) - i23));
                }
            }
            paddingTop = paddingTop2 + iMax2;
        } else {
            paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) sphVar2).bottomMargin) - this.K) - i13;
        }
        if (z3) {
            if (z2) {
                i19 = this.H;
            } else {
                i19 = 0;
            }
            int i37 = i19 - iArr[1];
            iMin -= Math.max(0, i37);
            iArr[1] = Math.max(0, -i37);
            if (zS) {
                sph sphVar12 = (sph) this.t.getLayoutParams();
                int measuredWidth5 = iMin - this.t.getMeasuredWidth();
                int measuredHeight4 = this.t.getMeasuredHeight() + paddingTop;
                this.t.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                i20 = measuredWidth5 - this.I;
                paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) sphVar12).bottomMargin;
            } else {
                i20 = iMin;
            }
            if (zS2) {
                int i38 = paddingTop + ((ViewGroup.MarginLayoutParams) ((sph) this.u.getLayoutParams())).topMargin;
                this.u.layout(iMin - this.u.getMeasuredWidth(), i38, iMin, this.u.getMeasuredHeight() + i38);
                i21 = iMin - this.I;
            } else {
                i21 = iMin;
            }
            if (z2) {
                iMin = Math.min(i20, i21);
            }
            iMax = i15;
        } else {
            if (z2) {
                i16 = this.H;
            } else {
                i16 = 0;
            }
            int i39 = i16 - iArr[0];
            iMax = Math.max(0, i39) + i15;
            iArr[0] = Math.max(0, -i39);
            if (zS) {
                sph sphVar13 = (sph) this.t.getLayoutParams();
                int measuredWidth6 = this.t.getMeasuredWidth() + iMax;
                int measuredHeight5 = this.t.getMeasuredHeight() + paddingTop;
                this.t.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                i17 = measuredWidth6 + this.I;
                paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) sphVar13).bottomMargin;
            } else {
                i17 = iMax;
            }
            if (zS2) {
                int i310 = paddingTop + ((ViewGroup.MarginLayoutParams) ((sph) this.u.getLayoutParams())).topMargin;
                int measuredWidth7 = this.u.getMeasuredWidth() + iMax;
                this.u.layout(iMax, i310, measuredWidth7, this.u.getMeasuredHeight() + i310);
                i18 = measuredWidth7 + this.I;
            } else {
                i18 = iMax;
            }
            if (z2) {
                iMax = Math.max(i17, i18);
            }
        }
        arrayList = this.V;
        a(3, arrayList);
        size = arrayList.size();
        iO2 = iMax;
        while (i5 < size) {
            iO2 = o((View) arrayList.get(i5), iO2, iMin2, iArr);
        }
        a(5, arrayList);
        size2 = arrayList.size();
        while (i6 < size2) {
            iMin = p((View) arrayList.get(i6), iMin, iMin2, iArr);
        }
        a(1, arrayList);
        int i216 = iArr[0];
        i7 = iArr[1];
        size3 = arrayList.size();
        i8 = i216;
        i9 = 0;
        measuredWidth = 0;
        while (i9 < size3) {
            View view5 = (View) arrayList.get(i9);
            sph sphVar14 = (sph) view5.getLayoutParams();
            int i217 = i7;
            int i218 = ((ViewGroup.MarginLayoutParams) sphVar14).leftMargin - i8;
            int i311 = ((ViewGroup.MarginLayoutParams) sphVar14).rightMargin - i217;
            int iMax15 = Math.max(0, i218);
            int iMax16 = Math.max(0, i311);
            int iMax17 = Math.max(0, -i218);
            int iMax18 = Math.max(0, -i311);
            measuredWidth += view5.getMeasuredWidth() + iMax15 + iMax16;
            i9++;
            i8 = iMax17;
            i7 = iMax18;
        }
        i11 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
        i12 = measuredWidth + i11;
        if (i11 >= iO2) {
            if (i12 > iMin) {
                iO2 = i11 - (i12 - iMin);
            } else {
                iO2 = i11;
            }
        }
        size4 = arrayList.size();
        while (i10 < size4) {
            iO2 = o((View) arrayList.get(i10), iO2, iMin2, iArr);
        }
        arrayList.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        char c;
        Object[] objArr;
        int iK;
        int iMax;
        int iCombineMeasuredStates;
        int iK2;
        int iL;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean z = r0j.a;
        int i3 = 0;
        if (getLayoutDirection() == 1) {
            objArr = true;
            c = 0;
        } else {
            c = 1;
            objArr = false;
        }
        if (s(this.v)) {
            r(this.v, i, 0, i2, this.G);
            iK = k(this.v) + this.v.getMeasuredWidth();
            iMax = Math.max(0, l(this.v) + this.v.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.v.getMeasuredState());
        } else {
            iK = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (s(this.z)) {
            r(this.z, i, 0, i2, this.G);
            iK = k(this.z) + this.z.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.z) + this.z.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.z.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iK);
        int iMax4 = Math.max(0, currentContentInsetStart - iK);
        Object[] objArr2 = objArr;
        int[] iArr = this.a0;
        iArr[objArr2 == true ? 1 : 0] = iMax4;
        if (s(this.q)) {
            r(this.q, i, iMax3, i2, this.G);
            iK2 = k(this.q) + this.q.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.q) + this.q.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.q.getMeasuredState());
        } else {
            iK2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iK2);
        iArr[c] = Math.max(0, currentContentInsetEnd - iK2);
        if (s(this.A)) {
            iMax5 += q(this.A, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.A) + this.A.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.A.getMeasuredState());
        }
        if (s(this.w)) {
            iMax5 += q(this.w, i, iMax5, i2, 0, iArr);
            iMax = Math.max(iMax, l(this.w) + this.w.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.w.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (((sph) childAt.getLayoutParams()).b == 0 && s(childAt)) {
                iMax5 += q(childAt, i, iMax5, i2, 0, iArr);
                int iMax6 = Math.max(iMax, l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax6;
            } else {
                iMax5 = iMax5;
            }
        }
        int i5 = iMax5;
        int i6 = this.J + this.K;
        int i7 = this.H + this.I;
        if (s(this.t)) {
            q(this.t, i, i5 + i7, i2, i6, iArr);
            int iK3 = k(this.t) + this.t.getMeasuredWidth();
            iL = l(this.t) + this.t.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.t.getMeasuredState());
            iMax2 = iK3;
        } else {
            iL = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (s(this.u)) {
            iMax2 = Math.max(iMax2, q(this.u, i, i5 + i7, i2, iL + i6, iArr));
            iL += l(this.u) + this.u.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.u.getMeasuredState());
        }
        if (s(this.t) || s(this.u)) {
            iL += i6;
        }
        int iMax7 = Math.max(iMax, iL);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i5 + iMax2;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax7;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16);
        if (!this.h0) {
            i3 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i8 = 0; i8 < childCount2; i8++) {
            View childAt2 = getChildAt(i8);
            if (s(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i3 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i3);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof uph)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        uph uphVar = (uph) parcelable;
        super.onRestoreInstanceState(uphVar.q);
        ActionMenuView actionMenuView = this.q;
        uj9 uj9Var = actionMenuView != null ? actionMenuView.H : null;
        int i = uphVar.u;
        if (i != 0 && this.g0 != null && uj9Var != null && (menuItemFindItem = uj9Var.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (uphVar.v) {
            m70 m70Var = this.l0;
            removeCallbacks(m70Var);
            post(m70Var);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        d();
        bid bidVar = this.L;
        boolean z = i == 1;
        if (z == bidVar.g) {
            return;
        }
        bidVar.g = z;
        if (!bidVar.h) {
            bidVar.a = bidVar.e;
            bidVar.b = bidVar.f;
            return;
        }
        if (z) {
            int i2 = bidVar.d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = bidVar.e;
            }
            bidVar.a = i2;
            int i3 = bidVar.c;
            if (i3 == Integer.MIN_VALUE) {
                i3 = bidVar.f;
            }
            bidVar.b = i3;
            return;
        }
        int i4 = bidVar.c;
        if (i4 == Integer.MIN_VALUE) {
            i4 = bidVar.e;
        }
        bidVar.a = i4;
        int i5 = bidVar.d;
        if (i5 == Integer.MIN_VALUE) {
            i5 = bidVar.f;
        }
        bidVar.b = i5;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ge geVar;
        zj9 zj9Var;
        uph uphVar = new uph(super.onSaveInstanceState());
        rph rphVar = this.g0;
        if (rphVar != null && (zj9Var = rphVar.t) != null) {
            uphVar.u = zj9Var.a;
        }
        ActionMenuView actionMenuView = this.q;
        uphVar.v = (actionMenuView == null || (geVar = actionMenuView.L) == null || !geVar.j()) ? false : true;
        return uphVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.T = false;
        }
        if (!this.T) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.T = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.T = false;
        return true;
    }

    public final int p(View view, int i, int i2, int[] iArr) {
        sph sphVar = (sph) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) sphVar).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iJ = j(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iJ, iMax, view.getMeasuredHeight() + iJ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) sphVar).leftMargin);
    }

    public final int q(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void r(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean s(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.k0 != z) {
            this.k0 = z;
            t();
        }
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        a80 a80Var = this.z;
        if (a80Var != null) {
            a80Var.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.z.setImageDrawable(drawable);
        } else {
            a80 a80Var = this.z;
            if (a80Var != null) {
                a80Var.setImageDrawable(this.x);
            }
        }
    }

    public void setCollapsible(boolean z) {
        this.h0 = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.N) {
            this.N = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.M) {
            this.M = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(Drawable drawable) {
        b80 b80Var = this.w;
        if (drawable != null) {
            if (b80Var == null) {
                b80Var = new b80(getContext(), null, 0);
                this.w = b80Var;
            }
            if (!n(b80Var)) {
                b(this.w, true);
            }
        } else if (b80Var != null && n(b80Var)) {
            removeView(this.w);
            this.W.remove(this.w);
        }
        b80 b80Var2 = this.w;
        if (b80Var2 != null) {
            b80Var2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.w == null) {
            this.w = new b80(getContext(), null, 0);
        }
        b80 b80Var = this.w;
        if (b80Var != null) {
            b80Var.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        a80 a80Var = this.v;
        if (a80Var != null) {
            a80Var.setContentDescription(charSequence);
            z6e.i0(this.v, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!n(this.v)) {
                b(this.v, true);
            }
        } else {
            a80 a80Var = this.v;
            if (a80Var != null && n(a80Var)) {
                removeView(this.v);
                this.W.remove(this.v);
            }
        }
        a80 a80Var2 = this.v;
        if (a80Var2 != null) {
            a80Var2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.v.setOnClickListener(onClickListener);
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.q.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.C != i) {
            this.C = i;
            if (i == 0) {
                this.B = getContext();
            } else {
                this.B = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        d90 d90Var = this.u;
        if (!zIsEmpty) {
            if (d90Var == null) {
                Context context = getContext();
                d90 d90Var2 = new d90(context, null);
                this.u = d90Var2;
                d90Var2.setSingleLine();
                this.u.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.E;
                if (i != 0) {
                    this.u.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.S;
                if (colorStateList != null) {
                    this.u.setTextColor(colorStateList);
                }
            }
            if (!n(this.u)) {
                b(this.u, true);
            }
        } else if (d90Var != null && n(d90Var)) {
            removeView(this.u);
            this.W.remove(this.u);
        }
        d90 d90Var3 = this.u;
        if (d90Var3 != null) {
            d90Var3.setText(charSequence);
        }
        this.Q = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.S = colorStateList;
        d90 d90Var = this.u;
        if (d90Var != null) {
            d90Var.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        d90 d90Var = this.t;
        if (!zIsEmpty) {
            if (d90Var == null) {
                Context context = getContext();
                d90 d90Var2 = new d90(context, null);
                this.t = d90Var2;
                d90Var2.setSingleLine();
                this.t.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.D;
                if (i != 0) {
                    this.t.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.R;
                if (colorStateList != null) {
                    this.t.setTextColor(colorStateList);
                }
            }
            if (!n(this.t)) {
                b(this.t, true);
            }
        } else if (d90Var != null && n(d90Var)) {
            removeView(this.t);
            this.W.remove(this.t);
        }
        d90 d90Var3 = this.t;
        if (d90Var3 != null) {
            d90Var3.setText(charSequence);
        }
        this.P = charSequence;
    }

    public void setTitleMarginBottom(int i) {
        this.K = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.I = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.H = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.J = i;
        requestLayout();
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.R = colorStateList;
        d90 d90Var = this.t;
        if (d90Var != null) {
            d90Var.setTextColor(colorStateList);
        }
    }

    public final void t() {
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = x4.a(this);
            rph rphVar = this.g0;
            byte b = 0;
            byte b2 = 1;
            boolean z = (rphVar == null || rphVar.t == null || onBackInvokedDispatcherA == null || !isAttachedToWindow() || !this.k0) ? false : true;
            OnBackInvokedDispatcher onBackInvokedDispatcher = this.j0;
            if (!z) {
                if (onBackInvokedDispatcher != null) {
                    x4.n(onBackInvokedDispatcher, this.i0);
                    this.j0 = null;
                    return;
                }
                return;
            }
            if (onBackInvokedDispatcher == null) {
                n70 n70Var = this.i0;
                if (n70Var == null) {
                    n70 n70Var2 = new n70(new qph(this, b), b2);
                    this.i0 = n70Var2;
                    n70Var = n70Var2;
                }
                x4.m(onBackInvokedDispatcherA, n70Var);
                this.j0 = onBackInvokedDispatcherA;
            }
        }
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(rpe.O(getContext(), i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setOnMenuItemClickListener(tph tphVar) {
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(rpe.O(getContext(), i));
    }

    public void setLogo(int i) {
        setLogo(rpe.O(getContext(), i));
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public Toolbar(Context context) {
        this(context, null);
    }
}
