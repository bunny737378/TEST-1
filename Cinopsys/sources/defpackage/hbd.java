package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import android.util.TypedValue;
import com.cinopsys.movieshows.R;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class hbd {
    public static hbd g;
    public WeakHashMap a;
    public final WeakHashMap b = new WeakHashMap(0);
    public TypedValue c;
    public boolean d;
    public v70 e;
    public static final PorterDuff.Mode f = PorterDuff.Mode.SRC_IN;
    public static final gbd h = new gbd(6);

    public static synchronized hbd c() {
        hbd hbdVar;
        hbdVar = g;
        if (hbdVar == null) {
            hbdVar = new hbd();
            g = hbdVar;
        }
        return hbdVar;
    }

    public static synchronized PorterDuffColorFilter f(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        gbd gbdVar = h;
        gbdVar.getClass();
        int i2 = (31 + i) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) gbdVar.c(Integer.valueOf(mode.hashCode() + i2));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
        }
        return porterDuffColorFilter;
    }

    public static void i(Drawable drawable, xbh xbhVar, int[] iArr) {
        ColorStateList colorStateList;
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        PorterDuffColorFilter porterDuffColorFilterF = null;
        if (xbhVar.t) {
            colorStateList = (ColorStateList) xbhVar.u;
        } else {
            if (!xbhVar.q) {
                drawable.clearColorFilter();
                return;
            }
            colorStateList = null;
        }
        PorterDuff.Mode mode = xbhVar.q ? (PorterDuff.Mode) xbhVar.v : f;
        if (colorStateList != null && mode != null) {
            porterDuffColorFilterF = f(colorStateList.getColorForState(iArr, 0), mode);
        }
        drawable.setColorFilter(porterDuffColorFilterF);
    }

    public final void a(Context context, int i, ColorStateList colorStateList) {
        WeakHashMap weakHashMap = this.a;
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
            this.a = weakHashMap;
        }
        j2g j2gVar = (j2g) weakHashMap.get(context);
        if (j2gVar == null) {
            j2gVar = new j2g(0);
            this.a.put(context, j2gVar);
        }
        int i2 = j2gVar.u;
        if (i2 != 0 && i <= j2gVar.q[i2 - 1]) {
            j2gVar.c(i, colorStateList);
            return;
        }
        if (i2 >= j2gVar.q.length) {
            int i3 = (i2 + 1) << 2;
            for (int i4 = 4; i4 < 32; i4++) {
                int i5 = (1 << i4) - 12;
                if (i3 <= i5) {
                    i3 = i5;
                    break;
                }
            }
            int i6 = i3 / 4;
            j2gVar.q = Arrays.copyOf(j2gVar.q, i6);
            j2gVar.t = Arrays.copyOf(j2gVar.t, i6);
        }
        j2gVar.q[i2] = i;
        j2gVar.t[i2] = colorStateList;
        j2gVar.u = i2 + 1;
    }

    public final Drawable b(Context context, int i) {
        LayerDrawable layerDrawableS;
        WeakReference weakReference;
        Drawable drawableNewDrawable;
        TypedValue typedValue = this.c;
        if (typedValue == null) {
            typedValue = new TypedValue();
            this.c = typedValue;
        }
        context.getResources().getValue(i, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            jg8 jg8Var = (jg8) this.b.get(context);
            layerDrawableS = null;
            if (jg8Var != null && (weakReference = (WeakReference) jg8Var.b(j)) != null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    jg8Var.e(j);
                }
            }
            drawableNewDrawable = null;
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        if (this.e != null) {
            if (i == R.drawable.abc_cab_background_top_material) {
                layerDrawableS = new LayerDrawable(new Drawable[]{d(context, R.drawable.abc_cab_background_internal_bg), d(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i == R.drawable.abc_ratingbar_material) {
                layerDrawableS = v70.s(this, context, R.dimen.abc_star_big);
            } else if (i == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawableS = v70.s(this, context, R.dimen.abc_star_medium);
            } else if (i == R.drawable.abc_ratingbar_small_material) {
                layerDrawableS = v70.s(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawableS == null) {
            return layerDrawableS;
        }
        layerDrawableS.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            Drawable.ConstantState constantState2 = layerDrawableS.getConstantState();
            if (constantState2 == null) {
                return layerDrawableS;
            }
            jg8 jg8Var2 = (jg8) this.b.get(context);
            if (jg8Var2 == null) {
                jg8Var2 = new jg8();
                this.b.put(context, jg8Var2);
            }
            jg8Var2.d(j, new WeakReference(constantState2));
            return layerDrawableS;
        }
    }

    public final synchronized Drawable d(Context context, int i) {
        return e(context, i, false);
    }

    public final synchronized Drawable e(Context context, int i, boolean z) {
        Drawable drawableB;
        if (!this.d) {
            this.d = true;
            Drawable drawableD = d(context, R.drawable.abc_vector_test);
            if (drawableD == null || !"android.graphics.drawable.VectorDrawable".equals(drawableD.getClass().getName())) {
                this.d = false;
                throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
        }
        drawableB = b(context, i);
        if (drawableB == null) {
            drawableB = context.getDrawable(i);
        }
        if (drawableB != null) {
            drawableB = h(context, i, z, drawableB);
        }
        if (drawableB != null) {
            zh4.a(drawableB);
        }
        return drawableB;
    }

    public final synchronized ColorStateList g(Context context, int i) {
        ColorStateList colorStateList;
        j2g j2gVar;
        WeakHashMap weakHashMap = this.a;
        colorStateList = (weakHashMap == null || (j2gVar = (j2g) weakHashMap.get(context)) == null) ? null : (ColorStateList) k2g.x(j2gVar, i);
        if (colorStateList == null) {
            v70 v70Var = this.e;
            ColorStateList colorStateListT = v70Var != null ? v70Var.t(context, i) : null;
            if (colorStateListT != null) {
                a(context, i, colorStateListT);
            }
            colorStateList = colorStateListT;
        }
        return colorStateList;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f5 A[RETURN] */
    public final Drawable h(Context context, int i, boolean z, Drawable drawable) {
        int i2;
        PorterDuffColorFilter porterDuffColorFilterF;
        ColorStateList colorStateListG = g(context, i);
        PorterDuff.Mode mode = null;
        if (colorStateListG != null) {
            Drawable drawableMutate = drawable.mutate();
            jz1.P(drawableMutate, colorStateListG);
            if (this.e != null && i == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                jz1.Q(drawableMutate, mode);
            }
            return drawableMutate;
        }
        v70 v70Var = this.e;
        int i3 = R.attr.colorControlNormal;
        if (v70Var != null) {
            if (i == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iC = q7h.c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = w70.b;
                v70.u(drawableFindDrawableByLayerId, iC, mode2);
                v70.u(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), q7h.c(context, R.attr.colorControlNormal), mode2);
                v70.u(layerDrawable.findDrawableByLayerId(android.R.id.progress), q7h.c(context, R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i == R.drawable.abc_ratingbar_material || i == R.drawable.abc_ratingbar_indicator_material || i == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iB = q7h.b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = w70.b;
                v70.u(drawableFindDrawableByLayerId2, iB, mode3);
                v70.u(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), q7h.c(context, R.attr.colorControlActivated), mode3);
                v70.u(layerDrawable2.findDrawableByLayerId(android.R.id.progress), q7h.c(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        if (v70Var != null) {
            PorterDuff.Mode mode4 = w70.b;
            boolean z2 = true;
            if (v70.h((int[]) v70Var.q, i)) {
                i2 = -1;
            } else {
                if (v70.h((int[]) v70Var.u, i)) {
                    i3 = R.attr.colorControlActivated;
                } else {
                    boolean zH = v70.h((int[]) v70Var.v, i);
                    i3 = android.R.attr.colorBackground;
                    if (zH) {
                        mode4 = PorterDuff.Mode.MULTIPLY;
                    } else if (i == R.drawable.abc_list_divider_mtrl_alpha) {
                        i3 = android.R.attr.colorForeground;
                        i2 = 41;
                    } else if (i != R.drawable.abc_dialog_material_background) {
                        i3 = 0;
                        z2 = false;
                    }
                }
                i2 = -1;
            }
            if (z2) {
                Drawable drawableMutate2 = drawable.mutate();
                int iC2 = q7h.c(context, i3);
                synchronized (w70.class) {
                    porterDuffColorFilterF = f(iC2, mode4);
                }
                drawableMutate2.setColorFilter(porterDuffColorFilterF);
                if (i2 != -1) {
                    drawableMutate2.setAlpha(i2);
                    return drawable;
                }
            } else if (z) {
                return null;
            }
        } else if (z) {
            return null;
        }
        return drawable;
    }
}
