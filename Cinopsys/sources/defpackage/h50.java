package defpackage;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h50 {
    public static Method a;

    public static final void a(View view, float[] fArr, float[] fArr2, int[] iArr) {
        vl8.e(fArr);
        c(view, fArr, fArr2, iArr);
    }

    public static void b(ViewTreeObserver viewTreeObserver) {
        try {
            Method declaredMethod = a;
            if (declaredMethod == null) {
                declaredMethod = viewTreeObserver.getClass().getDeclaredMethod("dispatchOnScrollChanged", null);
                declaredMethod.setAccessible(true);
                a = declaredMethod;
            }
            declaredMethod.invoke(viewTreeObserver, null);
        } catch (Exception unused) {
        }
    }

    public static void c(View view, float[] fArr, float[] fArr2, int[] iArr) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            c((View) parent, fArr, fArr2, iArr);
            qt.P(fArr, -view.getScrollX(), -view.getScrollY(), fArr2);
            qt.P(fArr, view.getLeft(), view.getTop(), fArr2);
        } else {
            view.getLocationInWindow(iArr);
            qt.P(fArr, -view.getScrollX(), -view.getScrollY(), fArr2);
            qt.P(fArr, iArr[0], iArr[1], fArr2);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        jn4.e0(matrix, fArr2);
        qt.O(fArr, fArr2);
    }
}
