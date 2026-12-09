package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class su0 implements PointerInputEventHandler {
    public final /* synthetic */ gt5 q;
    public final /* synthetic */ kwi t;
    public final /* synthetic */ c5h u;
    public final /* synthetic */ t5h v;
    public final /* synthetic */ List w;
    public final /* synthetic */ Integer x;

    public su0(gt5 gt5Var, kwi kwiVar, c5h c5hVar, t5h t5hVar, List list, Integer num) {
        this.q = gt5Var;
        this.t = kwiVar;
        this.u = c5hVar;
        this.v = t5hVar;
        this.w = list;
        this.x = num;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(omb ombVar, ja3 ja3Var) {
        Object objD;
        gt5 gt5Var = this.q;
        return (gt5Var == null || (objD = ayg.d(ombVar, null, null, new ru0(ombVar, this.t, this.u, this.v, this.w, gt5Var, this.x, (byte) 0), ja3Var, 7)) != jc3.q) ? woi.a : objD;
    }
}
