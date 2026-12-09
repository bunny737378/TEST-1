package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class w9k extends eak {
    public static boolean n = false;
    public static Method o;
    public static Class p;
    public static Field q;
    public static Field r;
    public final WindowInsets c;
    public u27[] d;
    public u27 e;
    public hak f;
    public u27 g;
    public int h;
    public ed4 i;
    public int j;
    public int k;
    public Rect[][] l;
    public Rect[][] m;

    public w9k(hak hakVar, WindowInsets windowInsets) {
        super(hakVar);
        this.e = null;
        this.l = new Rect[10][];
        this.m = new Rect[10][];
        this.c = windowInsets;
    }

    private ed4 D(View view) {
        Display display;
        if (view == null || (display = view.getDisplay()) == null) {
            return null;
        }
        Point point = new Point();
        display.getRealSize(point);
        if (this.a.a.t()) {
            return ed4.a(point.x, point.y, 0, 0, 0, 0, true);
        }
        ihd ihdVarP = zt.p(display, 0);
        ihd ihdVarP2 = zt.p(display, 1);
        ihd ihdVarP3 = zt.p(display, 2);
        ihd ihdVarP4 = zt.p(display, 3);
        return ed4.a(point.x, point.y, ihdVarP != null ? ihdVarP.a() : 0, ihdVarP2 != null ? ihdVarP2.a() : 0, ihdVarP3 != null ? ihdVarP3.a() : 0, ihdVarP4 != null ? ihdVarP4.a() : 0, false);
    }

    private static List<Rect> E(Rect[][] rectArr, int i) {
        Rect[] rectArr2;
        Rect[] rectArr3 = null;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && (rectArr2 = rectArr[bki.I(i2)]) != null) {
                if (rectArr3 == null) {
                    rectArr3 = rectArr2;
                } else {
                    Rect[] rectArr4 = new Rect[rectArr3.length + rectArr2.length];
                    System.arraycopy(rectArr3, 0, rectArr4, 0, rectArr3.length);
                    System.arraycopy(rectArr2, 0, rectArr4, rectArr3.length, rectArr2.length);
                    rectArr3 = rectArr4;
                }
            }
        }
        return rectArr3 == null ? Collections.EMPTY_LIST : Arrays.asList(rectArr3);
    }

    private Rect[] F(u27 u27Var) {
        ArrayList arrayList = new ArrayList();
        int i = u27Var.a;
        int i2 = u27Var.d;
        int i3 = u27Var.c;
        int i4 = u27Var.b;
        if (i != 0) {
            arrayList.add(new Rect(0, 0, u27Var.a, this.j));
        }
        if (i4 != 0) {
            arrayList.add(new Rect(0, 0, this.k, i4));
        }
        if (i3 != 0) {
            int i5 = this.k;
            arrayList.add(new Rect(i5 - i3, 0, i5, this.j));
        }
        if (i2 != 0) {
            int i6 = this.j;
            arrayList.add(new Rect(0, i6 - i2, this.k, i6));
        }
        return (Rect[]) arrayList.toArray(new Rect[arrayList.size()]);
    }

    private u27 G(int i, boolean z) {
        u27 u27VarA = u27.e;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                u27VarA = u27.a(u27VarA, H(i2, z));
            }
        }
        return u27VarA;
    }

    private u27 I() {
        hak hakVar = this.f;
        return hakVar != null ? hakVar.a.l() : u27.e;
    }

    private u27 J(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!n) {
            L();
        }
        Method method = o;
        if (method != null && p != null && q != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) q.get(r.get(objInvoke));
                if (rect != null) {
                    return u27.b(rect.left, rect.top, rect.right, rect.bottom);
                }
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    private static void L() {
        try {
            o = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            p = cls;
            q = cls.getDeclaredField("mVisibleInsets");
            r = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            q.setAccessible(true);
            r.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        n = true;
    }

    public static boolean M(int i, int i2) {
        return (i & 6) == (i2 & 6);
    }

    @Override // defpackage.eak
    public void A(int i) {
        this.h = i;
    }

    @Override // defpackage.eak
    public void B(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.l = (Rect[][]) rectArr.clone();
    }

    @Override // defpackage.eak
    public void C(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.m = (Rect[][]) rectArr.clone();
    }

    public u27 H(int i, boolean z) {
        u27 u27VarL;
        int i2;
        int i3;
        int iL;
        int iK;
        u27 u27Var = u27.e;
        int i4 = 0;
        if (i != 1) {
            if (i != 2) {
                if (i == 8) {
                    u27[] u27VarArr = this.d;
                    u27VarL = u27VarArr != null ? u27VarArr[bki.I(8)] : null;
                    if (u27VarL != null) {
                        return u27VarL;
                    }
                    u27 u27VarN = n();
                    u27 u27VarI = I();
                    int i5 = u27VarN.d;
                    if (i5 > u27VarI.d) {
                        return u27.b(0, 0, 0, i5);
                    }
                    u27 u27Var2 = this.g;
                    if (u27Var2 != null && !u27Var2.equals(u27Var) && (i2 = this.g.d) > u27VarI.d) {
                        return u27.b(0, 0, 0, i2);
                    }
                } else {
                    if (i == 16) {
                        return m();
                    }
                    if (i == 32) {
                        return k();
                    }
                    if (i == 64) {
                        return o();
                    }
                    if (i == 128) {
                        hak hakVar = this.f;
                        bd4 bd4VarH = hakVar != null ? hakVar.a.h() : h();
                        if (bd4VarH != null) {
                            if (Build.VERSION.SDK_INT >= 28) {
                                int iJ = n50.j(bd4VarH.a);
                                iL = n50.l(bd4VarH.a);
                                iK = n50.k(bd4VarH.a);
                                i4 = n50.i(bd4VarH.a);
                                i3 = iJ;
                            } else {
                                i3 = 0;
                                iL = 0;
                                iK = 0;
                            }
                            return u27.b(i3, iL, iK, i4);
                        }
                    }
                }
            } else {
                if (z) {
                    u27 u27VarI2 = I();
                    u27 u27VarL2 = l();
                    return u27.b(Math.max(u27VarI2.a, u27VarL2.a), 0, Math.max(u27VarI2.c, u27VarL2.c), Math.max(u27VarI2.d, u27VarL2.d));
                }
                if ((this.h & 2) == 0) {
                    u27 u27VarN2 = n();
                    hak hakVar2 = this.f;
                    u27VarL = hakVar2 != null ? hakVar2.a.l() : null;
                    int iMin = u27VarN2.d;
                    if (u27VarL != null) {
                        iMin = Math.min(iMin, u27VarL.d);
                    }
                    return u27.b(u27VarN2.a, 0, u27VarN2.c, iMin);
                }
            }
        } else {
            if (z) {
                return u27.b(0, Math.max(I().b, n().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return u27.b(0, n().b, 0, 0);
            }
        }
        return u27Var;
    }

    public boolean K(int i) {
        if (i != 1 && i != 2) {
            if (i == 4) {
                return false;
            }
            if (i != 8 && i != 128) {
                return true;
            }
        }
        return !H(i, false).equals(u27.e);
    }

    @Override // defpackage.eak
    public void d(View view) {
        this.k = view.getWidth();
        this.j = view.getHeight();
        u27 u27VarJ = J(view);
        if (u27VarJ == null) {
            u27VarJ = u27.e;
        }
        x(u27VarJ);
    }

    @Override // defpackage.eak
    public void e(hak hakVar) {
        hakVar.a.y(this.f);
        u27 u27Var = this.g;
        eak eakVar = hakVar.a;
        eakVar.x(u27Var);
        eakVar.A(this.h);
        eakVar.v(this.i);
        eakVar.B(this.l);
        eakVar.C(this.m);
    }

    @Override // defpackage.eak
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        w9k w9kVar = (w9k) obj;
        return Objects.equals(this.g, w9kVar.g) && M(this.h, w9kVar.h);
    }

    @Override // defpackage.eak
    public List<Rect> f(int i) {
        return E(this.l, i);
    }

    @Override // defpackage.eak
    public List<Rect> g(int i) {
        return E(this.m, i);
    }

    @Override // defpackage.eak
    public u27 i(int i) {
        return G(i, false);
    }

    @Override // defpackage.eak
    public u27 j(int i) {
        return G(i, true);
    }

    @Override // defpackage.eak
    public final u27 n() {
        u27 u27Var = this.e;
        if (u27Var != null) {
            return u27Var;
        }
        WindowInsets windowInsets = this.c;
        u27 u27VarB = u27.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = u27VarB;
        return u27VarB;
    }

    @Override // defpackage.eak
    public void p(View view) {
        this.i = D(view);
    }

    @Override // defpackage.eak
    public void q() {
        for (int i = 1; i <= 512; i <<= 1) {
            int I = bki.I(i);
            this.l[I] = F(i(i));
            if (i != 8) {
                this.m[I] = F(j(i));
            }
        }
    }

    @Override // defpackage.eak
    public hak r(int i, int i2, int i3, int i4) {
        v9k p9kVar;
        hak hakVarC = hak.c(this.c, null);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 36) {
            p9kVar = new u9k(hakVarC);
        } else if (i5 >= 35) {
            p9kVar = new t9k(hakVarC);
        } else if (i5 >= 34) {
            p9kVar = new s9k(hakVarC);
        } else if (i5 >= 31) {
            p9kVar = new r9k(hakVarC);
        } else if (i5 >= 30) {
            p9kVar = new q9k(hakVarC);
        } else {
            p9kVar = i5 >= 29 ? new p9k(hakVarC) : new o9k(hakVarC);
        }
        p9kVar.h(hak.a(n(), i, i2, i3, i4));
        p9kVar.f(hak.a(l(), i, i2, i3, i4));
        return p9kVar.b();
    }

    @Override // defpackage.eak
    public boolean t() {
        return this.c.isRound();
    }

    @Override // defpackage.eak
    public boolean u(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && !K(i2)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.eak
    public void v(ed4 ed4Var) {
        this.i = ed4Var;
    }

    @Override // defpackage.eak
    public void w(u27[] u27VarArr) {
        this.d = u27VarArr;
    }

    @Override // defpackage.eak
    public void x(u27 u27Var) {
        this.g = u27Var;
    }

    @Override // defpackage.eak
    public void y(hak hakVar) {
        this.f = hakVar;
    }

    public w9k(hak hakVar, w9k w9kVar) {
        this(hakVar, new WindowInsets(w9kVar.c));
    }
}
