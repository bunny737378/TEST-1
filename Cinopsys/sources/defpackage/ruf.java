package defpackage;

import android.view.KeyEvent;

/* JADX INFO: loaded from: classes2.dex */
public final class ruf implements gt5 {
    public final /* synthetic */ boolean q;
    public final /* synthetic */ ti2 t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ float w;
    public final /* synthetic */ gt5 x;
    public final /* synthetic */ float y;
    public final /* synthetic */ et5 z;

    public ruf(boolean z, ti2 ti2Var, boolean z2, boolean z3, float f, gt5 gt5Var, float f2, et5 et5Var) {
        this.q = z;
        this.t = ti2Var;
        this.u = z2;
        this.v = z3;
        this.w = f;
        this.x = gt5Var;
        this.y = f2;
        this.z = et5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        KeyEvent keyEvent = ((od7) obj).a;
        if (!this.q) {
            return Boolean.FALSE;
        }
        int iX = gq4.X(keyEvent);
        if (iX != 2) {
            if (iX != 1) {
                return Boolean.FALSE;
            }
            long keyCode = ((long) keyEvent.getKeyCode()) << 32;
            if (!cs4.B(keyCode, 94489280512L) && !cs4.B(keyCode, -4294967313179869184L) && !cs4.B(keyCode, 90194313216L) && !cs4.B(keyCode, -4294967308884901888L) && !cs4.B(keyCode, 523986010112L) && !cs4.B(keyCode, -4294967317474836480L) && !cs4.B(keyCode, 528280977408L) && !cs4.B(keyCode, -4294967321769803776L) && !cs4.B(keyCode, 395136991232L) && !cs4.B(keyCode, -4294967326064771072L) && !cs4.B(keyCode, 399431958528L) && !cs4.B(keyCode, -4294967330359738368L)) {
                return Boolean.FALSE;
            }
            et5 et5Var = this.z;
            if (et5Var != null) {
                et5Var.b();
            }
            return Boolean.TRUE;
        }
        ti2 ti2Var = this.t;
        float f = ti2Var.b;
        float f2 = ti2Var.a;
        float fAbs = Math.abs(f - f2) / 100.0f;
        int i = this.u ? -1 : 1;
        boolean z = this.v;
        float f3 = this.y;
        float f4 = this.w;
        gt5 gt5Var = this.x;
        if (z) {
            ti2 ti2Var2 = new ti2(f2, f4);
            long keyCode2 = ((long) keyEvent.getKeyCode()) << 32;
            if (cs4.B(keyCode2, 94489280512L) || cs4.B(keyCode2, -4294967313179869184L)) {
                gt5Var.j(new vuf(uuf.d(((Number) zsk.y(Float.valueOf((i * fAbs) + f3), ti2Var2)).floatValue(), f4)));
                return Boolean.TRUE;
            }
            if (cs4.B(keyCode2, 90194313216L) || cs4.B(keyCode2, -4294967308884901888L)) {
                gt5Var.j(new vuf(uuf.d(((Number) zsk.y(Float.valueOf(f3 - (i * fAbs)), ti2Var2)).floatValue(), f4)));
                return Boolean.TRUE;
            }
            if (cs4.B(keyCode2, 395136991232L) || cs4.B(keyCode2, -4294967326064771072L)) {
                gt5Var.j(new vuf(uuf.d(((Number) zsk.y(Float.valueOf((zsk.u(10, 1, 10) * fAbs) + f3), ti2Var2)).floatValue(), f4)));
                return Boolean.TRUE;
            }
            if (cs4.B(keyCode2, 399431958528L) || cs4.B(keyCode2, -4294967330359738368L)) {
                gt5Var.j(new vuf(uuf.d(((Number) zsk.y(Float.valueOf(f3 - (zsk.u(10, 1, 10) * fAbs)), ti2Var2)).floatValue(), f4)));
                return Boolean.TRUE;
            }
            if (cs4.B(keyCode2, 523986010112L) || cs4.B(keyCode2, -4294967317474836480L)) {
                gt5Var.j(new vuf(uuf.d(f2, f4)));
                return Boolean.TRUE;
            }
            if (!cs4.B(keyCode2, 528280977408L) && !cs4.B(keyCode2, -4294967321769803776L)) {
                return Boolean.FALSE;
            }
            gt5Var.j(new vuf(uuf.d(f4, f4)));
            return Boolean.TRUE;
        }
        ti2 ti2Var3 = new ti2(f3, f);
        long keyCode3 = ((long) keyEvent.getKeyCode()) << 32;
        if (cs4.B(keyCode3, 94489280512L) || cs4.B(keyCode3, -4294967313179869184L)) {
            gt5Var.j(new vuf(uuf.d(f3, ((Number) zsk.y(Float.valueOf((i * fAbs) + f4), ti2Var3)).floatValue())));
            return Boolean.TRUE;
        }
        if (cs4.B(keyCode3, 90194313216L) || cs4.B(keyCode3, -4294967308884901888L)) {
            gt5Var.j(new vuf(uuf.d(f3, ((Number) zsk.y(Float.valueOf(f4 - (i * fAbs)), ti2Var3)).floatValue())));
            return Boolean.TRUE;
        }
        if (cs4.B(keyCode3, 395136991232L) || cs4.B(keyCode3, -4294967326064771072L)) {
            gt5Var.j(new vuf(uuf.d(f3, ((Number) zsk.y(Float.valueOf((zsk.u(10, 1, 10) * fAbs) + f4), ti2Var3)).floatValue())));
            return Boolean.TRUE;
        }
        if (cs4.B(keyCode3, 399431958528L) || cs4.B(keyCode3, -4294967330359738368L)) {
            gt5Var.j(new vuf(uuf.d(f3, ((Number) zsk.y(Float.valueOf(f4 - (zsk.u(10, 1, 10) * fAbs)), ti2Var3)).floatValue())));
            return Boolean.TRUE;
        }
        if (cs4.B(keyCode3, 523986010112L) || cs4.B(keyCode3, -4294967317474836480L)) {
            gt5Var.j(new vuf(uuf.d(f3, f3)));
            return Boolean.TRUE;
        }
        if (!cs4.B(keyCode3, 528280977408L) && !cs4.B(keyCode3, -4294967321769803776L)) {
            return Boolean.FALSE;
        }
        gt5Var.j(new vuf(uuf.d(f3, f)));
        return Boolean.TRUE;
    }
}
