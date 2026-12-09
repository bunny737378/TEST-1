package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class wyg extends xba {
    public String g;

    public wyg(String str) {
        this.g = str;
    }

    @Override // defpackage.xba
    public final void a(dm dmVar) {
        if (dmVar.a == 0) {
            zr0 zr0Var = (zr0) dmVar.b;
            String str = this.g;
            List listD = d();
            y1g y1gVar = listD.size() == 1 ? (y1g) listD.get(0) : null;
            w1 w1Var = zr0Var.a;
            w1Var.getClass();
            if (str == null) {
                vbd.s("input must not be null");
                return;
            }
            rv7 rv7Var = new rv7(str, new qv7(w1Var, str));
            xba xbaVar = this;
            while (rv7Var.hasNext()) {
                b2g b2gVar = (b2g) rv7Var.next();
                if (xbaVar == this && !rv7Var.hasNext() && !(b2gVar instanceof wv7)) {
                    return;
                }
                int beginIndex = b2gVar.getBeginIndex();
                int endIndex = b2gVar.getEndIndex();
                wyg wygVar = new wyg(str.substring(beginIndex, endIndex));
                if (y1gVar != null) {
                    wygVar.b(y1gVar.a(beginIndex, endIndex));
                }
                if (b2gVar instanceof wv7) {
                    String strP = wygVar.g;
                    if (((wv7) b2gVar).q == yv7.t) {
                        strP = bjb.p("mailto:", strP);
                    }
                    mv7 mv7Var = new mv7(strP, null);
                    mv7Var.c(wygVar);
                    mv7Var.g(wygVar.d());
                    xbaVar.e(mv7Var);
                    xbaVar = mv7Var;
                } else {
                    xbaVar.e(wygVar);
                    xbaVar = wygVar;
                }
            }
            i();
        }
    }

    @Override // defpackage.xba
    public final String h() {
        return bjb.p("literal=", this.g);
    }
}
