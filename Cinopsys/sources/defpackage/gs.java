package defpackage;

import android.graphics.Canvas;

/* JADX INFO: loaded from: classes.dex */
public abstract class gs {
    public static final Canvas a = new Canvas();

    public static final fs a(hv hvVar) {
        fs fsVar = new fs();
        fsVar.a = new Canvas(p37.b(hvVar));
        return fsVar;
    }

    public static final fs b(Canvas canvas) {
        fs fsVar = new fs();
        fsVar.a = canvas;
        return fsVar;
    }

    public static final Canvas c(my1 my1Var) {
        my1Var.getClass();
        return ((fs) my1Var).a;
    }
}
