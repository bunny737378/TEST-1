package defpackage;

import android.view.View;
import android.view.translation.ViewTranslationCallback;

/* JADX INFO: loaded from: classes2.dex */
public final class r50 implements ViewTranslationCallback {
    public static final r50 a = new r50();

    public final boolean onClearTranslation(View view) {
        et5 et5Var;
        view.getClass();
        bu contentCaptureManager$androidx_compose_ui_ui = ((gt) view).getContentCaptureManager$androidx_compose_ui_ui();
        contentCaptureManager$androidx_compose_ui_ui.getClass();
        contentCaptureManager$androidx_compose_ui_ui.w = wt.q;
        p47 p47VarD = contentCaptureManager$androidx_compose_ui_ui.d();
        Object[] objArr = p47VarD.c;
        long[] jArr = p47VarD.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        y3a y3aVar = ((ti) objArr[(i << 3) + i3]).a.d.q;
                        Object objG = y3aVar.g(i8e.F);
                        if (objG == null) {
                            objG = null;
                        }
                        if (objG != null) {
                            Object objG2 = y3aVar.g(u7e.n);
                            k4 k4Var = (k4) (objG2 != null ? objG2 : null);
                            if (k4Var != null && (et5Var = (et5) k4Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean onHideTranslation(View view) {
        gt5 gt5Var;
        view.getClass();
        bu contentCaptureManager$androidx_compose_ui_ui = ((gt) view).getContentCaptureManager$androidx_compose_ui_ui();
        contentCaptureManager$androidx_compose_ui_ui.getClass();
        contentCaptureManager$androidx_compose_ui_ui.w = wt.q;
        p47 p47VarD = contentCaptureManager$androidx_compose_ui_ui.d();
        Object[] objArr = p47VarD.c;
        long[] jArr = p47VarD.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        y3a y3aVar = ((ti) objArr[(i << 3) + i3]).a.d.q;
                        Object objG = y3aVar.g(i8e.F);
                        if (objG == null) {
                            objG = null;
                        }
                        if (e77.i(objG, Boolean.TRUE)) {
                            Object objG2 = y3aVar.g(u7e.m);
                            k4 k4Var = (k4) (objG2 != null ? objG2 : null);
                            if (k4Var != null && (gt5Var = (gt5) k4Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean onShowTranslation(View view) {
        gt5 gt5Var;
        view.getClass();
        bu contentCaptureManager$androidx_compose_ui_ui = ((gt) view).getContentCaptureManager$androidx_compose_ui_ui();
        contentCaptureManager$androidx_compose_ui_ui.getClass();
        contentCaptureManager$androidx_compose_ui_ui.w = wt.t;
        p47 p47VarD = contentCaptureManager$androidx_compose_ui_ui.d();
        Object[] objArr = p47VarD.c;
        long[] jArr = p47VarD.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        y3a y3aVar = ((ti) objArr[(i << 3) + i3]).a.d.q;
                        Object objG = y3aVar.g(i8e.F);
                        if (objG == null) {
                            objG = null;
                        }
                        if (e77.i(objG, Boolean.FALSE)) {
                            Object objG2 = y3aVar.g(u7e.m);
                            k4 k4Var = (k4) (objG2 != null ? objG2 : null);
                            if (k4Var != null && (gt5Var = (gt5) k4Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }
}
