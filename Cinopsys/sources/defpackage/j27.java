package defpackage;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsetsAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class j27 implements jp6, yg1, s37, udg, yu1, xzc {
    public static final int[] v = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public final /* synthetic */ byte q;
    public Object t;
    public Object u;

    public j27(j27 j27Var) {
        h4a h4aVar;
        this.q = (byte) 7;
        this.t = new h4a(0, new q32[16]);
        this.u = new h4a(0, new q32[16]);
        if (j27Var == null || (h4aVar = (h4a) j27Var.t) == null) {
            return;
        }
        Object[] objArr = h4aVar.q;
        int i = h4aVar.u;
        for (int i2 = 0; i2 < i; i2++) {
            q32 q32Var = (q32) objArr[i2];
            ((h4a) this.t).b(new q32(q32Var.e, q32Var.a, q32Var.b, q32Var.c, q32Var.d));
        }
    }

    public static j27 Y(WindowInsetsAnimation.Bounds bounds) {
        return new j27(bounds);
    }

    public static zn7 q() {
        zn7 zn7Var = new zn7();
        zn7Var.a = true;
        return zn7Var;
    }

    public void A(AttributeSet attributeSet, int i) {
        AbsSeekBar absSeekBar = (AbsSeekBar) this.t;
        fsc fscVarN = fsc.n(absSeekBar.getContext(), attributeSet, v, i);
        Drawable drawableH = fscVarN.h(0);
        if (drawableH != null) {
            if (drawableH instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) drawableH;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable drawableT = T(animationDrawable.getFrame(i2), true);
                    drawableT.setLevel(10000);
                    animationDrawable2.addFrame(drawableT, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(10000);
                drawableH = animationDrawable2;
            }
            absSeekBar.setIndeterminateDrawable(drawableH);
        }
        Drawable drawableH2 = fscVarN.h(1);
        if (drawableH2 != null) {
            absSeekBar.setProgressDrawable(T(drawableH2, false));
        }
        fscVarN.p();
    }

    public final boolean B(ke keVar, uj9 uj9Var) {
        return ((gi) this.t).d(keVar, uj9Var);
    }

    public final void D(ke keVar) {
        gi giVar = (gi) this.t;
        ((ActionMode.Callback) giVar.a).onDestroyActionMode(giVar.b(keVar));
        t70 t70Var = (t70) this.u;
        if (t70Var.N != null) {
            t70Var.D.getDecorView().removeCallbacks(t70Var.O);
        }
        if (t70Var.M != null) {
            e0j e0jVar = t70Var.P;
            if (e0jVar != null) {
                e0jVar.b();
            }
            e0j e0jVarA = dzi.a(t70Var.M);
            e0jVarA.a(0.0f);
            t70Var.P = e0jVarA;
            e0jVarA.d(new l70(this, (byte) 2));
        }
        t70Var.L = null;
        ViewGroup viewGroup = t70Var.R;
        WeakHashMap weakHashMap = dzi.a;
        viewGroup.requestApplyInsets();
        t70Var.L();
    }

    public final boolean E(ke keVar, uj9 uj9Var) {
        ViewGroup viewGroup = ((t70) this.u).R;
        WeakHashMap weakHashMap = dzi.a;
        viewGroup.requestApplyInsets();
        gi giVar = (gi) this.t;
        ActionMode.Callback callback = (ActionMode.Callback) giVar.a;
        zfg zfgVarB = giVar.b(keVar);
        rrf rrfVar = (rrf) giVar.d;
        Menu wk9Var = (Menu) rrfVar.get(uj9Var);
        if (wk9Var == null) {
            wk9Var = new wk9((Context) giVar.b, uj9Var);
            rrfVar.put(uj9Var, wk9Var);
        }
        return callback.onPrepareActionMode(zfgVarB, wk9Var);
    }

    @Override // defpackage.xzc
    public final void F(ujc ujcVar) {
        ujcVar.getClass();
        ((yh1) this.u).j(ujcVar);
    }

    public final void G(List list) {
        boolean zE0;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.t;
        if (!linkedHashMap.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                oag oagVar = (oag) obj;
                Set set = (Set) linkedHashMap.get(oagVar.b().a());
                if (set != null) {
                    Set set2 = set;
                    y46 y46Var = oagVar instanceof y46 ? (y46) oagVar : null;
                    zE0 = ql2.E0(set2, y46Var != null ? y46Var.b : null);
                } else {
                    zE0 = true;
                }
                if (zE0) {
                    arrayList.add(obj);
                }
            }
            list = arrayList;
        }
        ((o69) ((oj8) this.u).t).j(list);
    }

    public final InputMethodManager H() {
        InputMethodManager inputMethodManager = (InputMethodManager) this.u;
        if (inputMethodManager != null) {
            return inputMethodManager;
        }
        Object systemService = ((View) this.t).getContext().getSystemService("input_method");
        systemService.getClass();
        InputMethodManager inputMethodManager2 = (InputMethodManager) systemService;
        this.u = inputMethodManager2;
        return inputMethodManager2;
    }

    public final void I(byte[] bArr) {
        this.t = bArr;
    }

    public final void J(ArrayList arrayList) {
        this.u = arrayList;
    }

    @Override // defpackage.yu1
    public final void K(int[] iArr) {
        iArr[0] = l();
    }

    @Override // defpackage.yu1
    public final List L(int i, int i2, gt5 gt5Var) {
        xm7 xm7VarA;
        bl7 bl7Var = (bl7) this.u;
        if (bl7Var == null) {
            e77.X("prefetchScope");
            throw null;
        }
        u65 u65Var = new u65(gt5Var, (byte) 4);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ml7 ml7Var = ((il7) bl7Var).a;
        syf syfVarR = xw2.r();
        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
        syf syfVarU = xw2.u(syfVarR);
        try {
            boolean z = ml7Var.a;
            f4b f4bVar = ml7Var.d;
            xk7 xk7Var = z ? ml7Var.b : (xk7) f4bVar.getValue();
            if (xk7Var != null) {
                m1d m1dVar = new m1d();
                m1dVar.q = 1;
                List list = (List) xk7Var.k.j(Integer.valueOf(i2));
                int size = list.size();
                int i3 = 0;
                while (i3 < size) {
                    k3b k3bVar = (k3b) list.get(i3);
                    syf syfVarR2 = xw2.r();
                    gt5 gt5VarE2 = syfVarR2 != null ? syfVarR2.e() : null;
                    syf syfVarU2 = xw2.u(syfVarR2);
                    try {
                        int i4 = size;
                        ym7 ym7Var = ((xk7) f4bVar.getValue()).n;
                        xw2.x(syfVarR2, syfVarU2, gt5VarE2);
                        ym7 ym7Var2 = ym7Var == null ? null : ym7Var;
                        if (ym7Var2 != null) {
                            int iIntValue = ((Number) k3bVar.q).intValue();
                            long j = ((g63) k3bVar.t).a;
                            pq6 pq6Var = ml7.u;
                            xm7VarA = ym7Var2.a(iIntValue, j, false, new p9(arrayList2, m1dVar, list, u65Var, i2, xk7Var));
                        } else {
                            xm7VarA = null;
                        }
                        if (xm7VarA != null) {
                            arrayList.add(xm7VarA);
                        }
                        i3++;
                        size = i4;
                    } catch (Throwable th) {
                        xw2.x(syfVarR2, syfVarU2, gt5VarE2);
                        throw th;
                    }
                }
            }
            xw2.x(syfVarR, syfVarU, gt5VarE);
            return arrayList;
        } catch (Throwable th2) {
            xw2.x(syfVarR, syfVarU, gt5VarE);
            throw th2;
        }
    }

    @Override // defpackage.udg
    public final boolean M(x23 x23Var) {
        return true;
    }

    @Override // defpackage.yu1
    public final int N() {
        return (l() - W()) + 1;
    }

    public final void O(mq0 mq0Var) {
        this.t = mq0Var;
    }

    public final void P() {
        this.u = yv2.q;
    }

    public final lie Q(int i) {
        ArrayList arrayList = (ArrayList) this.u;
        int size = arrayList.size() - 1;
        if (i > size) {
            i = size;
        }
        return (lie) arrayList.get(i);
    }

    @Override // defpackage.yu1
    public final void R(int[] iArr) {
        int iV = uh7.V((yk7) ql2.K0(x().p), x().t) + (-x().q);
        if (iV > 0) {
            iV = 0;
        }
        iArr[0] = Math.abs(iV);
    }

    public final Drawable T(Drawable drawable, boolean z) {
        if (!(drawable instanceof LayerDrawable)) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.u) == null) {
                this.u = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i = 0; i < numberOfLayers; i++) {
            int id = layerDrawable.getId(i);
            drawableArr[i] = T(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            layerDrawable2.setId(i2, layerDrawable.getId(i2));
            layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
            layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
            layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
            layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
            layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
            layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
            layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
            layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
            layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
        }
        return layerDrawable2;
    }

    @Override // defpackage.yu1
    public final Object U(int i) {
        int iW = W() + i;
        List list = x().p;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (yg7.J((yk7) obj, x().t) == iW) {
                arrayList.add(obj);
            }
        }
        yk7 yk7Var = (yk7) ql2.M0(arrayList);
        return yk7Var != null ? yk7Var.b : av1.c;
    }

    @Override // defpackage.yu1
    public final int W() {
        return yg7.J((yk7) ql2.K0(x().p), x().t);
    }

    public final WindowInsetsAnimation.Bounds X() {
        j9k.c();
        return j9k.a(((u27) this.t).d(), ((u27) this.u).d());
    }

    @Override // defpackage.yu1
    public final boolean a() {
        return !x().p.isEmpty();
    }

    @Override // defpackage.udg
    public final boolean a0() {
        return true;
    }

    @Override // defpackage.udg
    public final vdg apply() {
        return ((pi7) this.t).e(this.u);
    }

    @Override // defpackage.yu1
    public final w04 b() {
        xk7 xk7VarX = x();
        if (!(xk7VarX instanceof xk7)) {
            xk7VarX = null;
        }
        if (xk7VarX != null) {
            return xk7VarX.i;
        }
        return null;
    }

    @Override // defpackage.jp6
    public final void c(hp6 hp6Var) {
        ((jp6) this.t).c(hp6Var);
        hp6Var.b.v((String) this.u);
    }

    @Override // defpackage.yg1
    public final void d(ih1 ih1Var) {
        ih1Var.getClass();
        ((ki1) this.t).x(ih1Var, (xg1) this.u);
    }

    @Override // defpackage.yu1
    public final int e() {
        xk7 xk7VarX = x();
        if (!(xk7VarX instanceof xk7)) {
            xk7VarX = null;
        }
        if (xk7VarX == null || n() == 0) {
            return -1;
        }
        return ((Number) xk7VarX.l.j(Integer.valueOf(n() - 1))).intValue();
    }

    @Override // defpackage.yg1
    public final void f() {
        xg1 xg1Var;
        ki1 ki1Var = (ki1) this.t;
        synchronized (ki1Var) {
            xg1Var = ki1Var.F;
        }
        if (xg1Var == ((xg1) this.u)) {
            ki1Var.f();
        }
    }

    @Override // defpackage.yu1
    public final int g(int i) {
        int iW = W() + i;
        List list = x().p;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (yg7.J((yk7) obj, x().t) == iW) {
                arrayList.add(obj);
            }
        }
        int size2 = arrayList.size();
        int iMax = 0;
        for (int i3 = 0; i3 < size2; i3++) {
            iMax = Math.max(uh7.a0((yk7) arrayList.get(i3), x().t), iMax);
        }
        return iMax;
    }

    @Override // defpackage.yu1
    public final int h() {
        xk7 xk7VarX = x();
        return (int) (xk7VarX.t == dsa.q ? xk7VarX.i() & 4294967295L : xk7VarX.i() >> 32);
    }

    public final void i(q32 q32Var, int i, int i2, int i3, boolean z) {
        int i4;
        h4a h4aVar = (h4a) this.u;
        int i5 = h4aVar.u;
        boolean z2 = true;
        if (i5 == 0) {
            i4 = 0;
        } else if (i5 == 0) {
            vbd.m("MutableVector is empty.");
            return;
        } else {
            q32 q32Var2 = (q32) h4aVar.q[i5 - 1];
            i4 = q32Var2.b - q32Var2.d;
        }
        if (q32Var == null) {
            int i6 = i - i4;
            q32Var = new q32(z, i, i2 + i3, i6, (i2 - i) + i6);
        } else {
            if (!q32Var.e && !z) {
                z2 = false;
            }
            q32Var.e = z2;
            if (q32Var.a > i) {
                q32Var.a = i;
                q32Var.c = i;
            }
            int i7 = q32Var.b;
            if (i2 > i7) {
                int i8 = i7 - q32Var.d;
                q32Var.b = i2;
                q32Var.d = i2 - i8;
            } else {
                i2 = i7;
            }
            q32Var.b = i2 + i3;
        }
        h4aVar.b(q32Var);
    }

    @Override // defpackage.yu1
    public final void j(int[] iArr) {
        iArr[0] = W();
    }

    public final no0 k() {
        return new no0((mq0) this.t, (yv2) this.u);
    }

    @Override // defpackage.yu1
    public final int l() {
        return yg7.J((yk7) ql2.S0(x().p), x().t);
    }

    @Override // defpackage.xzc
    public final void m(pl3 pl3Var) {
        pl3Var.getClass();
        ((yh1) this.t).j(pl3Var);
    }

    @Override // defpackage.yu1
    public final int n() {
        return x().s;
    }

    public final kq0 o() {
        return new kq0((byte[]) this.t, (ArrayList) this.u);
    }

    public final ue8 p() {
        return new ue8((String) this.t, Collections.unmodifiableList((List) this.u));
    }

    public final void r() {
        ((h4a) this.t).i();
    }

    public final hf5 s(int i) {
        List list = (List) this.t;
        int iG = bn1.G(list);
        if (i > iG) {
            i = iG;
        }
        return (hf5) list.get(i);
    }

    @Override // defpackage.s37
    public final o37 toInstant() {
        throw new pt3(((String) this.t) + " when parsing an Instant from \"" + nal.J((CharSequence) this.u, 64) + '\"');
    }

    public final String toString() {
        switch (this.q) {
            case 7:
                StringBuilder sb = new StringBuilder("ChangeList(changes=[");
                h4a h4aVar = (h4a) this.t;
                Object[] objArr = h4aVar.q;
                int i = h4aVar.u;
                for (int i2 = 0; i2 < i; i2++) {
                    q32 q32Var = (q32) objArr[i2];
                    sb.append(cg5.p(cg5.s(q32Var.c, q32Var.d, "(", ",", ")->("), q32Var.a, ",", q32Var.b, ")"));
                    if (i2 < ((h4a) this.t).u - 1) {
                        sb.append(", ");
                    }
                }
                sb.append("])");
                return sb.toString();
            case 29:
                return "Bounds{lower=" + ((u27) this.t) + " upper=" + ((u27) this.u) + "}";
            default:
                return super.toString();
        }
    }

    public final InputMethodManager u() {
        return (InputMethodManager) ((zj7) this.u).getValue();
    }

    @Override // defpackage.yu1
    public final int v(int i) {
        return W() + i;
    }

    @Override // defpackage.yu1
    public final int w(int i) {
        return 0;
    }

    public final xk7 x() {
        xk7 xk7Var = (xk7) this.t;
        if (xk7Var != null) {
            return xk7Var;
        }
        e77.X("layoutInfo");
        throw null;
    }

    @Override // defpackage.yu1
    public final int y(int i) {
        xk7 xk7VarX = x();
        if (!(xk7VarX instanceof xk7)) {
            xk7VarX = null;
        }
        if (xk7VarX == null) {
            return -1;
        }
        List list = (List) xk7VarX.k.j(Integer.valueOf(i));
        if (list.isEmpty()) {
            return -1;
        }
        return (list.size() + ((Number) ((k3b) ql2.K0(list)).q).intValue()) - 1;
    }

    @Override // defpackage.yu1
    public final void z(int[] iArr) {
        yk7 yk7Var = (yk7) ql2.S0(x().p);
        iArr[0] = Math.abs(((uh7.a0(yk7Var, x().t) + uh7.V(yk7Var, x().t)) + x().v) - x().r);
    }

    public void S() {
    }

    @Override // defpackage.udg
    public final void cancel() {
    }

    public /* synthetic */ j27(View view, byte b) {
        this.q = b;
        this.t = view;
    }

    public /* synthetic */ j27(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    public /* synthetic */ j27(byte b, boolean z) {
        this.q = b;
    }

    public j27(String str) {
        this.q = (byte) 26;
        ysc yscVar = new ysc((byte) 28);
        this.t = str;
        this.u = new n9c(yscVar, (byte) 3);
    }

    public j27(View view) {
        this.q = (byte) 0;
        this.t = view;
        this.u = e77.H(ip7.u, new ok5((Object) this, (byte) 7));
    }

    public j27(EditText editText) {
        this.q = (byte) 12;
        this.t = editText;
        zo4 zo4Var = new zo4(editText);
        this.u = zo4Var;
        editText.addTextChangedListener(zo4Var);
        if (oo4.b == null) {
            synchronized (oo4.a) {
                if (oo4.b == null) {
                    oo4 oo4Var = new oo4();
                    try {
                        oo4.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, oo4.class.getClassLoader());
                    } catch (Throwable unused) {
                    }
                    oo4.b = oo4Var;
                }
            }
        }
        editText.setEditableFactory(oo4.b);
    }

    public j27(ArrayList arrayList, ArrayList arrayList2) {
        this.q = (byte) 13;
        int size = arrayList.size();
        this.t = new int[size];
        this.u = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.t)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.u)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public j27(WindowInsetsAnimation.Bounds bounds) {
        this.q = (byte) 29;
        this.t = l9k.f(bounds);
        this.u = l9k.e(bounds);
    }

    public j27(int i, int i2) {
        this.q = (byte) 13;
        this.t = new int[]{i, i2};
        this.u = new float[]{0.0f, 1.0f};
    }

    public j27(int i, int i2, int i3) {
        this.q = (byte) 13;
        this.t = new int[]{i, i2, i3};
        this.u = new float[]{0.0f, 0.5f, 1.0f};
    }

    public j27(byte b) {
        this.q = b;
        switch (b) {
            case 20:
                this.t = "";
                this.u = new ArrayList();
                break;
            default:
                j27 j27Var = d77.r0;
                this.t = new w1((w1) j27Var.t);
                this.u = Arrays.copyOf((long[]) j27Var.u, 10);
                break;
        }
    }

    public j27(ArrayList arrayList, List list) {
        this.q = (byte) 22;
        list.getClass();
        this.t = list;
        this.u = arrayList;
    }

    public j27(CharSequence charSequence, String str) {
        this.q = (byte) 15;
        charSequence.getClass();
        this.t = str;
        this.u = charSequence;
    }

    public j27(t70 t70Var, gi giVar) {
        this.q = (byte) 3;
        this.u = t70Var;
        this.t = giVar;
    }
}
