package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public final class fgg {
    public CharSequence A;
    public CharSequence B;
    public final /* synthetic */ ggg E;
    public final Menu a;
    public boolean h;
    public int i;
    public int j;
    public CharSequence k;
    public CharSequence l;
    public int m;
    public char n;
    public int o;
    public char p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public String x;
    public String y;
    public ak9 z;
    public ColorStateList C = null;
    public PorterDuff.Mode D = null;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public boolean f = true;
    public boolean g = true;

    public fgg(ggg gggVar, Menu menu) {
        this.E = gggVar;
        this.a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.E.c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        ggg gggVar = this.E;
        Context context = gggVar.c;
        boolean z = false;
        menuItem.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.l).setIcon(this.m);
        int i = this.v;
        if (i >= 0) {
            menuItem.setShowAsAction(i);
        }
        if (this.y != null) {
            if (context.isRestricted()) {
                ds.r("The android:onClick attribute cannot be used within a restricted context");
                return;
            }
            Object objA = gggVar.d;
            if (objA == null) {
                objA = ggg.a(context);
                gggVar.d = objA;
            }
            String str = this.y;
            egg eggVar = new egg();
            eggVar.b = objA;
            Class<?> cls = objA.getClass();
            try {
                eggVar.c = cls.getMethod(str, egg.d);
                menuItem.setOnMenuItemClickListener(eggVar);
            } catch (Exception e) {
                StringBuilder sbU = lra.u("Couldn't resolve menu item onClick handler ", str, " in class ");
                sbU.append(cls.getName());
                InflateException inflateException = new InflateException(sbU.toString());
                inflateException.initCause(e);
                throw inflateException;
            }
        }
        if (this.r >= 2) {
            if (menuItem instanceof zj9) {
                zj9 zj9Var = (zj9) menuItem;
                zj9Var.x = (zj9Var.x & (-5)) | 4;
            } else if (menuItem instanceof dk9) {
                dk9 dk9Var = (dk9) menuItem;
                hgg hggVar = dk9Var.c;
                try {
                    Method declaredMethod = dk9Var.d;
                    if (declaredMethod == null) {
                        declaredMethod = hggVar.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                        dk9Var.d = declaredMethod;
                    }
                    declaredMethod.invoke(hggVar, Boolean.TRUE);
                } catch (Exception e2) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e2);
                }
            }
        }
        String str2 = this.x;
        if (str2 != null) {
            menuItem.setActionView((View) a(str2, ggg.e, gggVar.a));
            z = true;
        }
        int i2 = this.w;
        if (i2 > 0) {
            if (z) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i2);
            }
        }
        ak9 ak9Var = this.z;
        if (ak9Var != null) {
            if (menuItem instanceof hgg) {
                ((hgg) menuItem).a(ak9Var);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.A;
        boolean z2 = menuItem instanceof hgg;
        if (z2) {
            ((hgg) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            bs.K(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.B;
        if (z2) {
            ((hgg) menuItem).setTooltipText(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            bs.Q(menuItem, charSequence2);
        }
        char c = this.n;
        int i3 = this.o;
        if (z2) {
            ((hgg) menuItem).setAlphabeticShortcut(c, i3);
        } else if (Build.VERSION.SDK_INT >= 26) {
            bs.F(menuItem, c, i3);
        }
        char c2 = this.p;
        int i4 = this.q;
        if (z2) {
            ((hgg) menuItem).setNumericShortcut(c2, i4);
        } else if (Build.VERSION.SDK_INT >= 26) {
            bs.P(menuItem, c2, i4);
        }
        PorterDuff.Mode mode = this.D;
        if (mode != null) {
            if (z2) {
                ((hgg) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                bs.N(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.C;
        if (colorStateList != null) {
            if (z2) {
                ((hgg) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                bs.M(menuItem, colorStateList);
            }
        }
    }
}
