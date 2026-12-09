package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class t60 implements PointerInputEventHandler {
    public static final t60 t = new t60(0);
    public static final t60 u = new t60(1);
    public static final t60 v = new t60(2);
    public final /* synthetic */ byte q;

    public /* synthetic */ t60(byte b) {
        this.q = b;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(omb ombVar, ja3 ja3Var) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
            case 1:
                return woiVar;
            default:
                Object objD = ayg.d(ombVar, null, null, new ysc((byte) 10), ja3Var, 7);
                return objD == jc3.q ? objD : woiVar;
        }
    }
}
