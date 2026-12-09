package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes.dex */
public abstract class rjg {
    public static final bmb a = new bmb(mp4.q, null);

    public static final vjg a(PointerInputEventHandler pointerInputEventHandler) {
        return new vjg(null, null, null, pointerInputEventHandler);
    }

    public static final sr9 b(sr9 sr9Var, Object obj, PointerInputEventHandler pointerInputEventHandler) {
        return sr9Var.K(new pjg(obj, null, null, pointerInputEventHandler, 6));
    }

    public static final sr9 c(sr9 sr9Var, Object obj, Object obj2, PointerInputEventHandler pointerInputEventHandler) {
        return sr9Var.K(new pjg(obj, obj2, null, pointerInputEventHandler, 4));
    }

    public static final sr9 d(sr9 sr9Var, Object[] objArr, PointerInputEventHandler pointerInputEventHandler) {
        return sr9Var.K(new pjg(null, null, objArr, pointerInputEventHandler, 3));
    }
}
