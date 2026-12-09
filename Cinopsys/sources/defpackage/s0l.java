package defpackage;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class s0l extends ksk {
    public final /* synthetic */ byte e = 0;
    public final /* synthetic */ uxk f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0l(u8l u8lVar, a6l a6lVar) {
        super(a6lVar);
        Objects.requireNonNull(u8lVar);
        this.f = u8lVar;
    }

    @Override // defpackage.ksk
    public final void a() {
        byte b = this.e;
        uxk uxkVar = this.f;
        switch (b) {
            case 0:
                t0l t0lVar = (t0l) uxkVar;
                t0lVar.P();
                f4l f4lVar = (f4l) t0lVar.q;
                f4lVar.C.getClass();
                t0lVar.a0(SystemClock.elapsedRealtime(), false, false);
                qwk qwkVar = f4lVar.F;
                f4l.j(qwkVar);
                f4lVar.C.getClass();
                qwkVar.c0(SystemClock.elapsedRealtime());
                break;
            default:
                ((u8l) uxkVar).j0();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0l(t0l t0lVar, a6l a6lVar) {
        super(a6lVar);
        this.f = t0lVar;
    }
}
