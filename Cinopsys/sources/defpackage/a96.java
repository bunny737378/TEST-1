package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a96 extends fu5 implements et5 {
    public static final /* synthetic */ int z = 0;

    static {
        new a96(0, v76.class, "createHazeBackdropRenderer", "createHazeBackdropRenderer()Ldev/chrisbanes/haze/HazeBackdropRenderer;", 1);
    }

    @Override // defpackage.et5
    public final Object b() {
        boolean zU;
        int i = Build.VERSION.SDK_INT;
        if (i < 36) {
            zU = false;
        } else if (i == 37 && e77.i(Build.FINGERPRINT, "robolectric")) {
            zU = true;
        } else {
            int iA = ms.a();
            int i2 = Build.VERSION.PREVIEW_SDK_INT;
            zU = dq4.u(iA);
        }
        if (zU && cs.a()) {
            return new gv();
        }
        return null;
    }
}
