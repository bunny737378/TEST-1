package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: loaded from: classes2.dex */
public final class agb implements PointerInputEventHandler {
    public final /* synthetic */ ad5 q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ float u;
    public final /* synthetic */ e4a v;
    public final /* synthetic */ e4a w;

    public agb(ad5 ad5Var, boolean z, float f, e4a e4aVar, e4a e4aVar2) {
        this.q = ad5Var;
        this.t = z;
        this.u = f;
        this.v = e4aVar;
        this.w = e4aVar2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [zfb] */
    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(omb ombVar, ja3 ja3Var) {
        final ad5 ad5Var = this.q;
        final boolean z = this.t;
        final float f = this.u;
        final e4a e4aVar = this.v;
        final e4a e4aVar2 = this.w;
        Object objT = yy1.T(ombVar, null, new et5() { // from class: zfb
            @Override // defpackage.et5
            public final Object b() {
                ad5Var.a((fc5) e4aVar.getValue(), z, f, new ixa(e4aVar2, (byte) 3));
                return woi.a;
            }
        }, new w10(ad5Var, z, e4aVar, (byte) 7), new om5(ad5Var, (byte) 15), ja3Var, 1);
        return objT == jc3.q ? objT : woi.a;
    }
}
