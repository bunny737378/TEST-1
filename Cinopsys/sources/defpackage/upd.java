package defpackage;

import android.graphics.Point;
import android.view.ScrollCaptureTarget;
import java.util.Arrays;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final class upd {
    public final f4b a = tl8.B(Boolean.FALSE);

    public final void a(gt gtVar, f8e f8eVar, yb3 yb3Var, Consumer consumer) {
        h4a h4aVar = new h4a(0, new vpd[16]);
        dbb.p0(f8eVar.a(), 0, new tpd(h4aVar));
        Arrays.sort(h4aVar.q, 0, h4aVar.u, v76.y(new pid((byte) 20), new pid((byte) 21)));
        int i = h4aVar.u;
        vpd vpdVar = (vpd) (i == 0 ? null : h4aVar.q[i - 1]);
        if (vpdVar == null) {
            return;
        }
        p03 p03Var = new p03(vpdVar.b(), vpdVar.c(), bv3.a(yb3Var), this, gtVar);
        dh7 dh7VarA = vpdVar.a();
        b1d b1dVarW = i53.t(dh7VarA).W(dh7VarA, true);
        long jD = vpdVar.c().d();
        ScrollCaptureTarget scrollCaptureTargetC = xt.c(gtVar, n7b.d0(jn4.b0(b1dVarW)), new Point((int) (jD >> 32), (int) (jD & 4294967295L)), p03Var);
        scrollCaptureTargetC.setScrollBounds(n7b.d0(vpdVar.c()));
        consumer.accept(scrollCaptureTargetC);
    }
}
