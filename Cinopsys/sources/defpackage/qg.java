package defpackage;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.EditorInfo;

/* JADX INFO: loaded from: classes2.dex */
public abstract class qg {
    public static Icon a(Uri uri) {
        return Icon.createWithAdaptiveBitmapContentUri(uri);
    }

    public static String b(tg tgVar) {
        if (tgVar instanceof sg) {
            return "image/*";
        }
        if (tgVar instanceof rg) {
            return null;
        }
        qp3.c();
        return null;
    }

    public static boolean c() {
        int i = Build.VERSION.SDK_INT;
        if (i < 33) {
            return i >= 30 && SdkExtensions.getExtensionVersion(30) >= 2;
        }
        return true;
    }

    public static boolean d(Canvas canvas, float f, float f2, float f3, float f4) {
        return canvas.quickReject(f, f2, f3, f4);
    }

    public static boolean e(Canvas canvas, Path path) {
        return canvas.quickReject(path);
    }

    public static boolean f(Canvas canvas, RectF rectF) {
        return canvas.quickReject(rectF);
    }

    public static void g(Window window, boolean z) {
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z ? systemUiVisibility & (-257) : systemUiVisibility | 256);
        window.setDecorFitsSystemWindows(z);
    }

    public static void h(EditorInfo editorInfo, CharSequence charSequence) {
        editorInfo.setInitialSurroundingSubText(charSequence, 0);
    }

    public static void i(Outline outline, ew ewVar) {
        if (ewVar == null) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        outline.setPath(ewVar.a);
    }
}
