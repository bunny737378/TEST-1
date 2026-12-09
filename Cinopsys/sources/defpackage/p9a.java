package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class p9a implements la5 {
    public final cvg a;
    public final cvg b;
    public final y9e c;
    public final cvg d;

    public p9a(et5 et5Var) {
        za7 za7Var = new za7((byte) 29);
        o9a o9aVar = o9a.z;
        n9a n9aVar = new n9a((byte) 0);
        this.a = new cvg(et5Var);
        this.b = new cvg(za7Var);
        y9e y9eVar = new y9e((byte) 4, false);
        y9eVar.t = o9aVar;
        y9eVar.u = akd.R;
        this.c = y9eVar;
        this.d = new cvg(n9aVar);
    }

    @Override // defpackage.la5
    public final ma5 a(Object obj, yra yraVar, bzc bzcVar) {
        ksi ksiVar = (ksi) obj;
        if (!e77.i(ksiVar.c, "http") && !e77.i(ksiVar.c, "https")) {
            return null;
        }
        String str = ksiVar.a;
        cvg cvgVar = this.a;
        cvg cvgVar2 = new cvg(new qs7(bzcVar, (byte) 7));
        cvg cvgVar3 = this.b;
        y9e y9eVar = this.c;
        Context context = yraVar.a;
        Object obj2 = y9eVar.u;
        akd akdVar = akd.R;
        if (obj2 == akdVar) {
            synchronized (y9eVar) {
                obj2 = y9eVar.u;
                if (obj2 == akdVar) {
                    gt5 gt5Var = (gt5) y9eVar.t;
                    gt5Var.getClass();
                    Object objJ = gt5Var.j(context);
                    y9eVar.u = objJ;
                    y9eVar.t = null;
                    obj2 = objJ;
                }
            }
        }
        return new t9a(str, yraVar, cvgVar, cvgVar2, cvgVar3, new a17(obj2), this.d);
    }
}
