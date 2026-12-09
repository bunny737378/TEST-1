package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.cinopsys.movieshows.R;
import java.lang.reflect.Field;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class dzi {
    public static WeakHashMap a = null;
    public static Field b = null;
    public static boolean c = false;
    public static final tyi d = new tyi();

    public static e0j a(View view) {
        WeakHashMap weakHashMap = a;
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
            a = weakHashMap;
        }
        e0j e0jVar = (e0j) weakHashMap.get(view);
        if (e0jVar != null) {
            return e0jVar;
        }
        e0j e0jVar2 = new e0j(view);
        a.put(view, e0jVar2);
        return e0jVar2;
    }

    public static void b(View view, hak hakVar) {
        WindowInsets windowInsetsB = hakVar.b();
        if (windowInsetsB != null) {
            WindowInsets windowInsetsA = Build.VERSION.SDK_INT >= 30 ? azi.a(view, windowInsetsB) : uyi.a(view, windowInsetsB);
            if (windowInsetsA.equals(windowInsetsB)) {
                return;
            }
            hak.c(windowInsetsA, view);
        }
    }

    public static View.AccessibilityDelegate c(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return zyi.a(view);
        }
        if (c) {
            return null;
        }
        if (b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                c = true;
                return null;
            }
        }
        try {
            Object obj = b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            c = true;
            return null;
        }
    }

    public static String[] d(y70 y70Var) {
        return Build.VERSION.SDK_INT >= 31 ? bzi.a(y70Var) : (String[]) y70Var.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static void e(View view, int i) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = ((CharSequence) new syi((byte) 1).a(view)) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i);
                if (z) {
                    accessibilityEventObtain.getText().add((CharSequence) new syi((byte) 1).a(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                        return;
                    } catch (AbstractMethodError e) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add((CharSequence) new syi((byte) 1).a(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    public static m73 f(y70 y70Var, m73 m73Var) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + m73Var + ", view=" + y70.class.getSimpleName() + "[" + y70Var.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return bzi.b(y70Var, m73Var);
        }
        if (((h6h) y70Var.getTag(R.id.tag_on_receive_content_listener)) == null) {
            return y70Var.b(m73Var);
        }
        m73 m73VarA = h6h.a(y70Var, m73Var);
        if (m73VarA == null) {
            return null;
        }
        return y70Var.b(m73VarA);
    }

    public static void g(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            zyi.b(view, context, iArr, attributeSet, typedArray, i, 0);
        }
    }

    public static void h(View view, n4 n4Var) {
        if (n4Var == null && (c(view) instanceof m4)) {
            n4Var = new n4();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(n4Var == null ? null : n4Var.t);
    }

    public static void i(View view, CharSequence charSequence) {
        new syi((byte) 1).b(view, charSequence);
        tyi tyiVar = d;
        if (charSequence == null) {
            tyiVar.q.remove(view);
            view.removeOnAttachStateChangeListener(tyiVar);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(tyiVar);
        } else {
            tyiVar.q.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(tyiVar);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(tyiVar);
            }
        }
    }
}
