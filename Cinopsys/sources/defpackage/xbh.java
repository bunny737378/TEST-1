package defpackage;

import java.io.Serializable;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class xbh implements sl5 {
    public boolean q;
    public boolean t;
    public Object u;
    public Object v;

    public xbh(tzj tzjVar, ef8 ef8Var) {
        tzjVar.getClass();
        this.u = tzjVar;
        this.v = ef8Var;
    }

    @Override // defpackage.sl5
    public final boolean d() {
        return this.t;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.sl5
    public final Serializable e(int i, la3 la3Var) {
        x9j x9jVar;
        if (la3Var instanceof x9j) {
            x9jVar = (x9j) la3Var;
            int i2 = x9jVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                x9jVar.x = i2 - Integer.MIN_VALUE;
            } else {
                x9jVar = new x9j(this, la3Var);
            }
        } else {
            x9jVar = new x9j(this, la3Var);
        }
        x9j x9jVar2 = x9jVar;
        Object objE = x9jVar2.v;
        int i3 = x9jVar2.x;
        mp4 mp4Var = mp4.q;
        try {
            if (i3 == 0) {
                d26.N(objE);
                if (this.q) {
                    return mp4Var;
                }
                this.q = true;
                tzj tzjVar = (tzj) this.u;
                x9jVar2.x = 1;
                bm2 bm2Var = tzjVar.a;
                objE = bm2Var.e(qo6.b, "account/friends/feed", new jw4(60, (byte) 1), new drj(bm2Var, (byte) 11), x9jVar2);
                jc3 jc3Var = jc3.q;
                if (objE == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objE);
            }
            pbd pbdVar = (pbd) objE;
            if (!pbdVar.a()) {
                this.t = true;
                return mp4Var;
            }
            pjj pjjVar = (pjj) pbdVar.d;
            List list = pjjVar != null ? pjjVar.a : null;
            if (list == null) {
                list = mp4Var;
            }
            return sqh.J(list);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.g0(((ef8) this.v).a, "feed load failed", e2);
            this.t = true;
            return mp4Var;
        }
    }

    @Override // defpackage.sl5
    public final boolean f() {
        return false;
    }

    @Override // defpackage.sl5
    public final boolean h() {
        return this.q;
    }
}
