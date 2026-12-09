package defpackage;

import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes.dex */
public final class hmk extends znk {
    public final Set t;
    public final mlk u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hmk(String str) {
        super(str);
        Level level = Level.ALL;
        this.t = imk.x;
        this.u = imk.y;
    }

    @Override // defpackage.znk
    public final void G(tgl tglVar) {
        String strA = (String) tglVar.d().p0(alk.a);
        if (strA == null) {
            strA = (String) this.q;
        }
        if (strA == null) {
            okk okkVar = tglVar.d;
            if (okkVar == null) {
                ds.r("cannot request log site information prior to postProcess()");
                return;
            }
            strA = okkVar.a();
            int iIndexOf = strA.indexOf(36, strA.lastIndexOf(46));
            if (iIndexOf >= 0) {
                strA = strA.substring(0, iIndexOf);
            }
        }
        imk.a0(tglVar, bv3.X(strA), Level.ALL, this.t, this.u);
    }
}
