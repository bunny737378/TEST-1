package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ua3 {
    public static xfl a(qv4 qv4Var, bod bodVar, String str, String str2) {
        wyg wygVar = (wyg) qv4Var.w;
        if (wygVar == null || !wygVar.g.equals("!")) {
            return new xfl(new mv7(str, str2), bodVar.k());
        }
        pt6 pt6Var = new pt6();
        pt6Var.g = str;
        pt6Var.h = str2;
        xfl xflVar = new xfl(pt6Var, bodVar.k());
        xflVar.b = true;
        return xflVar;
    }
}
