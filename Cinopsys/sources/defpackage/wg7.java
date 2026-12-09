package defpackage;

import android.graphics.Bitmap;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class wg7 implements sg7, nkb {
    public static final wg7 q = new wg7();

    public static Typeface b(String str, po5 po5Var, int i) {
        if (i == 0 && e77.i(po5Var, po5.x) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        if (i == 0 && e77.i(po5Var, po5.A) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT_BOLD;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), po5Var.q, i == 1);
    }

    @Override // defpackage.nkb
    public final Typeface a(int i, po5 po5Var) {
        return b(null, po5Var, i);
    }

    @Override // defpackage.sg7
    public final Object d(j56 j56Var, ja3 ja3Var) {
        return Bitmap.createBitmap(new vg7(j56Var));
    }

    @Override // defpackage.nkb
    public final Typeface f(aw5 aw5Var, po5 po5Var, int i) {
        return b(aw5Var.x, po5Var, i);
    }
}
