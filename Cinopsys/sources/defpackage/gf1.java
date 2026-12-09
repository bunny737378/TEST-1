package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class gf1 implements PointerInputEventHandler {
    public final /* synthetic */ byte q;
    public final /* synthetic */ s3h t;

    public /* synthetic */ gf1(s3h s3hVar, byte b) {
        this.q = b;
        this.t = s3hVar;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(omb ombVar, ja3 ja3Var) {
        byte b = this.q;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        s3h s3hVar = this.t;
        switch (b) {
            case 0:
                Object objD = s3hVar.d(ombVar, ja3Var);
                return objD == jc3Var ? objD : woiVar;
            case 1:
                Object objW = s3hVar.w(ombVar, true, ja3Var);
                return objW == jc3Var ? objW : woiVar;
            default:
                Object objW2 = s3hVar.w(ombVar, false, ja3Var);
                return objW2 == jc3Var ? objW2 : woiVar;
        }
    }
}
